import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    ArrayList<String> nombres = new ArrayList<>();
    nombres.add("Juan");
    nombres.add("Pedro");
    nombres.add("Sofia la que pregunta");
    for(int i = 0; i < nombres.size(); i++){
        System.out.println(nombres.get(i));
    }
    System.out.println(nombres.contains("Pedro"));
    }
}