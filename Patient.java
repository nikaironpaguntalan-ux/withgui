public class Patient {

    private String name;
    private String birthDate;
    private String sampleID;
    private String address;
    private String physician;
    private char sex;

    public Patient(String name, String birthDate, String sampleID,
                   String address, String physician, char sex) {
        this.name = name;
        this.birthDate = birthDate;
        this.sampleID = sampleID;
        this.address = address;
        this.physician = physician;
        this.sex = sex;
    }

    // ===== GETTERS =====
    public String getName() { return name; }
    public String getBirthDate() { return birthDate; }
    public String getSampleID() { return sampleID; }
    public String getAddress() { return address; }
    public String getPhysician() { return physician; }
    public char getSex() { return sex; }
}
