import java.util.ArrayList;
import java.util.List;

public class Kata {


    public String greet(String name) {
        if (name == null) {return "Hello, my friend";} else if (name.equals(name.toUpperCase())) {
            return "HELLO " + name + "!";
        }

        return "Hello, " + name;
    }

    public String greet(List<String> names) {
        List<String> namesNotInFullUppercase = new ArrayList<>();
        List<String> namesInFullUppercase = new ArrayList<>();

        for (String name : names) {
            if (name.equals(name.toUpperCase())) {
                namesInFullUppercase.add(name);
            } else {
                namesNotInFullUppercase.add(name);
            }
        }

        String greeting = "";

        if(!namesNotInFullUppercase.isEmpty()) {
            greeting += "Hello, ";

            for (int i = 0; i < namesNotInFullUppercase.size(); i++) {
                greeting += namesNotInFullUppercase.get(i);
                if (i != namesNotInFullUppercase.size() - 1 && i != namesNotInFullUppercase.size() - 2) {
                    greeting += ", ";
                }
                if (i == namesNotInFullUppercase.size() - 2) {
                    greeting += " and ";
                }
                if(i == namesNotInFullUppercase.size() - 1 && namesInFullUppercase.isEmpty()) {
                    greeting += ".";
                }
            }
        }

        if(!namesInFullUppercase.isEmpty()) {
            if(namesNotInFullUppercase.isEmpty()) {
                greeting += "HELLO ";
            } else {
                greeting += ". AND HELLO ";
            }

            for (int i = 0; i < namesInFullUppercase.size(); i++) {
                greeting += namesInFullUppercase.get(i);
                if (i != namesInFullUppercase.size() - 1 && i != namesInFullUppercase.size() - 2) {
                    greeting += ", ";
                }
                if (i == namesInFullUppercase.size() - 2) {
                    greeting += " AND ";
                }
                if(i == namesInFullUppercase.size() - 1) {
                    greeting += "!";
                }
            }
        }
        return greeting;
    }

/*
    public void greetsTest(List<String> names) {
    List<String> namesUppercase = names.stream()
            .filter(name -> name.equals(name.toUpperCase()))
            .toList();
        System.out.println(namesUppercase);
    }

 */
}
