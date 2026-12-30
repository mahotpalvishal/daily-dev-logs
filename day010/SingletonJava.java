class Logger{
    private Logger(){
        System.out.println("Logger Initialized!!");
    }
    
    private static class LoggerHolder{
        private static final Logger instance = new Logger();
    }
    
    public static Logger getInstance() {
        return LoggerHolder.instance;
    }
    
    public void log(String msg){
        System.out.println("[LOG] " + msg);
    }
}

class UserService {
    public void createUser() {
        Logger.getInstance().log("User created");
    }
}

class PaymentService {
    public void processPayment() {
        Logger.getInstance().log("Payment processed");
    }
}

class OrderService {
    public void placeOrder() {
        Logger.getInstance().log("Order placed");
    }
}

public class Main {
    public static void main(String[] args) {

        UserService user = new UserService();
        PaymentService payment = new PaymentService();
        OrderService order = new OrderService();

        user.createUser();
        payment.processPayment();
        order.placeOrder();

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.println(
            "Same instance: " + (logger1 == logger2)
        );
    }
}
