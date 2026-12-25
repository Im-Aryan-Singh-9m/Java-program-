public class MessMate {
    String studentName;
    int totalMeals;
    int pricePerMeal;

    MessMate(String studentName, int totalMeals, int pricePerMeal) {
        this.studentName = studentName;
        this.totalMeals = totalMeals;
        this.pricePerMeal = pricePerMeal;
    }

    int calculateBill() {
        return totalMeals * pricePerMeal;
    }

    void showBill() {
        System.out.println("Student: " + studentName);
        System.out.println("Total Meals: " + totalMeals);
        System.out.println("Monthly Bill: Rs. " + calculateBill());
    }

    public static void main(String[] args) {
        MessMate s1 = new MessMate("Aryan Singh", 60, 50);
        s1.showBill();
    }
}
