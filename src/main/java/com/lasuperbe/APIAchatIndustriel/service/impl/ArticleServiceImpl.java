package com.lasuperbe.APIAchatIndustriel.service.impl;

import com.lasuperbe.APIAchatIndustriel.model.dto.SupplierDTO;
import com.lasuperbe.APIAchatIndustriel.model.entity.Supplier;
import com.lasuperbe.APIAchatIndustriel.service.ArticleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Override
    public List<Supplier> fetchAllArticles() {
        return List.of();
    }

    @Override
    public Supplier fetchAnArticle(Integer id) {
        return null;
    }

    @Override
    public Integer createAnArticle(SupplierDTO supplierDTO) {
        return 0;
    }

    @Override
    public Integer updateAnArticle(SupplierDTO supplierDTO, Integer id) {
        return 0;
    }

    @Override
    public Integer updateAnArticleField(Map<String, String> propertyToUpdate, Integer id) {
        return 0;
    }

    @Override
    public Integer deleteAnArticle(Integer id) {
        return 0;
    }
}
