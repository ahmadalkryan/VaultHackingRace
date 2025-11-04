import java.util.Random;

abstract class HackerThread extends Thread {
    protected Vault vault;
    protected int attempts;

    public HackerThread(Vault vault, String name) {
        super(name);
        this.vault = vault;
        this.attempts = 0;
        this.setPriority(Thread.MAX_PRIORITY);
    }

    @Override
    public void start() {
        System.out.println(this.getName() + " بدأ العمل...");
        super.start();
    }
}


