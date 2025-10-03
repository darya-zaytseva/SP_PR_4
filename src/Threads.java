import java.util.Random;
public class Threads extends Thread {
    private String name;
    private int priorityCounter;
    private boolean saidLastWord;
    private Random random;
    private static volatile boolean debateFinished;
    public Threads(String name) {
        super(name);
        this.name = name;
        this.priorityCounter = 100;
        this.random = new Random();
        this.saidLastWord = false;
    }
    @Override
    public void run() {
        System.out.println("Поток " + name + " начал работу. isAlive() = " + this.isAlive());
        while (priorityCounter > 0 && !debateFinished) {
            int decrease = random.nextInt(10) + 1;
            priorityCounter -= decrease;
            int newPriority = calculatePriority(priorityCounter);
            this.setPriority(newPriority);
            System.out.println(name + "! (приоритет: " + newPriority + ", счетчик: " + priorityCounter + ")");
            try {
                Thread.sleep(random.nextInt(300) + 200);
            } catch (InterruptedException e) {
                break;
            }
            if (priorityCounter <= 0 && !debateFinished) {
                debateFinished = true;
                saidLastWord = true;
                System.out.println(name + " сказало последнее слово! isAlive() скоро станет false");
            }
        }
        System.out.println("Поток " + name + " завершает работу. isAlive() = " + this.isAlive());
    }
    private int calculatePriority(int counter) {
        if (counter > 70) return Thread.MAX_PRIORITY;
        if (counter > 40) return Thread.NORM_PRIORITY;
        if (counter > 10) return Thread.MIN_PRIORITY;
        return 1;
    }
    public boolean getLastWord() {
        return saidLastWord;
    }
    public static void resetDebate() {
        debateFinished = false;
    }
}