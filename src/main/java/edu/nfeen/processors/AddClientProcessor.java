package edu.nfeen.processors;

import edu.nfeen.entities.Client;
import edu.nfeen.entities.Profile;
import edu.nfeen.services.ClientService;
import edu.nfeen.services.ProfileService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Scanner;

@Component
public class AddClientProcessor implements OperationProcessor {

    private final Scanner scanner;
    private final ClientService clientService;
    private final ProfileService profileService;

    public AddClientProcessor(
            Scanner scanner,
            ClientService clientService,
            ProfileService profileService
    ) {
        this.scanner = scanner;
        this.clientService = clientService;
        this.profileService = profileService;
    }

    @Override
    public void process() {
        System.out.print("Введите имя: ");
        String name = scanner.nextLine();
        System.out.print("Введите e-mail: ");
        String email = scanner.nextLine();
        LocalDate date = LocalDate.now();
        System.out.print("Введите адрес: ");
        String address = scanner.nextLine();
        System.out.print("Введите номер телефона: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("Хотите ли вы добавить заказ? (да/нет): ");
        String confirmation = scanner.nextLine();

        Client client = clientService.addClient(name, email, date, address, phoneNumber);
    }

    @Override
    public ConsoleOperationType getOperationType() {
        return ConsoleOperationType.ADD_CLIENT;
    }
}
