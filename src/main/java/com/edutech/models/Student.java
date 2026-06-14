package com.edutech.models;

public class Student {
    public String name;
    public String nim;
    public String major;
    private double gpa;

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public Student(String name, String nim, String major, double gpa) {
        this.name = name;
        this.nim = nim;
        this.major = major;
        this.gpa = gpa;
    }

    public void checkKelulusan() {
        if (gpa >= 3.0) {
            System.out.println("Status : lulus");
        } else {
            System.out.println("Status : tidak lulus");
        }
    }

    public void hitungPredikat() {
        if (gpa >= 3.75) {
            System.out.println("Predikat : Dengan Pujian");
        } else if (gpa >= 3.5 && gpa < 3.75) {
            System.out.println("Predikat : Sangat Memuaskan");
        } else if (gpa >= 3.0 && gpa < 3.5) {
            System.out.println("Predikat : Memuaskan");
        } else {
            System.out.println("Predikat : Perlu Perbaikan");
        }
    }

    public void tampilkanInfo() {
        System.out.println("----------------------");
        System.out.println("Data Mahasiswa :");
        System.out.println("Nama : " + name);
        System.out.println("NIM : " + nim);
        System.out.println("Jurusan : " + major);
        System.out.println("IPK : " + gpa);
        checkKelulusan();
        hitungPredikat();
    }

}
