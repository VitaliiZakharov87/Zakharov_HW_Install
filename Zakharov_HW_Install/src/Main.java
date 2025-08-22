import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StringBuilder log = new StringBuilder();
        List<String> namesDirectory = List.of("src", "res", "savegames", "temp", "src/main", "src/test");
        for (String nameDir : namesDirectory) {
            File dir = new File("D://Games/" + nameDir);

            if (dir.mkdir())
                log.append("Каталог " + dir.getName() + " создан" + "\n");
            else log.append("Каталог " + dir.getName() + " не создан" + "\n");
        }
        List<String> mainFiles = List.of("D://Games/src/main/Main.java", "D://Games/src/main/Utils.java");
        for (String fileName : mainFiles) {
            File myFile = new File(fileName);


            try {
                if (myFile.createNewFile())
                    log.append("Фаил " + myFile.getName() + " создан" + "\n");
                else log.append("Фаил " + myFile.getName() + " не создан, поскольку уже существует" + "\n");
            } catch (IOException ex) {
                log.append("Ошибка при создании фаила " + myFile.getName() + "\n");
            }
        }
        List<String> namesDirectory2 = List.of("drawables", "vectors", "icons");
        for (String nameDir : namesDirectory) {
            File dir = new File("D://Games/res/" + nameDir);

            if (dir.mkdir())
                log.append("Каталог " + dir.getName() + " создан" + "\n");
            else log.append("Каталог " + dir.getName() + " не создан" + "\n");
        }
        File myFile = new File("D://Games/temp/temp.txt");
        try {
            if (myFile.createNewFile()) {
                log.append("Фаил " + myFile.getName() + " создан" + "\n");

            } else log.append("Фаил " + myFile.getName() + " не создан, поскольку уже существует" + "\n");
            try (FileWriter writer = new FileWriter("D://Games/temp/temp.txt", true)) {

                writer.write(log.toString());


                writer.flush();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        } catch (IOException ex) {
            System.out.println("Ошибка при создании фаила " + myFile.getName() + "\n");
        }


    }
}