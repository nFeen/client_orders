package edu.nfeen;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Coupon;
import edu.nfeen.entities.Order;
import edu.nfeen.entities.Profile;
import edu.nfeen.processors.ConsoleOperationType;
import edu.nfeen.processors.OperationProcessor;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

@Configuration
public class HibernateConfiguration {
    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }

    @Bean
    public ConsoleListener consoleListener(
            Scanner scanner,
            List<OperationProcessor> operationProcessors
    ) {
        Map<ConsoleOperationType, OperationProcessor> operationsMap = operationProcessors
                .stream()
                .collect(Collectors.toMap(
                        OperationProcessor::getOperationType,
                        operationProcessor -> operationProcessor
                ));
        return new ConsoleListener(scanner, operationsMap);
    }

    @Bean
    public SessionFactory sessionFactory() {
        org.hibernate.cfg.Configuration configuration = new org.hibernate.cfg.Configuration();

        configuration
                .addPackage("edu.nfeen")
                .setProperty("hibernate.connection.driver_class", "org.postgresql.Driver")
                .setProperty("hibernate.connection.url", "jdbc:postgresql://localhost:5432/orders_db")
                .setProperty("hibernate.connection.username", "postgres")
                .setProperty("hibernate.connection.password", "123")
                .setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect")
                .setProperty("hibernate.show_sql", "true")
                .setProperty("hibernate.hbm2ddl.auto", "create-drop");

        configuration.addAnnotatedClass(Coupon.class);
        configuration.addAnnotatedClass(Order.class);
        configuration.addAnnotatedClass(Profile.class);
        configuration.addAnnotatedClass(Client.class);

        return configuration.buildSessionFactory();
    }
}
