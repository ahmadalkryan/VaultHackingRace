
class PoliceThread extends Thread {
    public PoliceThread() {
        super("Police");
        this.setPriority(Thread.MIN_PRIORITY);
    }

    @Override
    public void run() {
        for (int i = 10; i > 0; i--) {
            try {
                Thread.sleep(1000);
                System.out.println("الوقت المتبقي: " + i + " ثواني");
            } catch (InterruptedException e) {
                System.out.println("تمت مقاطعة الشرطة!");
                return;
            }
        }

        System.out.println("انتهى الوقت! الشرطة وصلت - Game over for you hackers");
        System.exit(0);
    }
}
