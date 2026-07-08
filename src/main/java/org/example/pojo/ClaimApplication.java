package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimApplication {
    private Long claimResultId;
    private String itemName;
    private String itemDescription;
    private String imageUrl;
    private String foundLocation;
    private String claimLocation;
    private String claimant;
    private String claimResult;
}
