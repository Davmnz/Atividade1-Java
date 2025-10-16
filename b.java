class RacerRunnable implements Runnable {
    private final int id;
    public RacerRunnable(int id) { this.id = id; }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + id + " – imprimindo (Runnable)");
        }
    }
}

class RacerThread extends Thread {
    private final int id;
    public RacerThread(int id) { this.id = id; }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + id + " – imprimindo (Thread)");
        }
    }
}
 class TesteB {
    public static void main(String[] args) {
        new Thread(new RacerRunnable(1)).start();
        new RacerThread(2).start();
    }
}
