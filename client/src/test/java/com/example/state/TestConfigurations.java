package com.example.state;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.testcontainers.containers.KafkaContainer;
import org.testcontainers.utility.DockerImageName;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableAutoConfiguration
@EntityScan(basePackageClasses = ScenarioState.class)
@EnableJpaRepositories(basePackageClasses = ScenarioStateRepository.class)
@ComponentScan(basePackageClasses = ScenarioStateService.class)
public class TestConfigurations {
    // User-defined Kafka container started once for all scenarios
    @Bean(destroyMethod = "stop")
    public KafkaContainer kafkaContainer() {
        KafkaContainer container = new KafkaContainer(DockerImageName.parse("confluentinc/cp-kafka:7.5.3"));
        container.start();
        return container;
    }

    // Expose bootstrap servers string for convenience
    @Bean
    public String kafkaBootstrapServers(KafkaContainer kafkaContainer) {
        return kafkaContainer.getBootstrapServers();
    }

    @Bean
    public ProducerFactory<String, String> producerFactory(String kafkaBootstrapServers) {
        Map<String, Object> config = new HashMap<>();
        config.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, kafkaBootstrapServers);
        config.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        config.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        // Linger/acks etc can be tuned later
        return new DefaultKafkaProducerFactory<>(config);
    }

    @Bean
    public KafkaTemplate<String, String> kafkaTemplate(ProducerFactory<String, String> producerFactory) {
        return new KafkaTemplate<>(producerFactory);
    }
}
