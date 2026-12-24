package com.abhishek.isp.dto.response;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataPlanResponseDTO
{
    private Long id;

    private String dataPlanName;

    private String dataPlanProvider;

    private Double dataPlanPrice;

    private Double dataPlanQuota;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
