package GIOI.BAI1;

public class CreditCardPayment implements CardPayable {
    @Override
    public void paymentProcess(int amount) {
        System.out.println("Xử lý thanh toán payment: "+amount+" - Thành công");
    }
}
