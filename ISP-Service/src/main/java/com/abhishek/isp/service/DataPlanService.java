package com.abhishek.isp.service;

import com.abhishek.isp.dto.request.DataPlanRequestDTO;
import com.abhishek.isp.dto.response.DataPlanResponseDTO;
import com.abhishek.isp.entity.DataPlanEntity;
import com.abhishek.isp.exception.ResourceNotFoundException;
import com.abhishek.isp.repository.DataPlanRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataPlanService
{
    private final DataPlanRepository dpRepository;
    private final ModelMapper modelMapper;

    @CacheEvict(value = "dataPlans", allEntries = true)
    public DataPlanResponseDTO addDataPlan(DataPlanRequestDTO dataPlanRequestDTO)
    {
        DataPlanEntity dataPlanEntity = modelMapper.map(dataPlanRequestDTO, DataPlanEntity.class);

        return modelMapper.map(dpRepository.save(dataPlanEntity), DataPlanResponseDTO.class);
    }

    public DataPlanResponseDTO getDataPlan(Long dataPlanId)
    {
        DataPlanEntity dataPlanEntity = dpRepository.findById(dataPlanId).orElseThrow(()-> new ResourceNotFoundException("Data Plan Not Found!!"));

        return modelMapper.map(dataPlanEntity, DataPlanResponseDTO.class);
    }

    @Cacheable(value = "dataPlans", key = "'allDataPlans'")
    public List<DataPlanResponseDTO> getAllDataPlans()
    {
        List<DataPlanEntity> dataPlans = dpRepository.findAll();
        return dataPlans.stream().map(dataPlanEntity -> modelMapper.map(dataPlanEntity,  DataPlanResponseDTO.class)).toList();
    }

    @CacheEvict(value = "dataPlans", allEntries = true)
    public DataPlanResponseDTO deleteDataPlan(Long dataPlanId)
    {
        DataPlanEntity dataPlanEntity = dpRepository.findById(dataPlanId).orElseThrow(() -> new ResourceNotFoundException("Data Plan Not Found!!"));
        DataPlanResponseDTO dataPlanResponseDTO = modelMapper.map(dataPlanEntity, DataPlanResponseDTO.class);
        dpRepository.delete(dataPlanEntity);
        return dataPlanResponseDTO;
    }
}
