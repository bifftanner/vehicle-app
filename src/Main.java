import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

import com.google.gson.*;

public class Main {
    public static ArrayList<Motorcycle> motorcycles = new ArrayList<>();
    public static ArrayList<StreetLegal> streetLegal = new ArrayList<>();

    public static void main(String[] args) {

        Dirtbike yamaha = new Dirtbike("Dirtbike","Kawasaki", "kx450", 90, 450, 1, "four stroke", 14, 18);
        Cruiser harley = new Cruiser("Cruiser","Harley Davidson", "Nightster", 115, 975, 2, 0, false, "7fn127");
        Sportbike gixxer = new Sportbike("Sportbike","Yamaha", "R1", 190, 1000, 2, 60, 5, "f9a2fg");

        motorcycles.add(yamaha);
        motorcycles.add(gixxer);
        motorcycles.add(harley);

        streetLegal.add(gixxer);
        streetLegal.add(harley);

        System.out.println("Printing Ride Function");
        System.out.println("----------------------");

        for (Motorcycle m : motorcycles) {
            System.out.println(m.Ride());
        }


        System.out.println("Printing RideStreetLegal Function");
        System.out.println("----------------------");

        for (StreetLegal s : streetLegal) {
            System.out.println(s.RideStreetLegal());
        }

        System.out.println("----------------------");
        System.out.println("Save file will be saved here: " + System.getProperty("user.dir"));


        SaveToJson("save.txt");

        for (Motorcycle m : motorcycles) {
            System.out.println(m.Ride());
        }

        Gson gson = new Gson();
        System.out.println("----------------------");
        System.out.println("Read SaveFile and created new objects");
        System.out.println("(Will Print Duplicate Objects)");
        ReadFromJson("save.txt");
        System.out.println("----------------------");
        System.out.println("=== RUNNING PARSER TESTS ===");
        System.out.println("============================");
        for (Motorcycle m : motorcycles) {
            System.out.println(m.Ride());
        }
    }


    public static void SaveToJson(String filename) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(motorcycles);
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write(json);
            writer.close();
        } catch (IOException e) {
            System.out.println("Could not save party: " + e.getMessage());
        }
    }

    public static void ReadFromJson(String filename) {
        Gson gson = new Gson();
        try {
            FileReader reader = new FileReader(filename);
            JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();
            reader.close();
            motorcycles = new ArrayList<>();
            streetLegal = new ArrayList<>();
            for (JsonElement e : array) {
                if (e.isJsonNull()) continue;
                JsonObject obj = e.getAsJsonObject();
                String type = obj.get("charClass").getAsString();
                if (type.equals("Dirtbike")) {
                    motorcycles.add(gson.fromJson(obj, Dirtbike.class));
                } else if (type.equals("Cruiser")) {
                    motorcycles.add(gson.fromJson(obj, Cruiser.class));
                    streetLegal.add(gson.fromJson(obj, Cruiser.class));
                } else if (type.equals("Sportbike")) {
                    motorcycles.add(gson.fromJson(obj, Sportbike.class));
                    streetLegal.add(gson.fromJson(obj, Sportbike.class));
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read party: " + e.getMessage());
        }

    }
}