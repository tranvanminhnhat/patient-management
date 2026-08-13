import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class PatientIntegrationTest {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "http://localhost:4004";
    }

}
