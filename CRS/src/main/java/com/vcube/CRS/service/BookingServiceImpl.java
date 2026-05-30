package com.vcube.CRS.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vcube.CRS.Exception.BookingConflictException;
import com.vcube.CRS.Exception.CustomerNotFoundException;
import com.vcube.CRS.Exception.ResourceNotFoundException;
import com.vcube.CRS.model.Booking;
import com.vcube.CRS.model.BookingStatus;
import com.vcube.CRS.model.Car;
import com.vcube.CRS.model.Customer;
import com.vcube.CRS.model.DamageReport;
import com.vcube.CRS.repo.BookingRepository;
import com.vcube.CRS.repo.CarRepository;
import com.vcube.CRS.repo.CustomerRepository;
import com.vcube.CRS.repo.DamageReportRepository;


import java.time.LocalDate;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {
	
	private final BookingRepository bookingRepository;
	private final CarRepository carRepository;
	private final CustomerRepository customerRepository;
	private final DamageReportRepository damageRepository;
	public BookingServiceImpl(BookingRepository bookingRepository, CarRepository carRepository,
			CustomerRepository customerRepository, DamageReportRepository damageRepository) {
		super();
		this.bookingRepository = bookingRepository;
		this.carRepository = carRepository;
		this.customerRepository = customerRepository;
		this.damageRepository = damageRepository;
	}
	@Override
	public Booking createBooking(Long carId, Long customerId, LocalDate start, LocalDate end) throws Exception{
		
		Car car=carRepository.findById(carId)
				.orElseThrow(()->new ResourceNotFoundException("Car not found"));
		Customer customer=customerRepository.findById(customerId)
				.orElseThrow(()->new CustomerNotFoundException("Customer not found"));
				
		validateBookingConflict(car,start,end);		
				
		Booking booking=new Booking();
		booking.setCar(car);
		booking.setCustomer(customer);
		booking.setStartDate(start);
		booking.setEndDate(end);
		double totalPrice = calculatePrice(car, start, end);

		booking.setTotalPrice(totalPrice);
		booking.setTotalPrice(totalPrice);
		booking.setStatus(BookingStatus.BOOKED);
		
		return bookingRepository.save(booking);
		
	}
	
	private void validateBookingConflict(Car car,LocalDate start,LocalDate end) {
		List<Booking> bookings=bookingRepository.findByCarAndStatus(car,BookingStatus.BOOKED);
		for(Booking b:bookings) {
			if(!(end.isBefore(b.getStartDate()) || start.isAfter(b.getEndDate()))){
				throw new BookingConflictException("Car already booked for selected dates");
			}
		}
	}
	
	private double calculatePrice(Car car,LocalDate start,LocalDate end) {
		double total=0;
		for(LocalDate date =start;!date.isAfter(end);date=date.plusDays(1)) {
			if(date.getDayOfWeek()==DayOfWeek.SATURDAY || date.getDayOfWeek()==DayOfWeek.SUNDAY) {
	                 total+=car.getWeekEndPrice();
	                 
			}else {
				total+=car.getWeekDayPrice();
			}
	}
		return total;
	
	}
	
	
	
	@Override
	public String returnCar(Long bookingId, LocalDate actualReturnDate, String damageDescription, Double repairCost) {
		
		Booking booking=bookingRepository.findById(bookingId)
				.orElseThrow(()-> new ResourceNotFoundException("Booking not found"));
		
		double fine=calculateLateFine(booking,actualReturnDate);
		if(repairCost!=null && repairCost>0) {
			DamageReport report=new DamageReport();
			report.setBooking(booking);
			report.setDescription(damageDescription);
			report.setRepairCost(repairCost);
			damageRepository.save(report);
			fine+=repairCost;
		}
		booking.setStatus(BookingStatus.RETURNED);
		bookingRepository.save(booking);
		
		return "Car returned. Extra charges:$ "+fine;
		
	}
		private double calculateLateFine(Booking booking,LocalDate actualReturnDate) {
			if(actualReturnDate.isAfter(booking.getEndDate())) {
				long lateDays=ChronoUnit.DAYS.between(booking.getEndDate(), actualReturnDate);
				return lateDays * 1000;
			}
			return 0;
		
		
	}
	@Override
	public List<Booking> getAllBookings() {
		
		return bookingRepository.findAll();
	}
	
	
	
	

}
