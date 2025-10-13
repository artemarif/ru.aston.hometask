import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MyFileOper {
    public String create(Path path) {
        try {
            if (!Files.exists(path)) {
                Files.createFile(path);
            }
            return "Файл Создан";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String delete(Path path) {
        try {
            if (Files.exists(path)) {
                Files.delete(path);
            }
            return "Файл удалён";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void write(Path path, String string) {
        try {
            if (Files.exists(path)) {
                Files.write(path, string.getBytes());
            } else {
                throw new MyExeption("Файла не существует");
            }
        } catch (IOException e) {
            throw new MyExeption(e);
        }
    }

    public String reader(Path path) {
        String res;
        try {
            if (!Files.exists(path)) {
                throw new MyExeption("Ошибка");
            }
            res = Files.readString(path);
        } catch (IOException e) {
            throw new MyExeption("Грубая ошибка", e.getCause());
        }
        return res;
    }

}