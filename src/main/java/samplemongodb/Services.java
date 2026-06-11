package samplemongodb;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Services {

    @Autowired
    private Respository repository;

    public Entity saveEmployee(Entity entity) {
        return repository.save(entity);
    }


    public List<Entity> getAllEmployees() {
        return repository.findAll();
    }

    public Entity getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);
    }


    public Entity updateEmployee(Long id, Entity employee) {
        Entity emp = repository.findById(id).orElse(null);

        if (emp != null) {
            emp.setName(employee.getName());
            emp.setEmail(employee.getEmail());
            emp.setSalary(employee.getSalary());

            return repository.save(emp);
        }

        return null;
    }

    // DELETE
    public String deleteEmployee(Long id) {
        repository.deleteById(id);
        return "Employee Deleted Successfully";
    }
}
