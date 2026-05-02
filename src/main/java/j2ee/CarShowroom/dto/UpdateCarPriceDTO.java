package j2ee.CarShowroom.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCarPriceDTO {
	
	@Min(value = 1, message = "Price must be greater than 0")
	private Double price;

}
