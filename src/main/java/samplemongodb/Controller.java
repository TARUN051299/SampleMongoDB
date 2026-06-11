package samplemongodb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")

public class Controller {
    @Autowired
    private Services service;

    // CREATE
    @PostMapping
    public Entity createEmployee(@RequestBody Entity employee) {
        return service.saveEmployee(employee);
    }

    // READ ALL
    @GetMapping
    public List<Entity> getEmployees() {
        return service.getAllEmployees();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Entity getEmployee(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Entity updateEmployee(
            @PathVariable Long id,
            @RequestBody Entity entity) {
        return service.updateEmployee(id, entity);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return service.deleteEmployee(id);
    }
}



