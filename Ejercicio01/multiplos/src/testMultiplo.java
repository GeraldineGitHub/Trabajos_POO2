import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class testMultiplo {

    @Test
    public void testSumaMultiplo17(){
        multiplo num = new multiplo(17);
        assertEquals(60,num.sumaMultiplo());
    }

    @Test
    public void testSumaMultiplo15(){
        multiplo num = new multiplo(15);
        assertEquals(45,num.sumaMultiplo());
    }
}
