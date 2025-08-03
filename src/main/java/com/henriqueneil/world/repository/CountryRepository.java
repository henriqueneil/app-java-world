package com.henriqueneil.world.repository;

import com.henriqueneil.world.entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<CountryEntity, String>, JpaSpecificationExecutor<CountryEntity> {
}
