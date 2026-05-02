package j2ee.CarShowroom.service.implementation;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import j2ee.CarShowroom.dto.UpdateCarPriceDTO;
import j2ee.CarShowroom.dto.request.CarRequestDTO;
import j2ee.CarShowroom.dto.response.CarResponseDTO;
import j2ee.CarShowroom.entity.Car;
import j2ee.CarShowroom.exception.ResourceNotFoundExceptionHandler;
import j2ee.CarShowroom.mapper.CarMapper;
import j2ee.CarShowroom.repository.CarRepository;
import j2ee.CarShowroom.service.CarService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService{
	
	private final CarRepository carRepository;
	
	private final CarMapper mapper;
	
	@Override
	public CarResponseDTO addCar(CarRequestDTO dto) {
		
		Car car = mapper.toEntity(dto);
		Car newCar = carRepository.save(car);
		return mapper.toDTO(newCar);
	}
	
	@Override
	public CarResponseDTO getCarById(int id) {
		
		Car car = carRepository.findById(id).orElseThrow(()->
		new ResourceNotFoundExceptionHandler("Car not found with Id: "+ id));
		return mapper.toDTO(car);
	}
	
	@Override
	public List<CarResponseDTO> getAllCars() {
		
		List<Car> cars = carRepository.findAll();
		return cars.stream().map(mapper::toDTO).toList();
	}
	
	@Override
	public CarResponseDTO getCarByBrandAndModel(String brand, String model) {
		
		Car car = carRepository.getCarByBrandAndModel(brand, model);
		return mapper.toDTO(car);
	}

	@Override
	public List<CarResponseDTO> getCarsByPrice(double price) {
		
		List<Car> cars = carRepository.getCarsByPrice(price);
		return cars.stream().map(mapper::toDTO).toList();
	}
	
	@Override
	public Page<CarResponseDTO> getCars(Pageable p) {
		
		Page<Car> cars = carRepository.findAll(p);
		return cars.map(mapper::toDTO);
	}
	
	@Override
	public CarResponseDTO updateCar(int id, CarRequestDTO dto) {
		
		Car car = carRepository.findById(id).orElseThrow();
	
		car.setBrand(dto.getBrand());
		car.setModel(dto.getModel());
		car.setPrice(dto.getPrice());
		car.setType(dto.getType());
		
		Car updated = carRepository.save(car);
		mapper.toDTO(updated);
		
		return mapper.toDTO(car);	
	}

	@Override
	public CarResponseDTO updateCarPrice(int id, UpdateCarPriceDTO dto) {
		Car car = carRepository.findById(id).orElseThrow();
		
		car.setPrice(dto.getPrice());

		Car c = carRepository.save(car);
		
		return mapper.toDTO(c);
	}

	@Override
	public void deleteCar(int id) {
		// bookRepository.deleteById(id);
		
		//OR
		
		Car car = carRepository.findById(id).orElseThrow();
		
		carRepository.delete(car);
	}
}