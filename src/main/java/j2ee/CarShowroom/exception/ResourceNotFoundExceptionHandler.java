package j2ee.CarShowroom.exception;

public class ResourceNotFoundExceptionHandler extends RuntimeException{
	
	/**
	 * To avoid warning
	 */
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundExceptionHandler(String message) {
	
		super(message);
	}
}
