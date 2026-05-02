package j2ee.CarShowroom.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import j2ee.CarShowroom.dto.request.CarRequestDTO;
import j2ee.CarShowroom.dto.response.CarResponseDTO;
import j2ee.CarShowroom.entity.Car;

@Component
public class CarMapper {
	
	@Autowired
	private ModelMapper mapper;
	
	public CarResponseDTO toDTO(Car car) {
		
		return mapper.map(car, CarResponseDTO.class);
	}
	public Car toEntity(CarRequestDTO dto) {
		
		return mapper.map(dto, Car.class);
	}
}