package Service;


import java.util.HashMap;
import java.util.Map;
import Banque.Compte;
import Banque.IBanqueRemotePOA;

public class BanqueImpl extends IBanqueRemotePOA {

    private final Map<Integer, Compte> comptes = new HashMap<>();
    private static final double TAUX_EUR_DT = 3.4;

    @Override
    public synchronized void creerCompte(Compte cpte) {
        comptes.put(cpte.code, cpte);
    }

    @Override
    public synchronized void verser(float mt, int code) {
        trouver(code).solde += mt;
    }

    @Override
    public synchronized void retirer(float mt, int code) {
        Compte c = trouver(code);
        if (c.solde < mt)
            throw new org.omg.CORBA.BAD_PARAM("Solde insuffisant");
        c.solde -= mt;
    }

    @Override
    public synchronized Compte getCompte(int code) {
        return trouver(code);
    }

    @Override
    public synchronized Compte[] getComptes() {
        return comptes.values().toArray(new Compte[0]);
    }

    @Override
    public double conversion(float mt) {
        return mt * TAUX_EUR_DT;
    }

    private Compte trouver(int code) {
        Compte c = comptes.get(code);
        if (c == null)
            throw new org.omg.CORBA.BAD_PARAM("Compte introuvable : " + code);
        return c;
    }
}