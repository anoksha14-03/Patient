public class Challenge1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create five Patient objects
        Patient[] patients = new Patient[5];

        System.out.println("ENTER PATIENT DETAILS");

        for (int i = 0; i < 5; i++) {
            System.out.println("\nPatient " + (i + 1));
            patients[i] = new Patient();
            patients[i].inputData();
        }

        Hospital h = new Hospital(patients, 5);

        // Display all patients
        System.out.println("\nALL PATIENT DETAILS");
        h.displayAllPatients();

        // Linear Search
        System.out.print("\nEnter Patient ID for Linear Search: ");
        int id = sc.nextInt();

        Patient p = h.linearSearch(id);

        if (p != null) {
            System.out.println("Patient Found:");
            p.displayData();
        }
        else {
            System.out.println("Patient Not Found");
        }

        // Sort patients
        h.sortPatients();

        System.out.println("\nPATIENTS AFTER SORTING");
        h.displayAllPatients();

        // Binary Search
        System.out.print("\nEnter Patient ID for Binary Search: ");
        id = sc.nextInt();

        p = h.binarySearch(id);

        if (p != null) {
            System.out.println("Patient Found:");
            p.displayData();
        }
        else {
            System.out.println("Patient Not Found");
        }

        // Recursive count
        int seniorCount = h.countSeniorPatients(0);

        System.out.println("\nNumber of Senior Citizens: "
                + seniorCount);

        // Recursive total bill
        double totalBill = h.calculateTotalBill(0);

        System.out.println("Total Hospital Bill: "
                + totalBill);

        sc.close();
    }
}

