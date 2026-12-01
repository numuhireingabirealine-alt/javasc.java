public class food {

    private int expiredDate;
    private int manuDate;

    // Constructor
    public food(int expiredDate, int manuDate) {
        this.expiredDate = expiredDate;
        this.manuDate = manuDate;
    }

    // Getter
    public int getExpiredDate() {
        return expiredDate;
    }

    // Setter
    public void setExpiredDate(int expiredDate) {
        this.expiredDate = expiredDate;
    }

    // Getter
    public int getManuDate() {
        return manuDate;
    }

    // Setter
    public void setManuDate(int manuDate) {
        this.manuDate = manuDate;
    }

    public void eatFood() {
        System.out.println("Eating food");
    }
}
