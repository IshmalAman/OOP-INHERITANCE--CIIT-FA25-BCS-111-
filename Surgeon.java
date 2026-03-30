class Surgeon extends Doctor {
    private String surgeryType;
    private int operationRoomNumber;

    public Surgeon(String name, int id, String specialization, int experienceYears,
                   String surgeryType, int operationRoomNumber) {
        super(name, id, specialization, experienceYears);
        this.surgeryType = surgeryType;
        this.operationRoomNumber = operationRoomNumber;
        System.out.println("Surgeon constructor called");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Surgery Type: " + surgeryType);
        System.out.println("Operation Room No: " + operationRoomNumber);
    }

    @Override
    public void calculateValue() {
        System.out.println("Surgeon complexity score: " + (operationRoomNumber * 5));
    }

    public void performSurgery() {
        System.out.println("Surgeon is performing " + surgeryType + " surgery.");
    }
 }