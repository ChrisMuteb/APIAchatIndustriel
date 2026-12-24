package com.lasuperbe.APIAchatIndustriel.service;

import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;

import java.util.List;
import java.util.Map;

public interface ArticleService {
    public List<Supplier> fetchAllArticles();
    public Supplier fetchAnArticle(Integer id);
    public Integer createAnArticle(SupplierDTO supplierDTO);
    public Integer updateAnArticle(SupplierDTO supplierDTO, Integer id);
    public Integer updateAnArticleField(Map<String, String> propertyToUpdate, Integer id);
    public Integer deleteAnArticle(Integer id);
}
