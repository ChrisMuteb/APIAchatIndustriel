package com.lasuperbe.APIAchatIndustriel.controller;

import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielBadRequestException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielConfiltException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielNotFoundException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielValidationErrorException;
import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;
import com.lasuperbe.APIAchatIndustriel.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/v1/suppliers")
public class SupplierController {
    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> testSupplier(){
        return ResponseEntity.status(HttpStatus.OK).body("Supplier is up and running!");
    }

    @GetMapping("/")
    public ResponseEntity<List<Supplier>> fetchAllSuppliers() throws APIAchatIndustrielNotFoundException {

        try{
            List<Supplier> resultService = this.supplierService.fetchAllSuppliers();
            return ResponseEntity.status(HttpStatus.OK).body(resultService);
        }catch (Exception e){
            throw new APIAchatIndustrielNotFoundException("Data not found");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> fetchASupplier(@PathVariable("id") Integer id) throws APIAchatIndustrielNotFoundException, APIAchatIndustrielBadRequestException {

        Supplier supplier = this.supplierService.fetchASupplier(id);

        if(supplier == null) throw new APIAchatIndustrielNotFoundException("Supplier with id " + id + " is not found");

        return ResponseEntity.status(HttpStatus.OK).body(supplier);
    }

    @PostMapping("/")
    public ResponseEntity<Supplier> createASupplier(@RequestBody SupplierDTO supplierDTO) throws APIAchatIndustrielConfiltException, APIAchatIndustrielValidationErrorException {

        // 400

        // 415

        // 422
        if(supplierDTO == null || supplierDTO.getName().isBlank() || supplierDTO.getSiret().isBlank())
            throw new APIAchatIndustrielValidationErrorException("Le champ ne doit pas etre vide");

        try{

            Optional<Supplier> row = this.supplierService.createASupplier(supplierDTO);

            // NEED TO ADD THE LOCATION
            if(row.isPresent()) return ResponseEntity.status(HttpStatus.CREATED).body(row.get());

        }catch (InvocationTargetException ex){
            // 409
            throw new APIAchatIndustrielConfiltException(ex.getMessage());
        }
        return null;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> updateASupplier(@RequestBody SupplierDTO supplierDTO, @PathVariable("id") Integer id) throws APIAchatIndustrielValidationErrorException, APIAchatIndustrielNotFoundException, APIAchatIndustrielConfiltException {

        // 422
        if(supplierDTO == null || supplierDTO.getName().isBlank() || supplierDTO.getSiret().isBlank())
            throw new APIAchatIndustrielValidationErrorException("Le champ ne doit pas etre vide");

        try{
            Optional<Supplier> row = this.supplierService.fetchSupplierById(id);
            if(row.isEmpty()) throw new APIAchatIndustrielNotFoundException("Supplier with id " + id + " does not exist");

            Supplier result = this.supplierService.updateASupplier(supplierDTO, id);
            return ResponseEntity.status(HttpStatus.OK).body(result);

        }catch (InvocationTargetException ex){
            // 409
            throw new APIAchatIndustrielConfiltException(ex.getMessage());
        }

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Supplier>  updateASupplierField(@PathVariable("id") Integer id, @RequestBody Map<String, Object> supplierField) throws APIAchatIndustrielBadRequestException, APIAchatIndustrielNotFoundException {
        if(supplierField == null || supplierField.isEmpty())
            throw new APIAchatIndustrielBadRequestException("Field must not be empty");

        Optional<Supplier> row = this.supplierService.fetchSupplierById(id);
        if(!row.isPresent())
            throw new APIAchatIndustrielNotFoundException("Supplier with id: " + id + " does not exist");

        Integer result = this.supplierService.updateASupplierField(supplierField, id);

        if(result != 0)
            throw new APIAchatIndustrielNotFoundException("Failure");

        Optional<Supplier> lastCall = this.supplierService.fetchSupplierById(id);

        return ResponseEntity.status(HttpStatus.OK).body(lastCall.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteASupplier(@PathVariable("id") Integer id) throws APIAchatIndustrielNotFoundException {

        Optional<Supplier> row = this.supplierService.fetchSupplierById(id);
        if(!row.isPresent()) throw new APIAchatIndustrielNotFoundException("Supplier id " + id + " does not empty");

        this.supplierService.deleteASupplier(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Supplier id " + id + " has been deleted");
    }
}
