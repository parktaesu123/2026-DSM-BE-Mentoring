package org.example.dsm.video.domain.repository;

import org.example.dsm.video.domain.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
}
