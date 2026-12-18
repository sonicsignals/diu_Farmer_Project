package SmartCropCalendar;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {

    private static final String DATA_DIR = "data";

    private static final String USERS_FILE =
            DATA_DIR + File.separator + "users.dat";

    private static final String CROPS_FILE =
            DATA_DIR + File.separator + "crops.dat";

    private static final String REQUESTS_FILE =
            DATA_DIR + File.separator + "requests.dat";

    static {
        new File(DATA_DIR).mkdirs();
    }

    @SuppressWarnings("unchecked")
    private static <T> List<T> readList(String path) {

        File file = new File(path);

        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(file))) {

            return (List<T>) in.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    private static <T> void writeList(String path, List<T> data) {

        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(path))) {

            out.writeObject(data);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Could not save data: " + e.getMessage(), e);
        }
    }

    // USER DATA

    public static List<User> getUsers() {
        return readList(USERS_FILE);
    }

    public static void saveUsers(List<User> users) {
        writeList(USERS_FILE, users);
    }

    // CROP DATA

    public static List<Crop> getCrops() {
        return readList(CROPS_FILE);
    }

    public static void saveCrops(List<Crop> crops) {
        writeList(CROPS_FILE, crops);
    }

    // FARMER REQUEST DATA

    public static List<FarmerRequest> getRequests() {
        return readList(REQUESTS_FILE);
    }

    public static void saveRequests(List<FarmerRequest> requests) {
        writeList(REQUESTS_FILE, requests);
    }

    // AUTHENTICATION

    public static User authenticate(String username, String password) {

        for (User u : getUsers()) {

            if (u.getUsername().equalsIgnoreCase(username.trim())
                    && u.getPassword().equals(password)) {

                return u;
            }
        }

        return null;
    }

    public static boolean usernameExists(String username) {

        for (User u : getUsers()) {

            if (u.getUsername().equalsIgnoreCase(username.trim())) {
                return true;
            }
        }

        return false;
    }
}