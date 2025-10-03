package app;

import cakes.Cake;
import cakes.ChocolateCake;
import cakes.HoneyCake;
import creams.ChocolateCream;
import creams.CreamCheese;
import creams.VanillaCream;

public class Main {
    public static void main(String[] args) {
        Cake cake1 = new HoneyCake(new VanillaCream());
        Cake cake2 = new ChocolateCake(new ChocolateCream());
        Cake cake3 = new HoneyCake(new CreamCheese());

        cake1.makeCake();
        cake2.makeCake();
        cake3.makeCake();
    }
}