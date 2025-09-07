package edu.nfeen;

import edu.nfeen.processors.ConsoleOperationType;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("edu.nfeen");

        ConsoleListener consoleListener = context.getBean(ConsoleListener.class);
        Thread listenerThread = new Thread(consoleListener::listenUpdates);
        listenerThread.start();
    }
}