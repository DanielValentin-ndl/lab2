package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String nume;
    private String prenume;
    private int grupa;
    private double medie;
    private List<Integer> note = new ArrayList<>();

    public Student(String nume, String prenume, int grupa) {
        this.nume = nume;
        this.prenume = prenume;
        this.grupa = grupa;
    }

    public void adaugaNota(int nota) {
        if (note.size() < 5) {
            note.add(nota);
        }
    }

    public String getNume() {
        return nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public int getGrupa() {
        return grupa;
    }

    public double getMedie() {
        return medie;
    }

    public void calculeazaMedie(){
        double suma = 0;
        for (Integer i : this.note) {
            suma += i;
        }
        this.medie = suma / this.note.size();
    }

    @Override
    public String toString() {
        return "Student{" +
                "nume='" + nume + '\'' +
                ", prenume='" + prenume + '\'' +
                ", grupa=" + grupa +
                ", medie=" + medie +
                ", note=" + note +
                '}';
    }
}
