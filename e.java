class RacerE implements Runnable {
    private final int id;
    public RacerE(int id) { this.id = id; }

    public void run() {
        while (true) {
            System.out.println("Racer " + id);
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        }
    }
}

class RaceE {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            Thread t = new Thread(new RacerE(i));
            if (i <= 5) t.setPriority(Thread.MAX_PRIORITY); // 1..5 alta
            else        t.setPriority(Thread.MIN_PRIORITY); // 6..10 baixa
            t.start();
        }
    }
}
