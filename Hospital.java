class Hospital {
    Patient[] patients;
    int n;

    Hospital(Patient[] patients, int n) {
        this.patients = patients;
        this.n = n;
    }
    Patient linearSearch(int id) {
        for (int i = 0; i < n; i++) {
            if (patients[i].getPatientId() == id) {
                return patients[i];
            }
        }
        return null;
    }
    void sortPatients() {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (patients[j].getPatientId() >
                    patients[j + 1].getPatientId()) {

                    Patient temp = patients[j];
                    patients[j] = patients[j + 1];
                    patients[j + 1] = temp;
                }
            }
        }
    }
    Patient binarySearch(int id) {
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (patients[mid].getPatientId() == id) {
                return patients[mid];
            }
            else if (patients[mid].getPatientId() < id) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        return null;
    }
    int countSeniorPatients(int index) {
        if (index == n) {
            return 0;
        }

        if (patients[index].isSeniorCitizen()) {
            return 1 + countSeniorPatients(index + 1);
        }
        else {
            return countSeniorPatients(index + 1);
        }
    }
    double calculateTotalBill(int index) {
        if (index == n) {
            return 0;
        }

        return patients[index].getBillAmount()
                + calculateTotalBill(index + 1);
    }
    void displayAllPatients() {
        for (int i = 0; i < n; i++) {
            patients[i].displayData();
        }
    }
}
