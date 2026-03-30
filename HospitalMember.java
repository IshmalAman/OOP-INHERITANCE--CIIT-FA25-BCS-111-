class HospitalMember {
    private String name;
    private int id;

    public HospitalMember(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("HospitalMember constructor called");
    }

    public void checkIn() {
        System.out.println(name + " has checked in.");
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }

    public void calculateValue() {
        System.out.println("Base hospital member has no specific calculation.");
    }

    
    public String toString() {
        return "HospitalMember [Name=" + name + ", ID=" + id + "]";
    }
}