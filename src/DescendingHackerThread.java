public class DescendingHackerThread extends HackerThread {
    public DescendingHackerThread(Vault vault) {
        super(vault, " Descending Hacker");
    }

    @Override
    public void run() {
        for (int guess = 9999; guess >= 0; guess--) {
            attempts++;
            if (vault.guess(guess)) {
                System.out.println(this.getName() + " اخترق الخزنة! كلمة السر: " + guess);
                System.out.println("عدد المحاولات: " + attempts);
                System.exit(0);
            }

            if (Thread.interrupted()) {
                System.out.println(this.getName() + " تمت مقاطعته!");
                return;
            }
        }
    }
}