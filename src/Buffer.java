import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class Buffer {

    private final Queue<Item> buffer = new LinkedList<>();
    private final int capacity;
    private final String navn;

    // Lås og betingelsesvariable til signal()/await()
    private final ReentrantLock lås = new ReentrantLock();
    private final Condition ikkeFuld = lås.newCondition(); // venter producenter
    private final Condition ikkeTom = lås.newCondition(); // venter forbrugere

    public Buffer(String navn, int capacity) {
        this.navn = navn;
        this.capacity = capacity;
    }

    // Producent lægger en flaske på båndet (tidligere: produce)
    public void produce(Item item) throws InterruptedException {
        lås.lock();
        try {
            while (buffer.size() == capacity) {
                System.out.println(" [" + navn + "] er Fuld - producent venter...");
                ikkeFuld.await();
            }

            buffer.add(item);
            System.out.println(" [" + navn + "] Producerende: " + item);

            ikkeTom.signal(); // signal() – vækker en ventende forbruger
        } finally {
            lås.unlock();
        }
    }

    // Forbruger henter en flaske fra båndet (tidligere: consume)
    public Item consume() throws InterruptedException {
        lås.lock();
        try {
            while (buffer.isEmpty()) {
                ikkeTom.await();
            }

            Item item = buffer.poll();
            ikkeTom.signal();
            return item;
        } finally {
            lås.unlock();
        }
    }

    public String getNavn() {
        return navn;
    }
}