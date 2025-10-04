package com.example;

import java.util.*;

public class SftpFileModifierMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Map<Integer, String> formats = new LinkedHashMap<>();
        formats.put(1, "JSON");
        formats.put(2, "CSV");
        formats.put(3, "XML");
        formats.put(4, "EXCEL");
        formats.put(5, "SWIFT");
        formats.put(6, "FIXED_LENGTH");

        while (true) {
            System.out.println("\n=== Select a File Format Option ===");
            formats.forEach((k, v) -> System.out.println(k + ". " + v));
            System.out.println("0. Exit");

            System.out.print("Enter a choice: ");
            int formatChoice = scanner.nextInt();
            scanner.nextLine();

            if (formatChoice == 0) {
                System.out.println("Operation Exited.");
                break;
            }
            CrudOperations handler = switch (formatChoice) {
                case 1 -> new JsonFileHandler();
                case 2 -> new CsvFileHandler();
                case 3 -> new XmlFileHandler();
                case 4 -> new ExcelFileHandler();
                case 5 -> new SwiftFileHandler();
                case 6 -> new FixedLengthFileHandler();
                default -> {
                    System.out.println("Unsupported format Selected.");
                    yield null;
                }
            };
            if (handler == null)
                continue;
            System.out.println("\n--- CRUD Options ---");
            System.out.println("1. Create");
            System.out.println("2. Read");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.print("Select operation: ");
            int operations = scanner.nextInt();
            scanner.nextLine();
            try {
                switch (operations) {
                    case 1 -> handler.create();
                    case 2 -> handler.read();
                    case 3 -> handler.update();
                    case 4 -> handler.delete();
                    default -> System.out.println("Invalid operation.");
                }
            } catch (Exception exception) {
                System.err.println("Error: " + exception.getMessage());
                exception.printStackTrace();
            }
        }
    }
}
