package Client;

import Banque.Compte;
import javax.naming.Context;
import javax.naming.InitialContext;

import Banque.IBanqueRemote;
import Banque.IBanqueRemoteHelper;
public class BanqueClient {
        public static void main(String[] args) {
            try {
                // a. JNDI properties (read from jndi.properties)
                Context ctx = new InitialContext();

                // b. Get the remote object reference
                org.omg.CORBA.Object ref = (org.omg.CORBA.Object) ctx.lookup("BK");

                // c. Narrow to get the Stub
                IBanqueRemote stub = IBanqueRemoteHelper.narrow(ref);

                // d. Test every method
                stub.creerCompte(new Compte(1, 1000f));
                stub.creerCompte(new Compte(2, 500f));
                System.out.println("Comptes créés.");

                stub.verser(300f, 1);
                System.out.println("Après versement : solde compte 1 = " + stub.getCompte(1).solde);

                stub.retirer(200f, 1);
                System.out.println("Après retrait   : solde compte 1 = " + stub.getCompte(1).solde);

                Compte c = stub.getCompte(2);
                System.out.println("Compte 2 -> code=" + c.code + ", solde=" + c.solde);

                System.out.println("Liste de tous les comptes :");
                for (Compte cpt : stub.getComptes())
                    System.out.println("  code=" + cpt.code + " solde=" + cpt.solde);

                System.out.println("100 EUR = " + stub.conversion(100f) + " DT");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

}
