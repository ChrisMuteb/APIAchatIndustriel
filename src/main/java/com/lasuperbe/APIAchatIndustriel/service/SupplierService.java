package com.lasuperbe.APIAchatIndustriel.service;

import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielNotFoundException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielValidationErrorException;
import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;
import org.springframework.data.repository.query.Param;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SupplierService {
    public List<Supplier> fetchAllSuppliers();
    public Supplier fetchASupplier(Integer id);
    public Optional<Supplier> createASupplier(SupplierDTO supplierDTO) throws InvocationTargetException;
    public Supplier updateASupplier(SupplierDTO supplierDTO, Integer id) throws APIAchatIndustrielNotFoundException, InvocationTargetException;
    public Integer updateASupplierField(Map<String, Object> propertyToUpdate, Integer id) throws APIAchatIndustrielNotFoundException;
    public Integer deleteASupplier(Integer id);

    public Optional<Supplier> fetchLastSupplierInserted(String name, String siret);
    public Optional<Supplier> fetchSupplierById(Integer id);
}
