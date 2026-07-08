package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    private Long itemId;
    private String itemName;
    private String itemDescription;
    private String imageUrl;
    private String foundLocation;
    private String claimLocation;
    private String releaser;
    private String claimant;
    private String releaseStatus;
    private String claimStatus;
}
