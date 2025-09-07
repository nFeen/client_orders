package edu.nfeen;

import edu.nfeen.processors.ConsoleOperationType;
import edu.nfeen.processors.OperationProcessor;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;

public class ConsoleListener {
    private final Scanner scanner;
    private final Map<ConsoleOperationType, OperationProcessor> operationProcessors;

    public ConsoleListener(Scanner scanner, Map<ConsoleOperationType, OperationProcessor> operationProcessors) {
        this.scanner = scanner;
        this.operationProcessors = operationProcessors;
    }

    public void listenUpdates() {
        System.out.println("Выберите действие:");
        printAllAvailableOperations();
        while (!Thread.currentThread().isInterrupted()) {
            ConsoleOperationType operation = listenNextOperation();
            if (operation == null) {
                return;
            }
            operationProcessors.get(operation).process();
        }
    }

    private ConsoleOperationType listenNextOperation() {
        System.out.print("Введите номер команды: ");
        while (!Thread.currentThread().isInterrupted()) {
            String answer = scanner.nextLine();
            ConsoleOperationType operationType = Arrays.stream(ConsoleOperationType.values())
                    .filter(operation -> operation.getCode().equals(answer))
                    .findFirst()
                    .orElse(null);
            if (operationType == null) {
                System.out.println("Неверная команда. Попробуйте еще раз");
            } else {
                return operationType;
            }
        }
        return null;
    }

    private void printAllAvailableOperations() {
        operationProcessors.keySet().forEach(operationProcessor -> {
            System.out.println(operationProcessor.getCode() + ". " + operationProcessor.getDescription());
        });
    }
}
