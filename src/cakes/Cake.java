package cakes;

import creams.Cream;

public abstract class Cake {
    protected Cream cream;

    public Cake(Cream cream) {
        this.cream = cream;
    }

    public abstract void makeCake();
}
