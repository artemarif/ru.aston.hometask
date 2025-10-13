import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class Test {
    private Path data1 = Path.of("C:\\Users\\Hennem\\IdeaProjects\\ExeptionAndIO\\src\\main\\resources\\data1.txt");
    private Path data2 = Path.of("C:\\Users\\Hennem\\IdeaProjects\\ExeptionAndIO\\src\\main\\resources\\data2.txt");

    private MyFileOper myFileOper;

    @BeforeEach
    void setUp() {
        myFileOper = new MyFileOper();
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Создаёт файл без ошибок")
    void testCreate() {
        assertEquals(myFileOper.create(data2), "Файл Создан");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Удаляет файл без ошибок")
    void testDelete() {
        assertEquals(myFileOper.delete(data1), "Файл удалён");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Ошибка MyException при передаче отсутсвующего файла")
    void testWriteNotExist() {

        assertThrows(MyExeption.class, () -> {
            myFileOper.write(data1, "data");
        });
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Запись в существующий файл")
    void testWrite() {
        String res;
        try {
            if (!Files.exists(data1)) {
                Files.createFile(data1);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        myFileOper.write(data1, "test");
        try {
            res = Files.readString(data1);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                Files.delete(data1);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        assertEquals(res, "test");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Ошибка")
    void testReadFileNotExist() {
        assertThrows(MyExeption.class, () -> {
            myFileOper.reader(data1);
        });
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Запись")
    void testReader() {
        assertEquals(myFileOper.reader(data2), "data");
    }
}