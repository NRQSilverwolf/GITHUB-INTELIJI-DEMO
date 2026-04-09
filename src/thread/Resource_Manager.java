package thread;

public class Resource_Manager {

    private final Object gradeLock = new Object();
    private final Object reportLock = new Object();

    // BAD example (deadlock risk)
//    public void deadlockExample() {
//        Thread t1 = new Thread(() -> {
//            synchronized (gradeLock) {
//                System.out.println("Thread 1: locked gradeLock");
//
//                try { Thread.sleep(100); } catch (InterruptedException e) {}
//
//                synchronized (reportLock) {
//                    System.out.println("Thread 1: locked reportLock");
//                }
//            }
//        });
//
//        Thread t2 = new Thread(() -> {
//            synchronized (reportLock) {
//                System.out.println("Thread 2: locked reportLock");
//
//                try { Thread.sleep(100); } catch (InterruptedException e) {}
//
//                synchronized (gradeLock) {
//                    System.out.println("Thread 2: locked gradeLock");
//                }
//            }
//        });
//
//        t1.start();
//        t2.start();
//    }

    // GOOD example (deadlock prevention)
    public void safeExecution() {
        Thread t1 = new Thread(() -> {
            synchronized (gradeLock) {
                synchronized (reportLock) {
                    System.out.println("Thread 1 safely executed");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (gradeLock) {
                synchronized (reportLock) {
                    System.out.println("Thread 2 safely executed");
                }
            }
        });

        t1.start();
        t2.start();
    }
}