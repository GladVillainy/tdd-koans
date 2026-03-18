import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Kata keta = new Kata();

        List<String> navneri = new ArrayList<>();

        String name1 = "METTE F";
        String name2 = "LARS R";
        String name3 = "Alex V";
        String name4 = "TROLS P";
        String name5 = "Lars B";

        navneri.add(name1);
        navneri.add(name2);
        navneri.add(name3);

        keta.greetsTest(navneri);
    }
}
