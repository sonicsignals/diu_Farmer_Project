package SmartCropCalendar;

import java.io.Serializable;

public class FarmerRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String farmerName;
    private String title;
    private String description;
    private String reply;
    private String status;

    // Constructor
    public FarmerRequest(String farmerName, String title, String description) {

        this.farmerName = farmerName;
        this.title = title;
        this.description = description;

        this.reply = "";
        this.status = "Pending";
    }

    // Getters
    public String getFarmerName() {
        return farmerName;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getReply() {
        return reply;
    }

    public String getStatus() {
        return status;
    }

    // Set Reply
    public void setReply(String reply) {

        if (reply == null || reply.trim().isEmpty()) {
            return;
        }

        this.reply = reply.trim();
        this.status = "Replied";
    }
}
