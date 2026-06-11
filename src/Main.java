import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Button b = new Button(null, null, Main::test);

        MainFrame frame = new MainFrame("Cards!!");
    }

    public static void test() {
        System.out.println(1);
    }
}
