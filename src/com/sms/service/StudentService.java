package com.sms.service;

import com.sms.exception.*;
import com.sms.model.Student;
import com.sms.storage.StudentStorage;
import java.io.IOException;
import java.util.*;

/** Business logic. Uses a Map for fast lookup by ID. */
public class StudentService {
    private final StudentStorage storage;
    private Map<Integer, Student> students = new LinkedHashMap<>();

    public StudentService(StudentStorage storage) throws IOException {
        this.storage = storage;
        for (Student s : storage.load()) students.put(s.getId(), s);
    }

    public boolean exists(int id) { return students.containsKey(id); }

    public void add(Student s) throws DuplicateStudentException, IOException {
        if (exists(s.getId())) throw new DuplicateStudentException(s.getId());
        Map<Integer, Student> copy = new LinkedHashMap<>(students);
        copy.put(s.getId(), s);
        commit(copy);
    }

    public Student find(int id) throws StudentNotFoundException {
        Student s = students.get(id);
        if (s == null) throw new StudentNotFoundException(id);
        return s;
    }

    public void update(Student s) throws StudentNotFoundException, IOException {
        find(s.getId());
        Map<Integer, Student> copy = new LinkedHashMap<>(students);
        copy.put(s.getId(), s);
        commit(copy);
    }

    public void delete(int id) throws StudentNotFoundException, IOException {
        find(id);
        Map<Integer, Student> copy = new LinkedHashMap<>(students);
        copy.remove(id);
        commit(copy);
    }

    public List<Student> getAll(Comparator<Student> order) {
        List<Student> list = new ArrayList<>(students.values());
        list.sort(order);
        return list;
    }

    public List<Student> searchByName(String text) {
        List<Student> result = new ArrayList<>();
        for (Student s : students.values()) {
            if (s.getName().toLowerCase().contains(text.toLowerCase())) result.add(s);
        }
        return result;
    }

    /** Course name -> number of students (TreeMap keeps it sorted). */
    public Map<String, Integer> countByCourse() {
        Map<String, Integer> counts = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Student s : students.values()) counts.merge(s.getCourse(), 1, Integer::sum);
        return counts;
    }

    /** Memory changes only if saving to file succeeds. */
    private void commit(Map<Integer, Student> updated) throws IOException {
        storage.save(updated.values());
        students = updated;
    }
}
