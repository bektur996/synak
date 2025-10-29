class Ustroistvo {
    String marka;
    int moshnost;
    int tsena;

    Ustroistvo(String marka, int moshnost, int tsena) {
    this.marka = marka;
    this.moshnost = moshnost;
    this.tsena = tsena;
    }

    void pokazatInfo() {
    System.out.println(marka + " - " + moshnost + "W - $" + tsena);
    }
}

class Magazin {
    Ustroistvo[] ustroistva;
    int count = 0;

    Magazin(int size) {
    ustroistva = new Ustroistvo[size];
    }

    void dobavit(Ustroistvo u) {
        if (count < ustroistva.length) {
            ustroistva[count++] = u;
        } else {
        System.out.println(";жаны апаратка место жол!");
        }
    }

    int obshayaMoshnost() {
        int sum = 0;
        for (int i = 0; i < count; i++) sum += ustroistva[i].moshnost;
        return sum;
    }

    void filtrPoMoshnosti(int min, int max) {
        System.out.println("ваттын инфо(" + min + "-" + max + "W):");
        for (int i = 0; i < count; i++) {
        if (ustroistva[i].moshnost >= min && ustroistva[i].moshnost <= max)
         ustroistva[i].pokazatInfo();
        }
    }
}

public class Tehnoloji {
public static void main(String[] args) {
        Magazin magazin = new Magazin(5);

magazin.dobavit(new Ustroistvo("Asus Noutbuk", 65, 800));
magazin.dobavit(new Ustroistvo("Samsung Televizor", 120, 500));
magazin.dobavit(new Ustroistvo("LG Holodilnik", 200, 700));

        System.out.println("Баардык кубаттуулугу: " + magazin.obshayaMoshnost() + "W");
        magazin.filtrPoMoshnosti(50, 150);
    }
}
