package construction.abstractFactory;

public abstract class ProduitC {
    public abstract void methodeC();
}

public class ProduitC1 extends ProduitC {
    public void methodeC() {
        System. out.println("ProduitC1.methodeC()");
    }
}

public class ProduitC2 extends ProduitC {
    public void methodeC() {
        System.out.println("ProduitC2.methodeC()");
    }
}