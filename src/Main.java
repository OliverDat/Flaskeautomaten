public class Main {
    public static void main(String[] args) throws InterruptedException {
        final int ANTAL_FLASKER = 12;
        final int BUFFER_KAPACITET = 4;

        System.out.println("=== Flaskeautomat starter ===\\n");

        // De tre buffere (ressource-monitorer)
        Buffer hovedBaand = new Buffer("HovedBånd", BUFFER_KAPACITET);
        Buffer oelBaand = new Buffer("ØlBånd", BUFFER_KAPACITET);
        Buffer vandBaand = new Buffer("VandBånd", BUFFER_KAPACITET);

        // Tråde – bygger videre på din originale BeverageProducer/BeverageConsumer
        Thread poducent = new Thread(new BeverageProducer(hovedBaand, ANTAL_FLASKER), "Producent");
        Thread splitter = new Thread(new Splitter(hovedBaand, oelBaand, vandBaand, ANTAL_FLASKER), "Splitter");
        Thread oelConsumer = new Thread(new BeverageConsumer("ØlForbruger", oelBaand, ANTAL_FLASKER / 2), "ØlForbruger");
        Thread vandConsumer = new Thread(new BeverageConsumer("VandForbruger", vandBaand, ANTAL_FLASKER / 2), "VandForbruger");

        // Start alle tråde parallelt
        poducent.start();
        splitter.start();
        oelConsumer.start();
        vandConsumer.start();

        // Vent på alle er færdige
        poducent.join();
        splitter.join();
        oelConsumer.join();
        vandConsumer.join();

        System.out.println("\n=== Alle flasker behandlet. Slutter. ===");
    }
}