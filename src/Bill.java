public interface Bill {
    final static int TAX = 6; //Interface

//    float calculatePayment(int quantity, float price){
//        return quantity * price;
//    }

    abstract String checkStatus(boolean status);
}