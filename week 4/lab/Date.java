class Date {
    private int day;
    private int month;
    private int year;

    Date() {
        this(1, 10, 2026);
    }

    Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    Date(int month, int year) {
        this(1, month, year);
    }

    Date(int year) {
        this(1, 1, year);
    }

    public void setDay(int day) {
        if (day >= 1 && day <= 30) {
            this.day = day;
        }
    }

    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        }
    }

    public void setYear(int year) {
        if (year > 1) {
            this.year = year;
        }
    }

    public void displayDate() {
        System.out.printf("%02d-%02d-%04d%n", day, month, year);
    }
}