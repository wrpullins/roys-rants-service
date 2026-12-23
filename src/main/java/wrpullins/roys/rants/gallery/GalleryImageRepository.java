package wrpullins.roys.rants.gallery;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GalleryImageRepository extends JpaRepository<GalleryImageDbo, Long> {
}