package tn.elearning.notification_service;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "elearning.exchange";
    public static final String ENROLLMENT_QUEUE = "enrollment.queue";
    public static final String MODULE_QUEUE = "module.queue";
    public static final String ENROLLMENT_KEY = "enrollment.created";
    public static final String MODULE_KEY = "module.created";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public Queue enrollmentQueue() {
        return new Queue(ENROLLMENT_QUEUE, true);
    }

    @Bean
    public Queue moduleQueue() {
        return new Queue(MODULE_QUEUE, true);
    }

    @Bean
    public Binding enrollmentBinding(Queue enrollmentQueue, TopicExchange exchange) {
        return BindingBuilder
                .bind(enrollmentQueue)
                .to(exchange)
                .with(ENROLLMENT_KEY);
    }

    @Bean
    public Binding moduleBinding(Queue moduleQueue, TopicExchange exchange) {
        return BindingBuilder
                .bind(moduleQueue)
                .to(exchange)
                .with(MODULE_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(jsonMessageConverter());
        return factory;
    }
}