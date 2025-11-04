
import java.util.Random;
class Vault {
    private int password;
    private Random random;

    public Vault() {
        this.random = new Random();
        this.password = random.nextInt(10000);
        System.out.println("password created " + this.password);
    }


    public boolean guess(int guess) {
        try {
            Thread.sleep(5);
        } catch (InterruptedException e) {
            System.out.println("تمت مقاطعة عملية التخمين!");
            return false;
        }
        return guess == this.password;
    }

    public int getPassword() {
        return this.password;
    }
}