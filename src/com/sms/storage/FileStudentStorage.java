package com.sms.storage;

import com.sms.model.Student;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Stores students in a CSV text file. */
public class FileStudentStorage implements StudentStorage {
    private final Path file;

    public FileStudentStorage(String fileName) {
        this.file = Paths.get(fileName);
    }

    @Override
    public List<Student> load() throws IOException {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(file)) return students;   // first run

        boolean badLineFound = false;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    String[] p = line.split(",", -1);
                    if (p.length != 6) throw new IllegalArgumentException();
                    students.add(new Student(Integer.parseInt(p[0]), p[1],
                            Integer.parseInt(p[2]), p[3], p[4], Double.parseDouble(p[5])));
                } catch (IllegalArgumentException e) {
                    badLineFound = true;
                    System.out.println("Warning: skipped damaged line: " + line);
                }
            }
        }
        if (badLineFound) {   // keep a copy so nothing is lost on the next save
            Path backup = Paths.get(file.toString() + ".bak");
            Files.copy(file, backup, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Original file backed up to " + backup);
        }
        return students;
    }

    @Override
    public void save(Collection<Student> students) throws IOException {
        Path temp = Paths.get(file.toString() + ".tmp");
        try (BufferedWriter writer = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            for (Student s : students) {
                writer.write(s.getId() + "," + s.getName() + "," + s.getAge() + ","
                        + s.getEmail() + "," + s.getCourse() + "," + s.getMarks());
                writer.newLine();
            }
        }
        // replace the old file only after the new one is fully written
        Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
    }
}
