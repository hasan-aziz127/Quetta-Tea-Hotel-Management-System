class Order {
    int orderId;
    String name;
    String phone;
    int cups;
    int totalBill;

    Order(int orderId, String name, String phone, int cups) {
        this.orderId = orderId;
        this.name = name;
        this.phone = phone;
        this.cups = cups;
        this.totalBill = cups * 80;
    }
}
