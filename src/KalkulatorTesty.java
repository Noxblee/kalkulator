import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KalkulatorTesty {
    @Test
    void zamienZDziesietnegoJezeliDwojkowy(){
        Assertions.assertEquals("A5", Kalkulator.zDziesietnego(2, 165));
    }
}
