package com.lasuperbe.APIAchatIndustriel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/article")
public class ArticleController {

    @GetMapping("/")
    public ResponseEntity<String> testArticle(){
        return ResponseEntity.status(HttpStatus.OK).body("Article is up and running!");
    }
}
