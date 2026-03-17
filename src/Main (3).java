public class Main {
    public static void main(String[] args) {
        double total = 1000000;

        OrderCalculator calc = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm (10%): " + (long)calc.calculateFinalAmount(total));

        calc.setDiscountStrategy(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm (50k): " + (long)calc.calculateFinalAmount(total));

        calc.setDiscountStrategy(new NoDiscount());
        System.out.println("Số tiền sau giảm (No Discount): " + (long)calc.calculateFinalAmount(total));

        calc.setDiscountStrategy(new HolidayDiscount());
        System.out.println("Số tiền sau giảm (Holiday 15%): " + (long)calc.calculateFinalAmount(total));
    }

}

