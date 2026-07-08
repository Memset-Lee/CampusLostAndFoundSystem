package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimResult {
    private Long claimResultId;
    private Long itemId;
    private String claimant;
    private String claimResult;
}
