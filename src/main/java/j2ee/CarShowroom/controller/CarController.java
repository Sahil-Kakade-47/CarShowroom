package j2ee.CarShowroom.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import j2ee.CarShowroom.service.CarService;
import j2ee.CarShowroom.dto.UpdateCarPriceDTO;
import j2ee.CarShowroom.dto.request.CarRequestDTO;
import j2ee.CarShowroom.dto.response.ApiResponseDTO;
import j2ee.CarShowroom.dto.response.CarResponseDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/car")
public class CarController {
	
	private CarService carService;
	
	public CarController(CarService carService) 
	{
		this.carService = carService;
	}
	
	@PostMapping
	public ResponseEntity<ApiResponseDTO<CarResponseDTO>> addCar(@Valid @RequestBody CarRequestDTO carDTO) {
		
		CarResponseDTO car = carService.addCar(carDTO);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponseDTO.created(car, "Car added successfully!"));
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<CarResponseDTO>> getCarById(@PathVariable int id) {
		
		CarResponseDTO car = carService.getCarById(id);
		
		return ResponseEntity.ok(ApiResponseDTO.success(car, "Car fetched successfully!"));
	}
	
	@GetMapping
	public ResponseEntity<ApiResponseDTO<List<CarResponseDTO>>> getAllCars(){
		
		List<CarResponseDTO> car = carService.getAllCars();
		
		return ResponseEntity.ok(ApiResponseDTO.success(car, "All cars fetched successfully!"));
	}
	
	@GetMapping("/search")
	public ResponseEntity<ApiResponseDTO<CarResponseDTO>> getCarByBrandAndModel(@RequestParam @NotBlank (message = "Brand is required") String brand, @RequestParam @NotBlank (message = "Model is required") String model){
		
		CarResponseDTO car = carService.getCarByBrandAndModel(brand, model);
		
		return ResponseEntity.ok(ApiResponseDTO.success(car, "Cars by Brand and Model fetched successfully!"));	
	}
	
	@GetMapping("/price")
	public ResponseEntity<ApiResponseDTO<List<CarResponseDTO>>> getBooksByPrice(@RequestParam @Positive(message = "price must be greater than 0") double price){
		
		List<CarResponseDTO> cars = carService.getCarsByPrice(price);
		
		return ResponseEntity.ok(ApiResponseDTO.success(cars, "Cars with given price fetched successfully!"));
	}
	
	@GetMapping("/filter")
	public ResponseEntity<ApiResponseDTO<List<CarResponseDTO>>> getBooks(@RequestParam(defaultValue = "0") int page, @RequestParam (defaultValue = "2") int size, @RequestParam (defaultValue = "brand") String sortBy, @RequestParam (defaultValue = "asc") String sortDirection){
		
		//Sorting
		
		Sort sort = (sortDirection.equalsIgnoreCase("desc")) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
		
		Pageable p = PageRequest.of(page, size, sort);
		
		Page<CarResponseDTO> books = carService.getCars(p);
		
		return ResponseEntity.ok(ApiResponseDTO.success(books.toList(), "Cars fetched successfully!"));
	}
	
	@PutMapping("/{id}")  
	public ResponseEntity<ApiResponseDTO<CarResponseDTO>> updateCar(@PathVariable int id, @Valid @RequestBody CarRequestDTO dto) {
		
		CarResponseDTO car = carService.updateCar(id, dto);
		
		return ResponseEntity.ok(ApiResponseDTO.success(car, "Car updated successfully!"));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<ApiResponseDTO<CarResponseDTO>>updateCarPrice(@PathVariable int id, @Valid @RequestBody UpdateCarPriceDTO dto, @RequestHeader(value ="Prefer", required = false) String prefer) {
		
		CarResponseDTO car = carService.updateCarPrice(id, dto);
		
		if("return = representation".equals(prefer)) {
			
			return ResponseEntity.ok(ApiResponseDTO.success(car, "Price updated successfully!"));
		}
		
		return ResponseEntity.noContent().build();
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCar(@PathVariable int id) {
		
		carService.deleteCar(id);
		
		return ResponseEntity.noContent().build();
	}
}