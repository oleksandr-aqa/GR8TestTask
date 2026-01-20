import api.BrewRequest;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class BaseTest {

    protected BrewRequest brewRequest;
    protected SoftAssert softAssert;
    protected final int PER_PAGE_DEFAULT = 50;

    @BeforeMethod
    public void setUp() {
        brewRequest = new BrewRequest();
        softAssert = new SoftAssert();
    }
}
