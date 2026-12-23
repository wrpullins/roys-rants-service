package wrpullins.roys.rants.gallery.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class GalleryImageResponse {
    private Long id;
    private String creationUser;
    private LocalDateTime creationDateTime;
    private LocalDateTime modificationDateTime;
    private String title;
    private String description;
    private String fileName;
    private String contentType;
    private Long fileSize;
}