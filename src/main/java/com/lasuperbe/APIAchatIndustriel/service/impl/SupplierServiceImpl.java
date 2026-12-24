package com.lasuperbe.APIAchatIndustriel.service.impl;

import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielNotFoundException;
import com.lasuperbe.APIAchatIndustriel.exception.APIAchatIndustrielValidationErrorException;
import com.lasuperbe.APIAchatIndustriel.mapper.SupplierMapper;
import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;
import com.lasuperbe.APIAchatIndustriel.repository.SupplierRepository;
import com.lasuperbe.APIAchatIndustriel.service.SupplierService;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class SupplierServiceImpl implements SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierServiceImpl(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @Override
    public List<Supplier> fetchAllSuppliers() {
        return this.supplierRepository.fetchAllSuppliers();
    }

    @Override
    public Supplier fetchASupplier(Integer id) {
        return this.supplierRepository.fetchASupplier(id);
    }

    @Override
    public Optional<Supplier> createASupplier(SupplierDTO supplierDTO) throws InvocationTargetException {

        Integer row = this.supplierRepository.createASupplier(
                supplierDTO.getName(), supplierDTO.getSiret(), supplierDTO.getCountry(), supplierDTO.getCity(), supplierDTO.getEmail()
        );

        return fetchLastSupplierInserted(supplierDTO.getName(), supplierDTO.getSiret());
    }

    @Override
    public Supplier updateASupplier(SupplierDTO supplierDTO, Integer id) throws APIAchatIndustrielNotFoundException, InvocationTargetException {

        this.supplierRepository.updateASupplier(
                supplierDTO.getName(), supplierDTO.getSiret(), supplierDTO.getCountry(), supplierDTO.getCity(),
                supplierDTO.getEmail(), id
        );

        // 409

        // 415

        Optional<Supplier> result = fetchSupplierById(id);
        return result.get();
    }

    @Override
    public Integer updateASupplierField(Map<String, Object> propertyToUpdate, Integer id) throws APIAchatIndustrielNotFoundException {

        for(Map.Entry<String, Object> entry: propertyToUpdate.entrySet()){
            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key){
                case "name":
                    this.supplierRepository.updateSupplierName(id, value.toString());
                    break;
                case "city":
                    this.supplierRepository.updateSupplierCity(id, value.toString());
                    break;
                default:
                    throw new APIAchatIndustrielNotFoundException("The key " + key + " is not found");
            }
        }
        return 0;
    }

    @Override
    public Integer deleteASupplier(Integer id) {
        this.supplierRepository.deleteASupplier(id);
        return 0;
    }

    @Override
    public Optional<Supplier> fetchLastSupplierInserted(String name, String siret) {
        return this.supplierRepository.fetchLastSupplierInserted(name, siret);
    }

    @Override
    public Optional<Supplier> fetchSupplierById(Integer id) {
        return this.supplierRepository.fetchSupplierById(id);
    }
}
