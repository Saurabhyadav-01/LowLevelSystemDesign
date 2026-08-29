/* Practice note: RemoteProxy.java ko LLD practice ke time likha hai.
 * Pehle simple flow samjha, phir classes ko responsibilities ke hisaab se split kiya.
 * Hinglish comments jaan-bujhkar rakhe hain taaki revision ke time flow yaad rahe.
 */

interface IDataService {
    String fetchData();
}

class RealDataService implements IDataService {
    public RealDataService() {
        // Imagine this connects to a remote server or loads heavy resources.
        System.out.println("[RealDataService] Initialized (simulating remote setup)");
    }

    @Override
    public String fetchData() {
        return "[RealDataService] Data from server";
    }
}

// Remote proxy
class DataServiceProxy implements IDataService {
    private RealDataService realService;

    public DataServiceProxy() {
        realService = new RealDataService();
    }

    @Override
    public String fetchData() {
        System.out.println("[DataServiceProxy] Connecting to remote service...");
        return realService.fetchData();
    }
}

public class RemoteProxy {
    public static void main(String[] args) {
        IDataService dataService = new DataServiceProxy();
        dataService.fetchData();
    }
}


// TODO (practice): edge cases aur better exception handling ko next revision me add karna hai.
// Abhi focus pattern ka basic flow samajhne aur run karne par hai.
