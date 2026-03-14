package PraktikumPemlan;

public class Student {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private double average;
    
    private static int sumStudent = 0;

    public static void jumlahObjek() {
        System.out.println("Jumlah siswa adalah : " + sumStudent);
    }

    public Student() {
        name = "";
        address = "";
        age = 0;
        sumStudent++;
    }
    
    public Student(String name, String address, int age) {
        this.name = name;
        this.address = address;
        this.age = age;
        sumStudent++;
    }

    public Student(double mathGrade, double englishGrade, double scienceGrade) {
        this.mathGrade = mathGrade;
        this.englishGrade = englishGrade;
        this.scienceGrade = scienceGrade;
    }

    public void setName(String name){  
        this.name = name;
    }

    public void setAddress(String address){
        this.address = address;
    }

    public void setAge(int age){
        this.age = age;
    }
    
    public void setMath(int mathGrade){
        this.mathGrade = mathGrade;
    }

    public void setEnglish(int englishGrade){
        this.englishGrade = englishGrade;
    }

    public void setScience(int scienceGrade){
        this.scienceGrade = scienceGrade;
    }

   

    public void setAverage() {
        this.average = getAverage();
    }

    private double getAverage(){
        double result = 0;
        result = (mathGrade+scienceGrade+englishGrade) / 3.0;
        return result;
    }

    public boolean statusAkhir() {
        return getAverage() >= 61;
    }

    public String hasilAkhir() {
        if (statusAkhir()) {
            return ("lulus");
        } else {
            return ("remidi");
        }
    }

    public void displayMessage(){
        setAverage();

        System.out.println("Siswa dengan nama "+name);
        System.out.println("beramalat di "+address);
        System.out.println("berumur "+age);
        System.out.println("mempunyai nilai rata rata " + getAverage());
        System.out.println("status akhir anda adalah " + hasilAkhir());
    }  
}
