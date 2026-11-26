import org.junit.jupiter.api.Test;

import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.*;

class RegexTest {

    @Test
    public void test() {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9.+_-]+@[a-zA-Z0-9]+(\\.[a-zA-Z0-9]+)*\\.[a-zA-Z]{2,}$");
        assertTrue(pattern.matcher("test@example.com").matches());
        assertTrue(pattern.matcher("test@stu.vistula.edu.pl").matches());
        assertFalse(pattern.matcher("test@examplecom").matches());
        assertFalse(pattern.matcher("test@vistula..pl").matches());
    }
}