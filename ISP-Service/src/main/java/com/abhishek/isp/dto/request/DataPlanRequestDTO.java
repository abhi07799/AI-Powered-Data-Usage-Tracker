package com.abhishek.isp.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DataPlanRequestDTO
{
    private String dataPlanName;

    private String dataPlanProvider;

    private Double dataPlanPrice;

    private Double dataPlanQuota;
}
