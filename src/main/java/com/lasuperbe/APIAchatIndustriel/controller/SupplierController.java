package com.lasuperbe.APIAchatIndustriel.controller;

import com.lasuperbe.APIAchatIndustriel.exception.*;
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

import static com.lasuperbe.APIAchatIndustriel.util.APIAchatIndustrielUtils.isSha256Equals;
import static com.lasuperbe.APIAchatIndustriel.util.APIAchatIndustrielUtils.splitGeneratedToken;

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
    public ResponseEntity<List<Supplier>> fetchAllSuppliers(@RequestHeader Map<String, String> headers) throws APIAchatIndustrielNotFoundException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token == null || token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

        try{
            List<Supplier> resultService = this.supplierService.fetchAllSuppliers();
            return ResponseEntity.status(HttpStatus.OK).body(resultService);
        }catch (Exception e){
            throw new APIAchatIndustrielNotFoundException("Data not found");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> fetchASupplier(@PathVariable("id") Integer id, @RequestHeader Map<String, String> headers) throws APIAchatIndustrielNotFoundException, APIAchatIndustrielBadRequestException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token == null || token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

        Supplier supplier = this.supplierService.fetchASupplier(id);

        if(supplier == null) throw new APIAchatIndustrielNotFoundException("Supplier with id " + id + " is not found");

        return ResponseEntity.status(HttpStatus.OK).body(supplier);
    }

    @PostMapping("/")
    public ResponseEntity<Supplier> createASupplier(@RequestBody SupplierDTO supplierDTO, @RequestHeader Map<String, String> headers) throws APIAchatIndustrielConfiltException, APIAchatIndustrielValidationErrorException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token == null || token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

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
    public ResponseEntity<Supplier> updateASupplier(@RequestBody SupplierDTO supplierDTO, @PathVariable("id") Integer id, @RequestHeader Map<String, String> headers) throws APIAchatIndustrielValidationErrorException, APIAchatIndustrielNotFoundException, APIAchatIndustrielConfiltException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token == null || token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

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
    public ResponseEntity<Supplier>  updateASupplierField(@PathVariable("id") Integer id, @RequestBody Map<String, Object> supplierField, @RequestHeader Map<String, String> headers) throws APIAchatIndustrielBadRequestException, APIAchatIndustrielNotFoundException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token == null || token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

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
    public ResponseEntity<String> deleteASupplier(@PathVariable("id") Integer id, @RequestHeader Map<String, String> headers) throws APIAchatIndustrielNotFoundException, APIAchatIndustrielUnAuthorizedException {

        String token = headers.get("Authorization");
        if(token.isBlank() || !token.contains("Bearer "))
            throw new APIAchatIndustrielUnAuthorizedException("You are not authorized to perform this operation");

        // check the signature if it is mine
        String[] tokenSplit = splitGeneratedToken(token);
        if(!isSha256Equals(tokenSplit[1], tokenSplit[0]))
            throw new APIAchatIndustrielUnAuthorizedException("Not allowed to perform this operation");

        Optional<Supplier> row = this.supplierService.fetchSupplierById(id);
        if(!row.isPresent()) throw new APIAchatIndustrielNotFoundException("Supplier id " + id + " does not empty");

        this.supplierService.deleteASupplier(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Supplier id " + id + " has been deleted");
    }
}
