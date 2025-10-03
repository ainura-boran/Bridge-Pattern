package cakes;

import creams.Cream;

public class ChocolateCake extends Cake {
    public ChocolateCake (Cream cream) {
        super(cream);
    }

    @Override
    public void makeCake() {
        System.out.print("Chocolate Cake is making ");
        cream.applyCream();
    }
}
