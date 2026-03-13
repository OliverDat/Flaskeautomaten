import java.util.Random;

public class BeverageConsumer implements Runnable {
    private final Buffer buffer;
    private final String navn;
    private final int antalFlasker;
    private final Random random = new Random();

    public BeverageConsumer(String navn, Buffer buffer, int antalFlasker) {
        this.navn = navn;
        this.buffer = buffer;
        this.antalFlasker = antalFlasker;
    }

    @Override
    public void run() {
        System.out.println("[" + navn + "] Klar til at hente fra '" + buffer.getNavn() + "'...");
        try {
            for (int i = 0; i < antalFlasker; i++){
                Item flaske = buffer.consume();
                System.out.println("[" + navn + "] ✓ Modtog: " + flaske);

                Thread.sleep(200 + random.nextInt(500));
            }
            System.out.println("[" + navn + "] Færdig.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
