package Server;

import javax.naming.Context;
import javax.naming.InitialContext;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import Service.BanqueImpl;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // a. Initialize the ORB
            ORB orb = ORB.init(args, null);

            // b. RootPOA + activate the POAManager
            POA rootPOA = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            // c. JNDI configuration (reads jndi.properties)
            Context ctx = new InitialContext();

            // d. Create the servant
            BanqueImpl servant = new BanqueImpl();

            // e. Register its reference in the naming service
            org.omg.CORBA.Object ref = rootPOA.servant_to_reference(servant);
            ctx.rebind("BK", ref);
            System.out.println("Serveur Banque prêt, objet enregistré sous le nom 'BK'...");

            // f. Wait for client requests
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
