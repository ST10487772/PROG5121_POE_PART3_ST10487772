package com.mycompany.quickchat_part2;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Message {

    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;

    private static int totalMessages = 0;

    // PART 3 ARRAYS
    private static ArrayList<Message> sentMessages = new ArrayList<>();
    private static ArrayList<Message> storedMessages = new ArrayList<>();
    private static ArrayList<Message> disregardedMessages = new ArrayList<>();

    private static ArrayList<String> messageHashes = new ArrayList<>();
    private static ArrayList<String> messageIDs = new ArrayList<>();

    public Message(int messageNumber,
                   String recipient,
                   String message) {

        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        generateMessageID();

        messageIDs.add(messageID);
        messageHashes.add(createMessageHash());
    }

    private void generateMessageID() {

        Random random = new Random();

        messageID =
                String.valueOf(
                        100000000 +
                        random.nextInt(900000000)
                );
    }

    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public String checkRecipientCell() {

        if (recipient.startsWith("+27")
                && recipient.length() == 12) {

            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code.";
    }

    public String checkMessageLength() {

        if (message.length() <= 250) {

            return "Message ready to send.";
        }

        int extra = message.length() - 250;

        return "Message exceeds 250 characters by "
                + extra
                + ", please reduce the size.";
    }

    public String createMessageHash() {

        if (message == null || message.trim().isEmpty()) {

            return "Invalid message";
        }

        String[] words = message.trim().split(" ");

        String first = words[0].toUpperCase();
        String last = words[words.length - 1].toUpperCase();

        return messageID.substring(0, 2)
                + ":"
                + messageNumber
                + ":"
                + first
                + last;
    }

    public String sentMessage(int choice) {

        switch (choice) {

            case 1:

                totalMessages++;
                sentMessages.add(this);

                return "Message successfully sent.";

            case 2:

                disregardedMessages.add(this);

                return "Message disregarded.";

            case 3:

                storedMessages.add(this);
                storeMessage();

                return "Message successfully stored.";

            default:

                return "Invalid option.";
        }
    }

    public String printMessages() {

        return "\nMessage ID: "
                + messageID
                + "\nMessage Hash: "
                + createMessageHash()
                + "\nRecipient: "
                + recipient
                + "\nMessage: "
                + message;
    }

    public static int returnTotalMessages() {
        return totalMessages;
    }

    public static void resetTotalMessages() {

        totalMessages = 0;

        sentMessages.clear();
        storedMessages.clear();
        disregardedMessages.clear();

        messageHashes.clear();
        messageIDs.clear();
    }

    // ==========================
    // PART 3 METHODS
    // ==========================

    public static ArrayList<Message> getSentMessages() {
        return sentMessages;
    }

    public static ArrayList<Message> getStoredMessages() {
        return storedMessages;
    }

    public static ArrayList<Message> getDisregardedMessages() {
        return disregardedMessages;
    }

    public static ArrayList<String> getMessageHashes() {
        return messageHashes;
    }

    public static ArrayList<String> getMessageIDs() {
        return messageIDs;
    }

    public static String getLongestMessage() {

        String longest = "";

        for (Message msg : storedMessages) {

            if (msg.message.length() > longest.length()) {

                longest = msg.message;
            }
        }

        return longest;
    }

    public static String searchByRecipient(String recipient) {

        StringBuilder result = new StringBuilder();

        for (Message msg : storedMessages) {

            if (msg.recipient.equals(recipient)) {

                result.append(msg.message)
                      .append("\n");
            }
        }

        if (result.length() == 0) {
            return "No messages found.";
        }

        return result.toString().trim();
    }

    public static String searchByMessageID(String id) {

        for (Message msg : storedMessages) {

            if (msg.messageID.equals(id)) {

                return "Recipient: "
                        + msg.recipient
                        + "\nMessage: "
                        + msg.message;
            }
        }

        return "Message not found.";
    }

    public static String deleteByHash(String hash) {

        for (int i = 0;
             i < storedMessages.size();
             i++) {

            Message msg =
                    storedMessages.get(i);

            if (msg.createMessageHash().equals(hash)) {

                String deletedMessage =
                        msg.message;

                storedMessages.remove(i);

                return "Message: \""
                        + deletedMessage
                        + "\" successfully deleted.";
            }
        }

        return "Message not found.";
    }

    public static String displayStoredMessages() {

        StringBuilder output =
                new StringBuilder();

        for (Message msg : storedMessages) {

            output.append("Recipient: ")
                  .append(msg.recipient)
                  .append("\nMessage: ")
                  .append(msg.message)
                  .append("\n\n");
        }

        return output.toString();
    }

    public static String displayReport() {

        StringBuilder report =
                new StringBuilder();

        for (Message msg : sentMessages) {

            report.append("Message Hash: ")
                  .append(msg.createMessageHash())
                  .append("\nRecipient: ")
                  .append(msg.recipient)
                  .append("\nMessage: ")
                  .append(msg.message)
                  .append("\n\n");
        }

        return report.toString();
    }

    public void storeMessage() {

        try (FileWriter writer =
                     new FileWriter(
                             "messages.json",
                             true)) {

            writer.write("{");
            writer.write("\"MessageID\":\""
                    + messageID
                    + "\",");
            writer.write("\"Recipient\":\""
                    + recipient
                    + "\",");
            writer.write("\"Message\":\""
                    + message
                    + "\"");
            writer.write("}\n");

        } catch (IOException e) {

            System.out.println(
                    "Error storing message."
            );
        }
    }
}