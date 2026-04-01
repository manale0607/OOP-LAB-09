package Lab09_Tasks;

interface OnlinePayment {
    void pay(double amount);
}

interface CashPayment {
    void pay(double amount);
}

class Order implements OnlinePayment, CashPayment {

    private String orderId;

    public Order(String orderId) {
        this.orderId = orderId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Online payment of Rs. " + amount + " for Order " + orderId);
    }

    public void payCash(double amount) {
        System.out.println("Cash payment of Rs. " + amount + " for Order " + orderId);
    }

    class Invoice {
        public void generateInvoice(double amount) {
            System.out.println("Invoice for Order " + orderId);
            System.out.println("Total Amount: Rs. " + amount);
        }
    }
}

class Main9 {
    public static void main(String[] args) {
        Order order = new Order("ORD101");
        order.pay(500);
        order.payCash(300);
        Order.Invoice invoice = order.new Invoice();
        invoice.generateInvoice(500);
    }
}