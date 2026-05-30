package com.vcube.CRS.service;

import java.util.List;

import com.vcube.CRS.Exception.ResourceNotFoundException;
import com.vcube.CRS.model.Car;

public interface CarService {
	
	Car addCar(Car car);
	
	List<Car> getAllCars();
	
	Car getCarById(Long id) throws ResourceNotFoundException;
	 
	Car updateCar(Long id,Car car)  throws ResourceNotFoundException;
	
	void deleteCar(Long id) throws ResourceNotFoundException;
	
	

}
