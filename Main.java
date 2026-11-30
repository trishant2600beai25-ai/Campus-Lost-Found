package com.campus.registry;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final RegistryService service = new RegistryService();

    public static void main(String[] args) {
        try {
            Database.setup();
            showWelcome();
            boolean running = true;
            while (running) {
                showMenu();
                int choice = readInt("Choose an option: ");
                try {
                    switch (choice) {
                        case 1 -> registerItem("LOST");
                        case 2 -> registerItem("FOUND");
                        case 3 -> showItems("ALL");
                        case 4 -> searchFoundItems();
                        case 5 -> submitClaim();
                        case 6 -> reviewClaims();
                        case 7 -> service.printReport();
                        case 0 -> running = false;
                        default -> System.out.println("Please choose a number from the menu.");
                    }
                } catch (Exception e) {
                    System.out.println("Couldn't complete that action. Please try again.");
                    System.out.println("Info: " + e.getMessage());
                }
                if (running && choice != 0) pause();
            }
            System.out.println("\nThanks for using Campus Lost & Found Registry!");
        } catch (Exception e) {
            System.out.println("Database could not start: " + e.getMessage());
        }
    }

    private static void showWelcome() {
        System.out.println("\n==========================================");
        System.out.println("       CAMPUS LOST & FOUND REGISTRY");
        System.out.println("==========================================");
        System.out.println("A simple place to report and find campus items.");
    }

    private static void showMenu() {
        System.out.println("\n--------------- MAIN MENU ----------------");
        System.out.println("1. Register a lost item");
        System.out.println("2. Register a found item");
        System.out.println("3. View unclaimed items");
        System.out.println("4. Search found items");
        System.out.println("5. Submit a claim");
        System.out.println("6. Review pending claims (staff)");
        System.out.println("7. View reports");
        System.out.println("0. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void registerItem(String type) throws Exception {
        System.out.println("\n-- " + type + " ITEM ENTRY --");
        String name = readRequired("Item name: ");
        String category = readRequired("Category (electronics/books/etc.): ");
        String description = readRequired("Description or identifying details: ");
        String date = readDate("Date (YYYY-MM-DD, blank for today): ");
        String location = readRequired("Location: ");
        int id = service.addItem(name, category, description, date, location, type);
        System.out.println("Saved. Item reference number: " + id);
    }

    private static void showItems(String filter) throws Exception {
        List<Item> items = service.getItems(filter);
        System.out.println("\n-- CURRENT UNCLAIMED ITEMS --");
        if (items.isEmpty()) {
            System.out.println("Nothing has been registered yet.");
            return;
        }
        items.forEach(System.out::println);
    }

    private static void searchFoundItems() throws Exception {
        String query = readRequired("Search by name, category, details or location: ");
        List<Item> results = service.searchMatches(query);
        System.out.println("\n-- SEARCH RESULTS --");
        if (results.isEmpty()) System.out.println("No matching found item. Try another keyword.");
        else results.forEach(System.out::println);
    }

    private static void submitClaim() throws Exception 
    {
        showItems("FOUND");
        int itemId = readInt("\nFound item reference number to claim: ");
        String name = readRequired("Your name: ");
        String details = readRequired("Why do you think this item belongs to you? Add details: ");
        int claimId = service.submitClaim(itemId, name, details);
        System.out.println("Claim submitted. Claim reference: " + claimId + " (pending staff review)");
    }

    private static void reviewClaims() throws Exception {
        List<Claim> claims = service.getPendingClaims();
        if (claims.isEmpty()) {
            System.out.println("\nThere are no pending claims right now.");
            return;
        }
        System.out.println("\n-- PENDING CLAIMS --");
        for (Claim c : claims) {
            System.out.printf("Claim #%d | Item #%d | %s | %s | Submitted %s%n",
                    c.getId(), c.getItemId(), c.getClaimant(), c.getDetails(), c.getSubmittedOn());
        }
        int id = readInt("Claim number to review (0 to return): ");
        if (id == 0) return;
        String answer = readRequired("Approve this claim? (Y/N): ");
        service.reviewClaim(id, answer.equalsIgnoreCase("Y"));
        System.out.println("Claim review saved.");
    }

    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field can't be left empty.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }

    private static String readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (value.isEmpty()) return LocalDate.now().toString();
            try { return LocalDate.parse(value).toString(); }
            catch (Exception e) { System.out.println("Use the date format YYYY-MM-DD."); }
        }
    }

    private static void pause() {
        System.out.print("\nPress Enter to continue...");
        sc.nextLine();
    }
}
