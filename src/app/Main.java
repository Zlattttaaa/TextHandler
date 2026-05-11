package app;

import java.nio.file.Paths;

public class Main {

    private static final String BASE_PATH = "files/";

    public static void main(String[] args) {

        FileHandler handler = new FileHandler();

        String newFileName = "myfile";
        String content = "Super information.";

        String path = BASE_PATH + newFileName + ".txt";

        // Створення файлу
        getOutput(handler.createFile(path));

        // Запис у файл
        getOutput(handler.writeToFile(Paths.get(path), content));

        // Читання файлу
        getOutput("CONTENT: " + handler.readFromFile(path));
    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}