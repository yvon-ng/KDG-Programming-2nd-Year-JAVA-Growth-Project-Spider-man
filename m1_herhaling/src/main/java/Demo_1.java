import be.kdg.data.Data;
import be.kdg.model.Spiderman;
import be.kdg.model.Spidermen;

public class Demo_1 {
    public static void main(String[] args) {
        Spidermen spidermen = new Spidermen();

        spidermen.add(Data.getData().get(0));
        spidermen.add(Data.getData().get(1));

        for (Spiderman s: spidermen.getSpidermen()) {
            System.out.println(s);
        }
        System.out.println(spidermen.getSize());
    }
}
