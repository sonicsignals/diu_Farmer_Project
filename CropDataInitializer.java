package SmartCropCalendar;

import java.util.ArrayList;
import java.util.List;

public class CropDataInitializer {

    public static void initialize() {

        List<Crop> crops = DataStore.getCrops();

        if (!crops.isEmpty()) {
            System.out.println("Crop data already exists!");
            return;
        }

        List<Crop> defaultCrops = new ArrayList<>();

        defaultCrops.add(new Crop(
            "Rice", "Aman",
            "June - July",
            "20-25 days after planting",
            "As required",
            "October - December",
            "Main food crop of Bangladesh"
        ));

        defaultCrops.add(new Crop(
            "Rice", "Boro",
            "December - January",
            "20-25 days after planting",
            "Regular irrigation",
            "April - May",
            "Dry season rice"
        ));

        defaultCrops.add(new Crop(
            "Rice", "Aus",
            "March - April",
            "20-25 days after planting",
            "As required",
            "June - August",
            "Summer rice crop"
        ));

        defaultCrops.add(new Crop(
            "Wheat", "Rabi",
            "November - December",
            "25-30 days after planting",
            "2-3 times",
            "March - April",
            "Winter cereal crop"
        ));

        defaultCrops.add(new Crop(
            "Maize", "Rabi",
            "November - December",
            "20-25 days after planting",
            "Regular irrigation",
            "March - April",
            "Important cereal crop"
        ));

        defaultCrops.add(new Crop(
            "Potato", "Rabi",
            "October - November",
            "15-20 days after planting",
            "As required",
            "January - February",
            "Major vegetable crop"
        ));

        defaultCrops.add(new Crop(
            "Jute", "Kharif",
            "March - April",
            "20-25 days after planting",
            "Rainfall dependent",
            "July - August",
            "Important cash crop"
        ));

        defaultCrops.add(new Crop(
            "Mustard", "Rabi",
            "October - November",
            "20-25 days after planting",
            "Usually 1-2 times",
            "January - February",
            "Oilseed crop"
        ));

        defaultCrops.add(new Crop(
            "Onion", "Rabi",
            "October - November",
            "20-25 days after planting",
            "Regular irrigation",
            "February - March",
            "Important spice crop"
        ));

        defaultCrops.add(new Crop(
            "Garlic", "Rabi",
            "October - November",
            "20-25 days after planting",
            "As required",
            "February - March",
            "Important spice crop"
        ));

        defaultCrops.add(new Crop(
            "Tomato", "Rabi",
            "October - November",
            "15-20 days after transplanting",
            "Regular irrigation",
            "January - March",
            "Popular vegetable crop"
        ));

        defaultCrops.add(new Crop(
            "Eggplant", "Year-round",
            "Throughout the year",
            "20-25 days after transplanting",
            "As required",
            "70-90 days after planting",
            "Common vegetable crop"
        ));

        DataStore.saveCrops(defaultCrops);

        System.out.println("Default crop data added successfully!");
    }
}
