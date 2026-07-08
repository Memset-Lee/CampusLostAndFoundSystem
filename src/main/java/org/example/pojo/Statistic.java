package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Statistic {
    private Long totalItemCount;
    private Long processingItemCount;
    private Long recoveredItemCount;
    private Long unrecoveredItemCount;
}
