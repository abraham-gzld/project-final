package magd.app_employee.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import magd.app_employee.Service.DepartamentService;
import magd.app_employee.dto.DepartamentRequest;
import magd.app_employee.dto.DepartamentResponse;





@AllArgsConstructor 
@RestController 
@RequestMapping("/api/departament")
public class DepartamentController {

    private final DepartamentService departamentService;

    @GetMapping()
    public ResponseEntity<List<DepartamentResponse>> getAllDepartaments() {
        var departaments = departamentService.getAllDepartament();
        if(departaments.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(departaments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentResponse> getDepartamentById(@PathVariable Integer id) {
        var entity = departamentService.getDepartamentById(id);
        if(entity == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entity);
    }

    @PostMapping()
    public ResponseEntity<DepartamentResponse> createDepartament(@Valid @RequestBody DepartamentRequest request) {
        var entity = departamentService.createDepartament(request);
        return ResponseEntity.ok(entity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentResponse> updateDepartament(@PathVariable Integer id, @Valid @RequestBody DepartamentRequest request) {
        var entity = departamentService.getDepartamentById(id);
        if(entity == null){
            ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(departamentService.updateDepartament(id, request));
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<DepartamentResponse> deleteDepartament(@PathVariable Integer id){
        var entity = departamentService.getDepartamentById(id);
        if(entity == null){
            return ResponseEntity.notFound().build();
        }
        departamentService.deleteDepartament(id);
        return ResponseEntity.ok(entity);
    }
    
}
