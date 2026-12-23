package wrpullins.roys.rants.blog;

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
@Table(name = "blog_entry")
public class BlogEntryDbo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255, updatable = false)
    private String creationUser;

    @Column(nullable = false, updatable = false)
    private LocalDateTime creationDateTime;

    @Column(nullable = false)
    private LocalDateTime modificationDateTime;

    @Column(nullable = false, length = 1000)
    private String title;

    @Lob
    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String content;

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