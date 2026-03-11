package org.example.dsm.video.presentation.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.dsm.video.domain.Video;

@Getter
@AllArgsConstructor
public class VideoRequestDTO {

    private String title;
    private String content;

}
