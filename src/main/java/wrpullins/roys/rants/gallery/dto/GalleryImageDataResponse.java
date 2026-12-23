package wrpullins.roys.rants.gallery.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GalleryImageDataResponse {
    private String contentType;
    private String fileName;
    private byte[] imageData;
}