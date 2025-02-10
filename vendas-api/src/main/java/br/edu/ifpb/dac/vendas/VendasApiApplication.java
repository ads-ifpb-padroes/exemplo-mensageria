package br.edu.ifpb.dac.vendas;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableRabbit
@SpringBootApplication
public class VendasApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(VendasApiApplication.class, args);
    }

}
