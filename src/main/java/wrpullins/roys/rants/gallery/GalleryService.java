package wrpullins.roys.rants.gallery;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import wrpullins.roys.rants.exceptions.ResourceNotFoundException;
import wrpullins.roys.rants.gallery.dto.GalleryImageDataResponse;
import wrpullins.roys.rants.gallery.dto.GalleryImageResponse;

import java.io.IOException;
import java.security.Principal;
import java.util.List;

@Service
@AllArgsConstructor
public class GalleryService {

    private static final long MAX_IMAGE_SIZE_BYTES = 10 * 1024 * 1024; // 10MB

    private final GalleryImageRepository galleryImageRepository;

    public GalleryImageResponse uploadImage(
            String title,
            String description,
            MultipartFile file,
            Principal principal
    ) {
        validateInput(title, description, file);

        String username = principal.getName();

        try {
            GalleryImageDbo saved = galleryImageRepository.save(
                    GalleryImageDbo.builder()
                            .creationUser(username)
                            .title(title.trim())
                            .description(description.trim())
                            .fileName(safeFileName(file.getOriginalFilename()))
                            .contentType(file.getContentType())
                            .fileSize(file.getSize())
                            .imageData(file.getBytes())
                            .build()
            );

            return toResponse(saved);
        } catch (IOException e) {
            throw new IllegalArgumentException("Unable to read image bytes.");
        }
    }

    public List<GalleryImageResponse> getAllImages() {
        return galleryImageRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public GalleryImageDataResponse getImageData(Long id) {
        GalleryImageDbo image = galleryImageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gallery image not found for id: " + id));

        return GalleryImageDataResponse.builder()
                .contentType(image.getContentType())
                .fileName(image.getFileName())
                .imageData(image.getImageData())
                .build();
    }

    private void validateInput(String title, String description, MultipartFile file) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is required.");
        }

        if (title.length() > 255) {
            throw new IllegalArgumentException("Title must be <= 255 characters.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required.");
        }

        if (description.length() > 2000) {
            throw new IllegalArgumentException("Description must be <= 2000 characters.");
        }

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Image file is required.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only image uploads are allowed.");
        }

        if (file.getSize() > MAX_IMAGE_SIZE_BYTES) {
            throw new IllegalArgumentException("Image exceeds max size of 10MB.");
        }
    }

    private String safeFileName(String originalFilename) {
        return (originalFilename == null || originalFilename.isBlank())
                ? "uploaded-image"
                : originalFilename.trim();
    }

    private GalleryImageResponse toResponse(GalleryImageDbo dbo) {
        return GalleryImageResponse.builder()
                .id(dbo.getId())
                .creationUser(dbo.getCreationUser())
                .creationDateTime(dbo.getCreationDateTime())
                .modificationDateTime(dbo.getModificationDateTime())
                .title(dbo.getTitle())
                .description(dbo.getDescription())
                .fileName(dbo.getFileName())
                .contentType(dbo.getContentType())
                .fileSize(dbo.getFileSize())
                .build();
    }
}