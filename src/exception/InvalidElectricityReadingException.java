

package exception;
public class InvalidElectricityReadingException extends Exception {

    public InvalidElectricityReadingException(String message) {
        super(message);
    }

    public void logError() {
        System.out.println("Reading Error: " + getMessage());
    }
}
