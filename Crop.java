package SmartCropCalendar;


import java.io.Serializable;

public class Crop implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name, season, planting, fertilizer, irrigation, harvest, notes;

    public Crop(String name, String season, String planting, String fertilizer,
                String irrigation, String harvest, String notes) {
        this.name = name;
        this.season = season;
        this.planting = planting;
        this.fertilizer = fertilizer;
        this.irrigation = irrigation;
        this.harvest = harvest;
        this.notes = notes;
    }
    public String getName() { return name; }
    public String getSeason() { return season; }
    public String getPlanting() { return planting; }
    public String getFertilizer() { return fertilizer; }
    public String getIrrigation() { return irrigation; }
    public String getHarvest() { return harvest; }
    public String getNotes() { return notes; }

    public void updateFrom(Crop c) {
        name=c.name; season=c.season; planting=c.planting; fertilizer=c.fertilizer;
        irrigation=c.irrigation; harvest=c.harvest; notes=c.notes;
        
        
        
    }
    
}




