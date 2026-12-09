package pro.pushpak.RealWorldPerformance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pro.pushpak.RealWorldPerformance.model.Department;
import pro.pushpak.RealWorldPerformance.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private DepartmentService departmentService;

    DepartmentController(DepartmentService departmentService){
        this.departmentService=departmentService;
    }

    @PostMapping
    public ResponseEntity<String> createDepartment(@RequestBody Department department){
        departmentService.makeDepartment(department);
        return ResponseEntity.ok("Department created");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.ok("department removed");
    }
}
