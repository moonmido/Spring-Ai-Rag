package com.Test_Rag.Rag_Ai;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.util.List;

@Service
public class RagService{

@Value("classpath:/Pdfs/RECU DE PAIEMENT.pdf")
private Resource pdfFile;

@Value("store.json")
private String storeFile;


@Bean
public SimpleVectorStore simpleVectorStore(EmbeddingModel embeddingModel){
    SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();
    Path filePath = Path.of("src","main","resources","store");
    File file = new File(filePath.toFile(), storeFile);

    if(!file.exists()){
        PagePdfDocumentReader reader = new PagePdfDocumentReader(pdfFile);
        List<Document> documents = reader.get();
        TextSplitter textSplitter = TokenTextSplitter.builder()
                .withChunkSize(256)
                .build();
        List<Document> chunks = textSplitter.apply(documents);
        vectorStore.add(chunks);
        vectorStore.save(file);
    }else{
        vectorStore.load(file);
    }

return vectorStore;
}




}
