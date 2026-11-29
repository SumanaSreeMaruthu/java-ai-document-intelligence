package dev.sumana.portfolio.repository;
import java.util.List;
import dev.sumana.portfolio.entity.DocumentTag;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DocumentTagRepository extends JpaRepository<DocumentTag,Long> {
 List<DocumentTag> findByDocumentIdOrderByCreatedAtDesc(Long documentId);
}