
 class Apple extends food {

    private boolean deliciousFruit;

    // Constructor
    public Apple(int expiredDate, int manuDate, boolean deliciousFruit) {

        super(expiredDate, manuDate);

        this.deliciousFruit = deliciousFruit;
    }

    // Getter
    public boolean getDeliciousFruit() {
        return deliciousFruit;
    }

    // Setter
    public void setDeliciousFruit(boolean deliciousFruit) {
        this.deliciousFruit = deliciousFruit;
    }

    public void displayApple() {

        System.out.println("Expired Date: " + getExpiredDate());
        System.out.println("Manufacture Date: " + getManuDate());
        System.out.println("Delicious Fruit: " + deliciousFruit);
    }
}