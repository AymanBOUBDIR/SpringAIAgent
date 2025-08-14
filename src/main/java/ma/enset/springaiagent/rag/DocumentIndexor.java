package ma.enset.springaiagent.rag;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaEmbeddingModel;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Component
public class DocumentIndexor {

    // PDF file in resources/pdfs/
    @Value("classpath:/pdfs/cv.pdf")
    private Resource pdfResource;

    private final String storeFileName = "store.json";

    // Embedding model bean
    // Vector store bean
    @Bean
    public SimpleVectorStore getVectorStore(EmbeddingModel embeddingModel) throws Exception {

        SimpleVectorStore vectorStore = SimpleVectorStore.builder(embeddingModel).build();

        // Store folder outside resources to allow writing
        Path storePath = Paths.get("store");
        if (!storePath.toFile().exists()) {
            storePath.toFile().mkdirs();
        }

        File storeFile = new File(storePath.toFile(), storeFileName);

        if (!storeFile.exists()) {
            // Read PDF
            PagePdfDocumentReader reader = new PagePdfDocumentReader(pdfResource);
            List<Document> documents = reader.get();

            // Split PDF into chunks
            TextSplitter textSplitter = new TokenTextSplitter();
            List<Document> chunks = textSplitter.apply(documents);

            // Add chunks to vector store and save
            vectorStore.add(chunks);
            vectorStore.save(storeFile);
        } else {
            // Load existing vector store
            vectorStore.load(storeFile);
        }

        return vectorStore;
    }
}
