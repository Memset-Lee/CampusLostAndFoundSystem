package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseResult {
    private Long releaseResultId;
    private Long itemId;
    private String releaser;
    private String releaseResult;
}
