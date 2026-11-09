import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static ArrayList<Motorcycle> motorcycles = new ArrayList<>();
    public static ArrayList<StreetLegal> streetLegal = new ArrayList<>();

    public static void main(String[] args) {

        Dirtbike yamaha = new Dirtbike("Kawasaki", "kx450", 90, 450, 1, "four stroke", 14, 18);
        Cruiser harley = new Cruiser("Harley Davidson", "Nightster", 115, 975, 2, 0, false, "7fn127");
        Sportbike gixxer = new Sportbike("Yamaha", "R1", 190, 1000, 2, 60, 5, "f9a2fg");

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

        try {
            FileWriter fw = new FileWriter("save.txt");
            for (Motorcycle m : motorcycles) {
                fw.write(m.toCSV() + "\n");
            }
            fw.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        ReadFile("save.txt");
        System.out.println("----------------------");
        System.out.println("Read SaveFile and created new objects");
        System.out.println("(Will Print Duplicate Objects)");
        System.out.println("----------------------");
        for (Motorcycle m : motorcycles) {
            System.out.println(m.Ride());
        }

        System.out.println("=== RUNNING PARSER TESTS ===");
        testParsingGoodLine();
        testParsingBadFieldCount();
        testParsingInvalidNumber();
        testParsingEmptyLine();
        System.out.println("============================");
    }


    public static void ReadFile(String filename) {
        try {
            Scanner fileScanner = new Scanner(new File(filename));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                Motorcycle m = parseLine(line);
                if (m != null) {
                    motorcycles.add(m);
                    if (m instanceof StreetLegal) {
                        streetLegal.add((StreetLegal) m);
                    }
                } else {
                    System.out.println("Skipping malformed line: " + line);
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Motorcycle parseLine(String line) {
        String[] split = line.split(",");

        if (split.length != 9) {
            return null;
        }

        try {
            String type = split[0];
            String make = split[1];
            String model = split[2];

            int topSpeed = Integer.parseInt(split[3]);
            int engineDisplacement = Integer.parseInt(split[4]);
            int passengerCapacity = Integer.parseInt(split[5]);

            if (type.equals("Dirtbike")) {
                String engineType = split[6];
                int suspensionTravel = Integer.parseInt(split[7]);
                int tireSize = Integer.parseInt(split[8]);

                return new Dirtbike(make, model, topSpeed, engineDisplacement,passengerCapacity, engineType, suspensionTravel, tireSize);
            } else if (type.equals("Sportbike")) {
                int maxLeanAngle =  Integer.parseInt(split[6]);
                int tractionControlLevel = Integer.parseInt(split[7]);
                String licensePlate = split[8];

                return new Sportbike(make, model, topSpeed, engineDisplacement, passengerCapacity, maxLeanAngle, tractionControlLevel, licensePlate);
            } else if (type.equals("Cruiser")) {
                int saddlebagCapactity = Integer.parseInt(split[6]);
                boolean hasPassengerBackrest =  Boolean.parseBoolean(split[7]);
                String licensePlate =  split[8];

                return new Cruiser(make, model, topSpeed, engineDisplacement, passengerCapacity, saddlebagCapactity, hasPassengerBackrest, licensePlate);
            }
        } catch (NumberFormatException e) {
            return null;
        }

        return null;
    }

    public static void testParsingGoodLine() {
        String goodLine = "Dirtbike,Yamaha,TT-R230,80,223,1,four stroke,11,18";
        Motorcycle m = parseLine(goodLine);

        if (m != null && m.getModel().equals("TT-R230")) {
            System.out.println("PASS: Good line parsed successfully.");
        } else {
            System.out.println("FAIL: Good line failed to parse.");
        }
    }

    public static void testParsingBadFieldCount() {
        String badLine = "Dirtbike,Yamaha,TT-R230,80";
        Motorcycle m = parseLine(badLine);

        if (m == null) {
            System.out.println("PASS: Bad field count rejected cleanly.");
        } else {
            System.out.println("FAIL: Bad field count was accepted");
        }
    }

    public static void testParsingInvalidNumber() {
        String badNumberLine = "Dirtbike,Yamaha,TT-R230,banana,223,1,four stroke,11,18";
        Motorcycle m = parseLine(badNumberLine);

        if (m == null) {
            System.out.println("PASS: Invalid number parsed caught safely.");
        } else {
            System.out.println("FAIL: Invalid number was accepted.");
        }
    }

    public static void testParsingEmptyLine() {
        String emptyLine = "";
        Motorcycle m = parseLine(emptyLine);

        if (m == null) {
            System.out.println("PASS: Empty line rejected cleanly.");
        } else {
            System.out.println("FAIL: Empty line was accepted.");
        }
    }
}