package javaweb.btth.controller;

import javaweb.btth.model.enitty.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    @GetMapping(
            value = "/sinhvien",
            produces = {"application/json", "application/xml"}
    )
    public List<Student> getDanhSach() {
        return Arrays.asList(
                new Student("SV001", "Nguyễn Văn A", 8.5),
                new Student("SV002", "Trần Thị B", 7.0),
                new Student("SV003", "Lê Văn C", 9.0)
        );
    }
}
