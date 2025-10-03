package cakes;

import creams.Cream;

public class HoneyCake extends Cake {
    public HoneyCake(Cream cream) {
        super(cream);
    }
    @Override
    public void makeCake() {
        System.out.print("Honey Cake is making ");
        cream.applyCream();
    }
}
