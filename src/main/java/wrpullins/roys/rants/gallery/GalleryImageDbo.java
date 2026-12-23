package wrpullins.roys.rants.gallery;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "gallery_image")
public class GalleryImageDbo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255, updatable = false)
    private String creationUser;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creationDateTime;

    @Column(nullable = false)
    private LocalDateTime modificationDateTime;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, length = 255)
    private String fileName;

    @Column(nullable = false, length = 100)
    private String contentType;

    @Column(nullable = false)
    private Long fileSize;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(nullable = false, columnDefinition = "LONGBLOB")
    private byte[] imageData;

    @PrePersist
    public void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.creationDateTime = now;
        this.modificationDateTime = now;
    }

    @PreUpdate
    public void onUpdate() {
        this.modificationDateTime = LocalDateTime.now();
    }
}