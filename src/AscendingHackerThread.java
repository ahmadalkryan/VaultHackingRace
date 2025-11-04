class AscendingHackerThread extends HackerThread {
    public AscendingHackerThread(Vault vault) {
        super(vault, " Ascending Hacker");
    }

    @Override
    public void run() {
        for (int guess = 0; guess <= 9999; guess++) {
            attempts++;
            if (vault.guess(guess)) {
                System.out.println(this.getName() + " اخترق الخزنة! كلمة السر: " + guess);
                System.out.println("عدد المحاولات: " + attempts);
                System.exit(0); // إنهاء البرنامج عند النجاح
            }

            // فحص المقاطعة
            if (Thread.interrupted()) {
                System.out.println(this.getName() + " تمت مقاطعته!");
                return;
            }
        }
    }
}
