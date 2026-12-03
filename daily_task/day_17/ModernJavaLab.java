
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Scanner;

// 1. Sealed interface
sealed interface Shape permits Circle, Rectangle, Triangle {
}

// 2. Records with compact constructors and validation
record Circle(double radius) implements Shape {

    Circle {
        if (radius <= 0) {
            throw new IllegalArgumentException(
                "Radius must be greater than zero"
            );
        }
    }
}

record Rectangle(double length, double width) implements Shape {

    Rectangle {
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException(
                "Length and width must be greater than zero"
            );
        }
    }
}

record Triangle(double base, double height) implements Shape {

    Triangle {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                "Base and height must be greater than zero"
            );
        }
    }
}

// 3. Sealed interface for invoice status
sealed interface InvoiceStatus
        permits Paid, Pending, Overdue {
}

record Paid() implements InvoiceStatus {
}

record Pending() implements InvoiceStatus {
}

record Overdue() implements InvoiceStatus {
}

public class ModernJavaLab {

    // 4. Pattern matching switch expression
    static double calculateArea(Shape shape) {

        return switch (shape) {

            case Circle c ->
                Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                r.length() * r.width();

            case Triangle t ->
                0.5 * t.base() * t.height();
        };
    }

    // 5. Switch expression with sealed status types
    static String getInvoiceStatus(InvoiceStatus status) {

        return switch (status) {

            case Paid p -> "Payment completed";

            case Pending p -> "Payment is pending";

            case Overdue o -> "Payment is overdue";
        };
    }

    public static void main(String[] args) {

        // 6. Local variable type inference (var)
        var circle = new Circle(5);
        var rectangle = new Rectangle(10, 5);
        var triangle = new Triangle(8, 6);

        System.out.println("===== SHAPE AREA LAB =====");

        System.out.println(
            "Circle Area: " + calculateArea(circle)
        );

        System.out.println(
            "Rectangle Area: " + calculateArea(rectangle)
        );

        System.out.println(
            "Triangle Area: " + calculateArea(triangle)
        );

        // 7. Invoice email using text block
        String customerName = "Baavana";
        double amount = 2500.00;
        int invoiceNumber = 1001;

        String invoiceEmail = """
                Hello %s,

                Your invoice #%d has been generated.

                Total Amount: Rs. %.2f

                Thank you for your purchase!

                Regards,
                HCL Billing Team
                """.formatted(customerName, invoiceNumber, amount);

        System.out.println("\n===== INVOICE EMAIL =====");
        System.out.println(invoiceEmail);

        // 8. Invoice status
        InvoiceStatus status = new Pending();

        System.out.println("===== INVOICE STATUS =====");
        System.out.println(getInvoiceStatus(status));

        // 9. Immutable collections
        System.out.println("\n===== IMMUTABLE COLLECTIONS =====");

        List<String> supportedShapes =
            List.of("Circle", "Rectangle", "Triangle");

        Set<String> paymentModes =
            Set.of("UPI", "Card", "Cash");

        Map<Integer, String> invoiceTypes = Map.of(
            101, "Regular",
            102, "Premium",
            103, "Corporate"
        );

        System.out.println("Supported Shapes: " + supportedShapes);
        System.out.println("Payment Modes: " + paymentModes);
        System.out.println("Invoice Types: " + invoiceTypes);

        try {
            supportedShapes.add("Square");
        } catch (UnsupportedOperationException e) {
            System.out.println(
                "Cannot modify immutable list: " + e
            );
        }

        // 10. Modern String methods and input cleaning
        System.out.println("\n===== STRING METHODS =====");

        String rawName = "   Baavana   ";

        System.out.println(
            "Is blank: " + rawName.isBlank()
        );

        String cleanName = rawName.strip();

        System.out.println(
            "Cleaned Name: " + cleanName
        );

        System.out.println(
            "Repeated Text: " + "Java ".repeat(3)
        );

        String notification = """
                Welcome to HCL
                Your invoice is ready
                Payment is pending
                """;

        System.out.println("Notification Lines:");

        notification.lines().forEach(System.out::println);

        // 11. Pattern matching with instanceof
        Object value = "Modern Java";

        if (value instanceof String text) {
            System.out.println(
                "\nPattern Matching: " + text.toUpperCase()
            );
        }

        // 12. User input validation using Scanner
        System.out.println("\n===== USER INPUT VALIDATION =====");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String input = scanner.nextLine();

        if (input.isBlank()) {
            System.out.println("Customer name cannot be empty!");
        } else {
            System.out.println(
                "Welcome, " + input.strip()
            );
        }

        scanner.close();

    }
}
