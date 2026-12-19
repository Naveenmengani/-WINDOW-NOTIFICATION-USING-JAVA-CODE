public class Checks {
    public static void main(String[] args) {
        assert Main.message(new String[0]).equals("Your study break is due.");
        assert Main.message(new String[]{"Read", "chapter", "2"}).equals("Read chapter 2");
        System.out.println("Reminder checks passed");
    }
}
