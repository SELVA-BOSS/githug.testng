import org.testng.annotations.*;

public class AnnotationExample {
    //sequence of annotations
    //
    @BeforeClass
    public void play(){
        System.out.println("play cricket");
    }
    @AfterClass
    public void display()
    {
        System.out.println("print display");
    }
    @Test
    public void add()
    {
        System.out.println("add friends");
    }
    @AfterMethod
    public void disp()
    {
        System.out.println("disp my house");
    }
    @BeforeMethod
    public void dis()
    {
        System.out.println("dis my car");
    }



}
