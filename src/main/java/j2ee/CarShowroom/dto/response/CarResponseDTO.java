package j2ee.CarShowroom.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarResponseDTO {
	
	private int id;
	
	private String brand;
	
	private String model;
	
	private double price;
	
	private String type;

}
