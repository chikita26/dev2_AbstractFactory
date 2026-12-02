package construction.abstractFactory;

public abstract class ProduitB {
    public abstract void methodeB();
}

public class ProduitB1 extends ProduitB {
    public void methodeB() {
        System. out.println("ProduitB1.methodeB()");
    }
}

public class ProduitB2 extends ProduitB {
    public void methodeB() {
        System.out.println("ProduitB2.methodeB()");
    }
}