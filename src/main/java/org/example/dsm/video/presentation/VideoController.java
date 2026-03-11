package org.example.dsm.video.presentation;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.example.dsm.video.presentation.dto.request.VideoRequestDTO;
import org.example.dsm.video.service.VideoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class VideoController {

    private final VideoService videoService;

    @PostMapping
    public void createBoard(@RequestBody VideoRequestDTO videoRequestDTO) {
        videoService.createVideo(videoRequestDTO);
    }
}
