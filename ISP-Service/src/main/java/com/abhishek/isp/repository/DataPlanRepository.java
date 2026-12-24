package com.abhishek.isp.repository;

import com.abhishek.isp.entity.DataPlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataPlanRepository extends JpaRepository<DataPlanEntity, Long>
{
}
