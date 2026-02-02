package menu;
import database.ClinicDAO;
import exceptions.InvalidDataException;
import model.*;
import java.util.Scanner;

public class MenuManager implements Menu {
    private Scanner scanner = new Scanner(System.in);
    private ClinicDAO dao = new ClinicDAO();

    @Override
    public void displayMenu() {
        System.out.println("\n--- VETERINARY CLINIC SYSTEM ---");
        System.out.println("1. Add Veterinarian");
        System.out.println("2. Add Owner");
        System.out.println("3. View All Veterinarians");
        System.out.println("4. View All Owners");
        System.out.println("5. Update Veterinarian");
        System.out.println("6. Delete Member");
        System.out.println("7. Search Member by Name");
        System.out.println("8. Search Owners by Pet Range");
        System.out.println("9. Search Owners by Min Pets");
        System.out.println("10. Polymorphism Demo");
        System.out.println("11. Exit");
        System.out.print("Choice: ");
    }

    @Override
    public void run() {
        int choice = -1;
        while (choice != 11) {
            displayMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> addVet();
                    case 2 -> addOwner();
                    case 3 -> dao.getAllVets();
                    case 4 -> dao.getAllOwners();
                    case 5 -> updateVet();
                    case 6 -> deleteMember();
                    case 7 -> searchByName();
                    case 8 -> searchByRange();
                    case 9 -> searchByMin();
                    case 10 -> dao.polymorphismDemo();
                    case 11 -> System.out.println("Exiting...");
                }
            } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        }
    }

    private void addVet() throws InvalidDataException {
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Spec: "); String spec = scanner.nextLine();
        dao.insertVet(new Veterinarian(id, name, spec));
    }

    private void addOwner() throws InvalidDataException {
        System.out.print("ID: "); int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Name: "); String name = scanner.nextLine();
        System.out.print("Phone: "); String phone = scanner.nextLine();
        System.out.print("Number of pets: "); int pets = Integer.parseInt(scanner.nextLine());
        dao.insertOwner(new Owner(id, name, phone, pets));
    }

    private void updateVet() {
        System.out.print("ID to update: "); int id = Integer.parseInt(scanner.nextLine());
        System.out.print("New Name: "); String name = scanner.nextLine();
        System.out.print("New Spec: "); String spec = scanner.nextLine();
        if (dao.updateVet(id, name, spec)) System.out.println("Updated!");
        else System.out.println("Not found.");
    }

    private void deleteMember() {
        System.out.print("ID to delete: "); int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Are you sure?: ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            if (dao.deleteMember(id)) System.out.println("Deleted.");
            else System.out.println("Error: ID not found.");
        }
    }

    private void searchByName() {
        System.out.print("Name part: ");
        dao.searchByName(scanner.nextLine());
    }

    private void searchByRange() {
        System.out.print("Min pets: "); int min = Integer.parseInt(scanner.nextLine());
        System.out.print("Max pets: "); int max = Integer.parseInt(scanner.nextLine());
        dao.searchByPetRange(min, max);
    }

    private void searchByMin() {
        System.out.print("Min pets: ");
        dao.searchByMinPets(Integer.parseInt(scanner.nextLine()));
    }
}