import java.time.LocalDateTime;

public class Transaction {
    public static String log(String message) { // since it is static we don't need object to use this method
        return LocalDateTime.now() + " : " + message;
    }
}
