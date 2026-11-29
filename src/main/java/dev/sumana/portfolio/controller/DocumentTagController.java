package dev.sumana.portfolio.controller;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import dev.sumana.portfolio.entity.DocumentTag;
import dev.sumana.portfolio.service.DocumentTagService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/document-tags")
public class DocumentTagController {
 public record CreateRequest(@NotBlank @Size(max=2000) String label){}
 private final DocumentTagService service;
 public DocumentTagController(DocumentTagService service){this.service=service;}
 @GetMapping("/owner/{documentId}")
 public List<DocumentTag> list(@PathVariable Long documentId){return service.list(documentId);}
 @PostMapping("/owner/{documentId}")
 @ResponseStatus(HttpStatus.CREATED)
 public DocumentTag create(@PathVariable Long documentId,@Valid @RequestBody CreateRequest request){return service.create(documentId,request.label());}
 @PatchMapping("/{id}/resolve")
 public DocumentTag resolve(@PathVariable Long id){return service.resolve(id);}
}