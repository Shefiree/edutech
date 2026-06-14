package com.edutech;

import java.util.Scanner;
import com.edutech.models.Student;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student[] students = new Student[5];
        students[0] = new Student("Fuad", "1", "Informatika", 3.43);
        students[1] = new Student("Reyhan", "2", "Sistem Informasi", 3.22);
        students[2] = new Student("Narji", "3", "Data Sceince", 3.6);
        students[3] = new Student("Agus", "4", "Rekaya Perangkat Lunak", 3.1);
        students[4] = new Student("Rani", "5", "Artificial Inteligent", 4);

        for (Student std : students) {
            std.tampilkanInfo();
        }

        char choice;
        do {
            System.out.println("Apakah anda ingin mengupdate IPK mahasiswa? (y/n)");
            choice = scanner.nextLine().charAt(0);
        } while (choice != 'y' && choice != 'n');
        if (choice == 'y') {
            System.out.println("Masukan nim mahasiswa yang ingin diupdate IPK nya : ");
            String nim = scanner.nextLine();

            Student selectedStudent = null;
            for (Student student : students) {
                if (student.nim.equals(nim)) {
                    selectedStudent = student;
                    break;
                }
            }
            System.out.println("Masukan IPK baru : ");
            double newGpa = scanner.nextDouble();
            selectedStudent.setGpa(newGpa);
            System.out.println("Data mahasiswa setelah diupdate : ");
            selectedStudent.tampilkanInfo();
        } else {
            System.out.println("Tidak ada perubahan yang dilakukan.");
        }
        scanner.close();

    }
}
