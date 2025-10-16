class RacerF implements Runnable {
    private final int id;
    public RacerF(int id) { this.id = id; }

    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            System.out.println("Racer " + id + " -> " + i);
            // (opcional para visualização) try { Thread.sleep(1); } catch (InterruptedException ignored) {}
        }
    }
}

class RaceF {
    public static void main(String[] args) {
        Thread[] impares = new Thread[5];
        Thread[] pares   = new Thread[5];

        // cria e inicia ímpares (1,3,5,7,9)
        int k = 0;
        for (int id = 1; id <= 9; id += 2) {
            impares[k] = new Thread(new RacerF(id));
            impares[k].start();
            k++;
        }

        // espera TODOS os ímpares terminarem
        for (Thread t : impares) {
            try { t.join(); } catch (InterruptedException ignored) {}
        }

        // cria e inicia pares (2,4,6,8,10)
        k = 0;
        for (int id = 2; id <= 10; id += 2) {
            pares[k] = new Thread(new RacerF(id));
            pares[k].start();
            k++;
        }

        // espera TODOS os pares terminarem
        for (Thread t : pares) {
            try { t.join(); } catch (InterruptedException ignored) {}
        }

        System.out.println("Corrida finalizada (ímpares concluíram antes dos pares).");
    }
}
