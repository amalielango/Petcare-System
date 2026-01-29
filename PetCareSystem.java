import java.util.Scanner;

class Pet {
    int petId;
    String petName;
    String petType;
    int petAge;

    void inputPetDetails(Scanner sc) {
        System.out.print("Enter Pet ID: ");
        petId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Pet Name: ");
        petName = sc.nextLine();

        System.out.print("Enter Pet Type (Dog/Cat/etc): ");
        petType = sc.nextLine();

        System.out.print("Enter Pet Age: ");
        petAge = sc.nextInt();
    }

    void displayPetDetails() {
        System.out.println("Pet ID   : " + petId);
        System.out.println("Pet Name : " + petName);
        System.out.println("Pet Type : " + petType);
        System.out.println("Pet Age  : " + petAge);
        System.out.println("-------------------------");
    }
}

public class PetCareSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pet[] pets = new Pet[10];
        int count = 0;

        while (true) {
            System.out.println("\n--- PET CARE SYSTEM ---");
            System.out.println("1. Add Pet");
            System.out.println("2. View All Pets");
            System.out.println("3. Search Pet by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    pets[count] = new Pet();
                    pets[count].inputPetDetails(sc);
                    count++;
                    System.out.println("Pet added successfully!");
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No pets available.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            pets[i].displayPetDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Pet ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (pets[i].petId == searchId) {
                            pets[i].displayPetDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Pet not found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Pet Care System 🐶🐱");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
