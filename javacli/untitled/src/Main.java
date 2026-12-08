import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static ArrayList<Felvonulas> data = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        read();
        System.out.println("1. feladat");
        System.out.println("Beolvasott sorok száma: " + data.size());

        System.out.println("2. feladat");
        int count = 0;
        Felvonulas big = null;
        for (Felvonulas line : data){

            if (count < line.getCount()){
                count = line.getCount();
                big = line;
            }
        }
        System.out.println("Legnagyobb létszámú demonstráció: ");
        System.out.println("Azonosító: " + big.getDemonstration_id());
        System.out.println("Név: " + big.getDemonstration_name());
        System.out.println("Dátum: " + big.getDate());
        System.out.println("Létszám: " + big.getCount());
        System.out.println("Párt: " + big.getParty());
        System.out.println("Vezető: " + big.getLeader_name());

        System.out.println("3. feladat");
        HashMap<String, Integer> asd = new HashMap<>();
        ArrayList<Felvonulas> csokkeno = new ArrayList<>(); //TODO -- reverse sort
        for (Felvonulas line : data){
            LocalDate date = LocalDate.parse(line.getDate());
            if (date.getYear() == 2026){
                csokkeno.add(line);
                asd.put(line.getDemonstration_name(), line.getCount());
            }
        }
        System.out.println("2026-ban kezdőd demonstrációk: ");
        for (String line : asd.keySet()){

            System.out.println(line+ " - " + asd.get(line) + " fő");
        }
        System.out.println();

        System.out.println("4. feladat");
        Set<String> tempName = new HashSet<>();
        for (Felvonulas line : data){
            tempName.add(line.getAttendant_name());
        }
        System.out.println("Egyedi résztvevők száma: " + tempName.size());
        int random = (int) Math.round(Math.random() * tempName.size());

        int index = 0;
        String randomName = "";
        for (String line : tempName){
            if (index == random){
                randomName = line;
            }
            index ++;
        }
        System.out.println("Véletlenszerűen választott résztvevő: " + randomName);
        System.out.println("A választott résztvevő demonstrációi: ");

        for (Felvonulas line : data){
            if (Objects.equals(line.getAttendant_name(), randomName)){
                System.out.println(" - " + line.getDemonstration_name() + " ("+ line.getDate() + ")");
            }
        }

        System.out.println("5. feladat");
        int words = wordCalc("asd asd asd");
        System.out.println("asd asd asd -> " + words);
        words = wordCalc("nem tudom");
        System.out.println("nem tudom -> " + words);

        String demonstr = "";
        int wordCount = 0;
        for (Felvonulas line : data){
            if (wordCount < wordCalc(line.getDemonstration_name())){
                demonstr = line.getDemonstration_name();
            }
            wordCount = wordCalc(line.getDemonstration_name());
        }

        System.out.println("Leghosszabb demonstrációnév: ");
        System.out.println(demonstr + " (" + wordCount + ")");

        System.out.println("6. feladat");
        Set<Integer> dates = new HashSet<>();
        for (Felvonulas line : data){
            LocalDate year = LocalDate.parse(line.getDate());
            dates.add(year.getYear());
        }


        System.out.println("Demonstrációk száma éves bontásban: ");
        int num = 0;
        for (int years : dates){
            num = 0;
            for (Felvonulas line : data){
                LocalDate year = LocalDate.parse(line.getDate());
                if (year.getYear() == years){
                    num ++;
                }
            }
            System.out.println(years + ": " + num);
        }

        System.out.println("7. feladat");

        ArrayList<Felvonulas> writeOut = new ArrayList<>();
        for (Felvonulas line : data){
            if (line.getCount() <= 100){
                writeOut.add(line);
            }
        }

        try (PrintWriter writer = new PrintWriter(
                "rovidek.txt",
                StandardCharsets.UTF_8
        )) {
            for (Felvonulas item : writeOut) {
                writer.print(item.getDemonstration_id());
                writer.print(";");
                writer.print(item.getDemonstration_name());
                writer.print(";");
                writer.print(item.getDate());
                writer.print(";");
                writer.print(item.getCount());
                writer.print(";");
                writer.print(item.getParty());
                writer.print(";");
                writer.print(item.getLeader_name());
                writer.print(";");
                writer.print(item.getAttendant_name());
                writer.print("\n");
            }
        }

        System.out.println("A legfeljebb 100 fős demonstrációk adatai elmentve a rovidek.txt fájlba.");
        System.out.println("Mentett elemek száma: " + writeOut.size());
        for (Felvonulas item : writeOut){
            System.out.println(" - " + item.getDemonstration_name() + "("+item.getCount()+" fő)");
        }
    }

    public static int wordCalc(String words){
        String[] splitted = words.split(" ");
        return splitted.length;
    }

    public static void read(){
        try (Scanner scanner = new Scanner(
                new File("felvonulasok.csv"),
                StandardCharsets.UTF_8
        )) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                Felvonulas felv = new Felvonulas();

                String line = scanner.nextLine();
                String[] fields = line.split(";", -1);
                System.out.println(Arrays.toString(fields));
                felv.setDemonstration_id(Integer.parseInt(fields[0]));
                felv.setDemonstration_name(fields[1]);
                felv.setDate(fields[2]);
                felv.setCount(Integer.parseInt(fields[3]));
                felv.setParty(fields[4]);
                felv.setLeader_name(fields[5]);
                felv.setAttendant_name(fields[6]);

                data.add(felv);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}