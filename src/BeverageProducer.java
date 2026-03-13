import java.util.Random;

class BeverageProducer implements Runnable {

    private final Buffer buffer;
    private final int antalFlasker;
    private final Random random = new Random();

    public BeverageProducer(Buffer buffer, int antalFlasker) {
        this.buffer = buffer;
        this.antalFlasker = antalFlasker;
    }

    @Override
    public void run() {
        System.out.println("[Producent] Starter - producerer " +antalFlasker + " flasker...");

        try {
            for (int i = 1; i <= antalFlasker; i++) {
                // Skifter mellem øl og vand
                Item.Type type = (i % 2 == 0) ? Item.Type.OEL : Item.Type.VAND;
                Item flaske = new Item(i, type);

                buffer.produce(flaske);
                Thread.sleep(100 + random.nextInt(400)); // tilfældig forsinkelse
            }
            System.out.println("[Producent] Færdig.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}