package br.edu.ifpb.dac.vendas.pagamento;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.SimpleMessageConverter;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class PagamentoAmqpConfig {

    @Bean
    public Queue requestQueue() {
        return new Queue(PagamentoAmqp.REQUEST_QUEUE.getValue());
    }

    @Bean
    public Queue responseSucessoQueue() {
        return new Queue(PagamentoAmqp.RESPONSE_SUCESSO_QUEUE.getValue());
    }

    @Bean
    public Queue responseErroQueue() {
        return new Queue(PagamentoAmqp.RESPONSE_ERRO_QUEUE.getValue());
    }

    @Bean
    public TopicExchange requestExchange() {
        return new TopicExchange(PagamentoAmqp.REQUEST_EXCHANGE.getValue());
    }

    @Bean
    public Binding requestBinding(Queue requestQueue, TopicExchange requestExchange) {
        return BindingBuilder.bind(requestQueue).to(requestExchange).with(PagamentoAmqp.REQUEST_QUEUE_ROUTING_KEY.getValue());
    }

    @Bean
    public Binding responseSucessoBinding(Queue responseSucessoQueue, TopicExchange requestExchange) {
        return BindingBuilder.bind(responseSucessoQueue).to(requestExchange).with(PagamentoAmqp.RESPONSE_SUCESSO_QUEUE_ROUTING_KEY.getValue());
    }

    @Bean
    public Binding responseErroBinding(Queue responseErroQueue, TopicExchange requestExchange) {
        return BindingBuilder.bind(responseErroQueue).to(requestExchange).with(PagamentoAmqp.RESPONSE_ERRO_QUEUE_ROUTING_KEY.getValue());
    }

}
