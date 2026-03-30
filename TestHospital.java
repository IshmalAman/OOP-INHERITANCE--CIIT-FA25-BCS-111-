public class TestHospital {
    public static void main(String[] args) {

        System.out.println("----- HospitalMember Object -----");
        HospitalMember hm = new HospitalMember("Ali", 101);
        hm.checkIn();
        hm.displayInfo();
        hm.calculateValue();
        System.out.println(hm.toString());

        System.out.println("\n----- Doctor Object -----");
        Doctor d = new Doctor("Ahmed", 102, "Cardiology", 8);
        d.checkIn(); // inherited
        d.displayInfo(); // overridden
        d.calculateValue(); // overridden
        d.treatPatient(); // specific
        System.out.println(d.toString());

        System.out.println("\n----- Surgeon Object -----");
        Surgeon s = new Surgeon("Dr. Sara", 103, "Neurosurgery", 12, "Brain", 5);
        s.checkIn(); // inherited
        s.displayInfo(); // overridden
        s.calculateValue(); // overridden
        s.performSurgery(); // specific
        System.out.println(s.toString());
    }
}