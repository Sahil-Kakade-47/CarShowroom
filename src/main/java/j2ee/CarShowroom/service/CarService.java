package j2ee.CarShowroom.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import j2ee.CarShowroom.dto.UpdateCarPriceDTO;
import j2ee.CarShowroom.dto.request.CarRequestDTO;
import j2ee.CarShowroom.dto.response.CarResponseDTO;

public interface CarService {
	
	public CarResponseDTO addCar(CarRequestDTO dto);
	
	public CarResponseDTO getCarById(int id);
	
	public List<CarResponseDTO> getAllCars();
	
	public CarResponseDTO getCarByBrandAndModel(String brand, String model);
	
	public List<CarResponseDTO> getCarsByPrice(double price);
	
	public Page<CarResponseDTO> getCars(Pageable p);
	
	public CarResponseDTO updateCar(int id, CarRequestDTO dto);
	
	public CarResponseDTO updateCarPrice(int id, UpdateCarPriceDTO dto);
	
	public void deleteCar(int id);
}
