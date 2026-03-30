class Doctor extends HospitalMember {
    private String specialization;
    private int experienceYears;

    
    public Doctor(String name, int id, String specialization, int experienceYears) {
        super(name, id); 
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        System.out.println("Doctor constructor called");
    }

    
    @Override
    public void displayInfo() {
        super.displayInfo(); 
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience Years: " + experienceYears);
    }

    
    @Override
    public void calculateValue() {
        System.out.println("Doctor experience score: " + (experienceYears * 10));
    }

    
    public void treatPatient() {
        System.out.println("Doctor is treating a patient.");
    }

   
    @Override
    public String toString() {
        return super.toString() + 
               ", Doctor [Specialization=" + specialization + 
               ", Experience=" + experienceYears + "]";
    }
}