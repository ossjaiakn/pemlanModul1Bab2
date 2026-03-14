package PraktikumPemlan;
import java.util.*;


public class Main_Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.print("Nama : ");
            String nama = sc.nextLine();

            System.out.print("Alamat : ");
            String alamat = sc.nextLine();

            System.out.print("Umur : ");
            int umur = sc.nextInt();
            sc.nextLine();

            Student s = new Student(nama, alamat, umur);
            students.add(s);

            System.out.print("Tambah siswa lagi? (iya/tidak) : ");
            String pilihan = sc.nextLine();

            if (pilihan.equalsIgnoreCase("tidak")) {
                break;
            }

            System.out.println("");
        }
        
        System.out.println("");
        System.out.println("=========================");
        System.out.println("Data semua siswa :");
        for (Student s : students) {
            s.displayMessage();
            System.out.println("");
        }

        
        Student.jumlahObjek();

        System.out.println("=========================");

        /*Student anna = new Student();
        anna.setName("Anna");
        anna.setAddress("Malang");
        anna.setAge(20);
        anna.setMath(100);
        anna.setScience(89);
        anna.setEnglish(80);
        anna.displayMessage();

        //menggunakan constructor lain
        System.out.println("===================");
        Student chris = new Student("Chris", "Kediri", 21);
        chris.setMath(70);
        chris.setScience(60);
        chris.setEnglish(90);
        chris.displayMessage();

        //siswa dengan nama anna dirubah informasi alamat dan umurnya melalui constructor
        System.out.println("===================");
        anna = new Student("anna", "Batu", 18);
        anna.displayMessage();

        //siswa denagan nama chris dirubah informasi alamat dan umurnya melalui method
        System.out.println("===================");
        chris.setAddress("Surabaya");
        chris.setAge(22);
        chris.displayMessage();*/
    }
}