package j2ee.CarShowroom.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import j2ee.CarShowroom.entity.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Integer>{
	
	public Car getCarByBrandAndModel(String brand, String model);
	
	@Query("Select c from Car c where c.price =:price")
	public List<Car> getCarsByPrice(double price);

}
