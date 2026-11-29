package dev.sumana.portfolio.tag;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DocumentTagRepository extends JpaRepository<DocumentTag,Long> {
 List<DocumentTag> findByDocumentIdOrderByCreatedAtDesc(Long documentId);
}