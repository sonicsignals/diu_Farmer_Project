package SmartCropCalendar;

import java.util.List;

public class RequestManager {

    // Farmer Sends Request
    public static void sendRequest(
            String farmerName,
            String title,
            String description) {

        List<FarmerRequest> requests = DataStore.getRequests();

        FarmerRequest request = new FarmerRequest(
                farmerName,
                title,
                description
        );

        requests.add(request);

        DataStore.saveRequests(requests);
    }

    // Get All Farmer Requests
    public static List<FarmerRequest> getAllRequests() {

        return DataStore.getRequests();
    }

    // Researcher Replies to Request
    public static boolean replyToRequest(
            int index,
            String reply) {

        List<FarmerRequest> requests = DataStore.getRequests();

        if (index < 0 || index >= requests.size()) {
            return false;
        }

        if (reply == null || reply.trim().isEmpty()) {
            return false;
        }

        requests.get(index).setReply(reply.trim());

        DataStore.saveRequests(requests);

        return true;
    }
}
