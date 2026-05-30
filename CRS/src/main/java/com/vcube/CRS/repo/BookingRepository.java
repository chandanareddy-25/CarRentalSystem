package com.vcube.CRS.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.CRS.model.Booking;
import com.vcube.CRS.model.BookingStatus;
import com.vcube.CRS.model.Car;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	
 List<Booking>	findByCarAndStatus(Car car,BookingStatus status);

}
