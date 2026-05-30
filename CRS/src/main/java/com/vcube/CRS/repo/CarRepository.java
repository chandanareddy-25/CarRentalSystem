package com.vcube.CRS.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.CRS.model.Car;

@Repository
public interface CarRepository extends JpaRepository<Car,Long> {

}
