package pro.pushpak.JPaRelationships.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.JPaRelationships.model.Department;
import pro.pushpak.JPaRelationships.service.DepartmentService;
import pro.pushpak.JPaRelationships.service.StudentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    DepartmentController(DepartmentService departmentService){
        this.departmentService=departmentService;
    }

    @PostMapping
    public ResponseEntity<String> createDepartment(
            @RequestBody Department department){

        departmentService.makeDepartment(department);
        return ResponseEntity.ok("DONE");
    }

    @PostMapping("/withStudent")
    public ResponseEntity<String> createDepartment(
            @RequestBody Department department,
            @RequestParam String studentName){

        departmentService.makeDepartment(department,studentName);
        return ResponseEntity.ok("DONE");
    }

}
