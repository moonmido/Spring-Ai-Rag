package com.Test_Rag.Rag_Ai;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    private RagService service;

    @Autowired
    private EmbeddingModel embeddingModel;

    @PostMapping("/rag")
    public SimpleVectorStore SetVectore(){
       return service.simpleVectorStore(embeddingModel);
    }

}
