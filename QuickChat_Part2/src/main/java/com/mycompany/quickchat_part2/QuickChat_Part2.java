package com.mycompany.quickchat_part2;

import java.util.Scanner;

public class QuickChat_Part2 {

public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.println("== REGISTER ==");

    System.out.print("First Name: ");
    String firstName = input.nextLine();

    System.out.print("Last Name: ");
    String lastName = input.nextLine();

    System.out.print("Username: ");
    String username = input.nextLine();

    System.out.print("Password: ");
    String password = input.nextLine();

    System.out.print("Cellphone (+27...): ");
    String cellphone = input.nextLine();

    Login user = new Login(
            firstName,
            lastName,
            username,
            password,
            cellphone
    );

    String reg = user.registerUser();

    System.out.println(reg);

    if (!reg.equals("User is registered successfully.")) {
        return;
    }

    System.out.println("\n== LOGIN ==");

    System.out.print("Username: ");
    String loginU = input.nextLine();

    System.out.print("Password: ");
    String loginP = input.nextLine();

    boolean login =
            user.loginUser(
                    loginU,
                    loginP
            );

    System.out.println(
            user.returnLoginStatus(login)
    );

    if (!login) {
        return;
    }

    System.out.println(
            "\nWELCOME TO QUICKCHAT"
    );

    System.out.print(
            "How many messages would you like to process? "
    );

    int num = input.nextInt();
    input.nextLine();

    int option;

    do {

        System.out.println("\n===== MAIN MENU =====");

        System.out.println("1. Send Messages");
        System.out.println("2. Show Recently Sent Messages");
        System.out.println("3. Quit");
        System.out.println("4. Stored Messages");

        System.out.print("Choose Option: ");

        option = input.nextInt();
        input.nextLine();

        switch (option) {

            case 1:

                for (int i = 0; i < num; i++) {

                    System.out.println(
                            "\nMessage "
                            + (i + 1)
                    );

                    System.out.print(
                            "Recipient: "
                    );

                    String rec =
                            input.nextLine();

                    System.out.print(
                            "Message: "
                    );

                    String msg =
                            input.nextLine();

                    Message m =
                            new Message(
                                    i + 1,
                                    rec,
                                    msg
                            );

                    System.out.println(
                            m.checkRecipientCell()
                    );

                    System.out.println(
                            m.checkMessageLength()
                    );

                    System.out.println(
                            "Hash: "
                            + m.createMessageHash()
                    );

                    System.out.println(
                            "\n1. Send"
                    );

                    System.out.println(
                            "2. Disregard"
                    );

                    System.out.println(
                            "3. Store"
                    );

                    int choice =
                            input.nextInt();

                    input.nextLine();

                    System.out.println(
                            m.sentMessage(choice)
                    );

                    if (choice == 1) {

                        System.out.println(
                                m.printMessages()
                        );
                    }
                }

                System.out.println(
                        "\nTotal Messages Sent: "
                        + Message.returnTotalMessages()
                );

                break;

            case 2:

                System.out.println(
                        "\nRecently Sent Messages"
                );

                System.out.println(
                        Message.displayReport()
                );

                break;

            case 3:

                System.out.println(
                        "Goodbye."
                );

                break;

            case 4:

                int subChoice;

                System.out.println(
                        "\n===== STORED MESSAGES ====="
                );

                System.out.println(
                        "1. Display Longest Message"
                );

                System.out.println(
                        "2. Search Message ID"
                );

                System.out.println(
                        "3. Search Recipient"
                );

                System.out.println(
                        "4. Delete Message Using Hash"
                );

                System.out.println(
                        "5. Display Report"
                );

                System.out.print(
                        "Choose Option: "
                );

                subChoice =
                        input.nextInt();

                input.nextLine();

                switch (subChoice) {

                    case 1:

                        System.out.println(
                                "\nLongest Message:"
                        );

                        System.out.println(
                                Message.getLongestMessage()
                        );

                        break;

                    case 2:

                        System.out.print(
                                "Enter Message ID: "
                        );

                        String id =
                                input.nextLine();

                        System.out.println(
                                Message.searchByMessageID(id)
                        );

                        break;

                    case 3:

                        System.out.print(
                                "Enter Recipient Number: "
                        );

                        String recipient =
                                input.nextLine();

                        System.out.println(
                                Message.searchByRecipient(recipient)
                        );

                        break;

                    case 4:

                        System.out.print(
                                "Enter Message Hash: "
                        );

                        String hash =
                                input.nextLine();

                        System.out.println(
                                Message.deleteByHash(hash)
                        );

                        break;

                    case 5:

                        System.out.println(
                                Message.displayReport()
                        );

                        break;

                    default:

                        System.out.println(
                                "Invalid Option"
                        );
                }

                break;

            default:

                System.out.println(
                        "Invalid Option"
                );
        }

    } while (option != 3);

    input.close();
}

}
