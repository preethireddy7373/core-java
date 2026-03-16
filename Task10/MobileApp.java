class MobileApp 
{
    public static void register(String patientName, String symptom, String email, Long mobile)
    {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Symptom: " + symptom);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
    }

    public static void main(String[] args)
    {
        register("Rahul", "Fever", "rahul@gmail.com", 9876543210L);
    }
}