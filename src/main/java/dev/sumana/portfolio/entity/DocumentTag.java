package dev.sumana.portfolio.entity;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
@Table(name="document_tags")
public class DocumentTag {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private Long documentId;
 @Column(nullable=false,length=2000) private String label;
 @Column(nullable=false,length=32) private String status;
 @Column(nullable=false) private Instant createdAt;
 protected DocumentTag(){}
 public DocumentTag(Long documentId,String label){this.documentId=documentId;this.label=label;this.status="OPEN";this.createdAt=Instant.now();}
 public Long getId(){return id;}
 public Long getDocumentId(){return documentId;}
 public String getLabel(){return label;}
 public String getStatus(){return status;}
 public Instant getCreatedAt(){return createdAt;}
 public void resolve(){this.status="RESOLVED";}
}