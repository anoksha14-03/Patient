import java.util.Scanner;
class Patient {
    private int patientId;
    private String patientName;
    private int age;
    private double billAmount;
    Patient() {
    }

    Patient(int patientId, String patientName, int age, double billAmount) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.billAmount = billAmount;
    }
    void inputData() {
      	Scanner sc=new Scanner(System.in);
        System.out.print("Enter Patient ID: ");
        patientId = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        patientName = sc.nextLine();

        System.out.print("Enter Age: ");
        age = sc.nextInt();

        System.out.print("Enter Bill Amount: ");
        billAmount = sc.nextDouble();
    }

    // Display patient details
    void displayData() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Bill Amount: " + billAmount);
        System.out.println("----------------------");
    }

    // Check senior citizen
    boolean isSeniorCitizen() {
        return age > 60;
    }

    // Getter methods
    int getPatientId() {
        return patientId;
    }

    int getAge() {
        return age;
    }

    double getBillAmount() {
        return billAmount;
    }
}
