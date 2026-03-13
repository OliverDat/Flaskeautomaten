import java.util.Random;
public class Splitter implements Runnable  {

    private final Buffer indgang;
    private final Buffer oelBaand;
    private final Buffer vandBaand;
    private final int antalFlasker;
    private final Random random = new Random();

    public Splitter(Buffer indgang, Buffer oelBaand, Buffer vandBaand, int antalFlasker) {
        this.indgang = indgang;
        this.oelBaand = oelBaand;
        this.vandBaand = vandBaand;
        this.antalFlasker = antalFlasker;
    }

    @Override
    public void run() {
        System.out.println("[Splitter] Klar til at sortere flasker...");
        try {
            for (int i = 0; i < antalFlasker; i++) {
                Item flaske = indgang.consume();
                System.out.println("[Splitter] Sorterer: " + flaske);

                if (flaske.getType() == Item.Type.OEL) {
                    oelBaand.produce(flaske);
                } else {
                    vandBaand.produce(flaske);
                }

                Thread.sleep(50 + random.nextInt(200));
            }
            System.out.println("[Splitter] Færdig med sortering.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

