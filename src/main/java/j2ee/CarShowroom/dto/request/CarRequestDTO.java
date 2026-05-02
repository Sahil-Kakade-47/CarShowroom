package j2ee.CarShowroom.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CarRequestDTO {
	
	@NotBlank(message = "Title cannot be blank")
	private String brand;
	
	@NotBlank(message = "model cannot be blank")
	private String model;
	
	@Min(value = 1, message = "Price must be greated than 0")
	private Double price;
	
	private String type;


}
