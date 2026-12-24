package com.lasuperbe.APIAchatIndustriel.mapper;

import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;

public class SupplierMapper {

    public static Supplier mapperSupplierDTOToSupplier(SupplierDTO supplierDTO, Supplier supplier){
        supplier.setName(supplierDTO.getName());
        supplier.setSiret(supplierDTO.getSiret());
        supplier.setCountry(supplierDTO.getCountry());
        supplier.setCity(supplierDTO.getCity());
        supplier.setEmail(supplierDTO.getEmail());

        return supplier;
    }
}
