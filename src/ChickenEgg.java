public class ChickenEgg {
    public static void main(String[] args) {
        System.out.println("Спор: Что появилось первым?");
        Threads chicken = new Threads("Курица");
        Threads egg = new Threads("Яйцо");
        System.out.println("\n=== Запуск потоков ===");
        chicken.start();
        egg.start();
        System.out.println("Поток Курицы активен: " + chicken.isAlive());
        System.out.println("Поток Яйца активен: " + egg.isAlive());
        startThreadMonitor(chicken, egg);
        System.out.println("\n=== Ожидание завершения потоков (join()) ===");
        try {
            System.out.println("Главный поток вызывает chicken.join()...");
            chicken.join();
            System.out.println("Поток Курицы завершен. Активен: " + chicken.isAlive());
            System.out.println("Главный поток вызывает egg.join()...");
            egg.join();
            System.out.println("Поток Яйца завершен. Активен: " + egg.isAlive());
        } catch (InterruptedException e) {
            System.out.println("Спор прерван!");
        }
        determineWinner(chicken, egg);
    }
    private static void startThreadMonitor(Threads chicken, Threads egg) {
        Thread monitor = new Thread(() -> {
            try {
                int checkCount = 0;
                while (chicken.isAlive() || egg.isAlive()) {
                    Thread.sleep(500);
                    System.out.printf("Курица: %s, Яйцо: %s%n",
                            chicken.isAlive() ? "Активен" : "Завершён",
                            egg.isAlive() ? "Активен" : "Завершён");
                    checkCount++;
                    if (checkCount > 20) break;
                }
            } catch (InterruptedException e) {
                System.out.println("Мониторинг прерван");
            }
        });
        monitor.setDaemon(true);
        monitor.start();
    }
    private static void determineWinner(Threads chicken, Threads egg) {
        System.out.println("\n=== Результаты спора ===");
        System.out.println("Финальный статус потоков:");
        System.out.println("Поток Курицы активен: " + chicken.isAlive());
        System.out.println("Поток Яйца активен: " + egg.isAlive());
        if (!chicken.isAlive() && !egg.isAlive()) {
            if (chicken.getLastWord()) {
                System.out.println("Победила курица! Курица сказала последнее слово!");
            } else {
                System.out.println("Победило яйцо! Яйцо сказало последнее слово!");
            }
        }
        System.out.println("\n=== Анализ работы методов ===");
        System.out.println("isAlive() - проверяет, выполняется ли поток в данный момент");
        System.out.println("join() - блокирует текущий поток до завершения целевого потока");
    }
}