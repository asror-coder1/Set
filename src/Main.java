import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Set<String> mevalar =  new HashSet<>();

        mevalar.add("OLma");
        mevalar.add("Shaftoli");
        mevalar.add("KIvi");
        mevalar.add("Gilos");
        mevalar.add("OLcha");

        for (String meva:mevalar){
            System.out.println(meva);
        }

        System.out.println("\n");

        System.out.println("Size :" + mevalar.size());
        mevalar.remove("OLma");

        for (String meva:mevalar){
            System.out.println(meva);
        }

        System.out.println("\n");


        mevalar.clear();
        System.out.println("Tozlandi : ");


        for (String meva:mevalar){
            System.out.println(meva);
        }

    }
}