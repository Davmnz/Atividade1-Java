class RacerC implements Runnable {
    private final int id;
    public RacerC(int id) { this.id = id; }
    public void run() {
        while (true) {
            System.out.println("Racer " + id + " – imprimindo");
        }
    }
}

 class RaceC {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            new Thread(new RacerC(i)).start();
        }
    }
}
