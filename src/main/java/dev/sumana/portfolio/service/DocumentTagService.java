package dev.sumana.portfolio.service;
import java.util.List;
import dev.sumana.portfolio.entity.DocumentTag;
import dev.sumana.portfolio.repository.DocumentTagRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service
public class DocumentTagService {
 private final DocumentTagRepository repository;
 public DocumentTagService(DocumentTagRepository repository){this.repository=repository;}
 @Transactional(readOnly=true)
 public List<DocumentTag> list(Long documentId){validateId(documentId);return repository.findByDocumentIdOrderByCreatedAtDesc(documentId);}
 @Transactional
 public DocumentTag create(Long documentId,String label){validateId(documentId);if(label==null||label.isBlank()||label.length()>2000)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Document tag text must be 1-2000 characters");return repository.save(new DocumentTag(documentId,label.trim()));}
 @Transactional
 public DocumentTag resolve(Long id){validateId(id);DocumentTag record=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Document tag not found"));record.resolve();return repository.save(record);}
 private void validateId(Long id){if(id==null||id<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid identifier");}
}