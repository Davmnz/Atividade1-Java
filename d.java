class RacerD implements Runnable {
    private final int id;
    public RacerD(int id) { this.id = id; }

    @Override
    public void run() {
        while (true) {
            System.out.println("Racer " + id + " – imprimindo");
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }
    }
}

class RaceD {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            new Thread(new RacerD(i)).start();
        }
    }
}
