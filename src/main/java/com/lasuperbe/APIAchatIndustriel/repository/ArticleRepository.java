package com.lasuperbe.APIAchatIndustriel.repository;

import com.lasuperbe.APIAchatIndustriel.model.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Integer> {
}
