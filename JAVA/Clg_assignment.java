class Clg_assignment extends Thread {
    public void run() {
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        Clg_assignment thread = new Clg_assignment();
        thread.start();
    }
}