import org.example.Calculette;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCalculette {
//    on dit que on veux test a l'aide de annotation (cette methode on veux test )
    @Test(groups = { "test-group1" })
    public void  testadd() {
        Calculette calc = new Calculette();
        Assert.assertEquals(calc.add(12.0, 8.0), 20.0);
    }
    @Test
    public void  testsoustraction() {
        Calculette calc = new Calculette();
        Assert.assertEquals(calc.soustraction(12.0, 8.0), 4.0);
    }
    @Test(groups = { "test-group2" })
    public void  testmulti() {
        Calculette calc = new Calculette();
        Assert.assertEquals(calc.multi(2.0, 8.0), 17.0);
    }
    @Test
    public void  testdivise() {
        Calculette calc = new Calculette();
        Assert.assertEquals(calc.divise(12.0,2.0),6.0);


    }}

















//        double resultat;
//        jeu de test (12.0,8.0)
//        resultat=calc.add(12.0,8.0);
//        if(resultat==20.0){
//            System.out.println("Test OK");
//        }
//        else {
//            System.out.println("Test fail");
//        }
//    }

//}
