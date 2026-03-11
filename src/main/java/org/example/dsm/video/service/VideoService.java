package org.example.dsm.video.service;

import lombok.RequiredArgsConstructor;
import org.example.dsm.video.domain.Video;
import org.example.dsm.video.domain.repository.VideoRepository;
import org.example.dsm.video.presentation.dto.request.VideoRequestDTO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class VideoService {

    private final VideoRepository videoRepository;

    public void createVideo(VideoRequestDTO videoRequestDTO) {
        Video video = new Video(videoRequestDTO.getTitle(), videoRequestDTO.getContent());
        videoRepository.save(video);
    }
}
