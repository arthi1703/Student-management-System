package com.sms.storage;

import com.sms.model.Student;
import java.io.IOException;
import java.util.Collection;
import java.util.List;

/** Interface: the service does not care how data is stored. */
public interface StudentStorage {
    List<Student> load() throws IOException;
    void save(Collection<Student> students) throws IOException;
}
