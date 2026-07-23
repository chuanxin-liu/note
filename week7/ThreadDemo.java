import java.text.SimpleDateFormat;
import java.util.Date;

public class ThreadDemo {

    public static void main(String[] args) {
        // ---------- 传统写法 ----------

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                System.out.println(Thread.currentThread().getName()
                        + " | " + sdf.format(new Date()));
            }
        }, "Worker-A");

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                System.out.println(Thread.currentThread().getName()
                        + " | " + sdf.format(new Date()));
            }
        }, "Worker-B");

        Thread t3 = new Thread(new Runnable() {
            @Override
            public void run() {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                System.out.println(Thread.currentThread().getName()
                        + " | " + sdf.format(new Date()));
            }
        }, "Worker-C");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("===== All threads finished =====");

        // ---------- Lambda 改写（同一 main 中演示） ----------

        System.out.println("\n--- Lambda version ---");

        Thread l1 = new Thread(() -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            System.out.println(Thread.currentThread().getName()
                    + " | " + sdf.format(new Date()));
        }, "Lambda-A");

        Thread l2 = new Thread(() -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            System.out.println(Thread.currentThread().getName()
                    + " | " + sdf.format(new Date()));
        }, "Lambda-B");

        Thread l3 = new Thread(() -> {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            System.out.println(Thread.currentThread().getName()
                    + " | " + sdf.format(new Date()));
        }, "Lambda-C");

        l1.start();
        l2.start();
        l3.start();

        try {
            l1.join();
            l2.join();
            l3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("===== All lambda threads finished =====");
    }
}
