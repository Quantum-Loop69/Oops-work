public class Student {
    public int credits;

    public void addCredit(int c) {
        if (c > 0) {
            credits += c;
        }
    }

    public int getCredits() {
        return credits;
    }
}