package org.example;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Creăm câțiva studenți
        Student s1 = new Student("Nedelea", "Daniel Valentin", 321);
        s1.adaugaNota(4);
        s1.adaugaNota(1);
        s1.adaugaNota(1);
        s1.adaugaNota(3);
        s1.adaugaNota(5);

        Student s2 = new Student("Pop", "Nicole", 321);
        s2.adaugaNota(10);
        s2.adaugaNota(9);
        s2.adaugaNota(10);
        s2.adaugaNota(6);
        s2.adaugaNota(8);

        Student s3 = new Student("Popa", "Raul", 321);
        s3.adaugaNota(4);
        s3.adaugaNota(8);
        s3.adaugaNota(10);
        s3.adaugaNota(6);
        s3.adaugaNota(5);

        Student s4 = new Student("Popa", "Paul", 331);
        s4.adaugaNota(4);
        s4.adaugaNota(8);
        s4.adaugaNota(10);
        s4.adaugaNota(6);
        s4.adaugaNota(5);

        s1.calculeazaMedie();
        s2.calculeazaMedie();
        s3.calculeazaMedie();
        s4.calculeazaMedie();

        HashMap<Integer, List<Student>> studenti = new HashMap<>();

        adaugaStudentInGrupa(studenti, s1);
        adaugaStudentInGrupa(studenti, s2);
        adaugaStudentInGrupa(studenti, s3);

        for (Map.Entry<Integer, List<Student>> entry : studenti.entrySet()) {
            int grupa = entry.getKey();
            List<Student> lista = entry.getValue();

            System.out.println("\n--- Grupa " + grupa + " ---");
            double sumaMedii = 0;

            System.out.println("Studenti cu medie > 5:");
            for (Student s : lista) {
                sumaMedii += s.getMedie();
                if (s.getMedie() > 5) {
                    System.out.println(s.getNume() + " " + s.getPrenume() + " -> medie: " + String.format("%.2f", s.getMedie()));
                }
            }

            double medieGrupa = sumaMedii / lista.size();
            System.out.println("Media grupei: " + String.format("%.2f", medieGrupa));
        }
    }
    private static void adaugaStudentInGrupa(HashMap<Integer, List<Student>> map, Student student) {
        map.computeIfAbsent(student.getGrupa(), k -> new ArrayList<>()).add(student);
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

}
