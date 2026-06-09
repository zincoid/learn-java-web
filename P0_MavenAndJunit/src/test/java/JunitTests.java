import com.zincoid.IdCardService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("测试集")
public class JunitTests
{
    IdCardService IdCardService;

    @BeforeEach
    public void setUp() {
        IdCardService = new IdCardService();
    }

    // @BeforeEach
    // public void beforeEach() {
    //     System.out.println("beforeEach");
    // }
    // @AfterEach
    // public void afterEach() {
    //     System.out.println("afterEach");
    // }
    // @BeforeAll
    // public static void beforeAll() {
    //     System.out.println("beforeAll");
    // }
    // @AfterAll
    // public static void afterAll() {
    //     System.out.println("afterAll");
    // }

    @DisplayName("测试获取年龄")
    @Test
    public void testGetAge() {
        Integer age1 = IdCardService.getAge("420123199001011234");
        Assertions.assertEquals(36, age1);
        Integer age2 = IdCardService.getAge("420123200001012345");
        Assertions.assertEquals(26, age2);
        Assertions.assertThrows(IllegalArgumentException.class, () -> IdCardService.getAge("1234"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> IdCardService.getAge(null));
    }

    @DisplayName("测试获取性别")
    @Test
    public void testGetGender() {
        String gender1 = IdCardService.getGender("420123199001011234");
        Assertions.assertEquals("男", gender1);
        String gender2 = IdCardService.getGender("420123199001012345");
        Assertions.assertEquals("女", gender2);
        Assertions.assertThrows(IllegalArgumentException.class, () -> IdCardService.getGender("1234"));
        Assertions.assertThrows(IllegalArgumentException.class, () -> IdCardService.getGender(null));
    }

    @DisplayName("测试获取年龄和性别")
    @ParameterizedTest
    @ValueSource(strings = {"420123199001011234", "420123199001012345"})
    public void testGetAgeAndGender(String idCard) {
        Integer age = IdCardService.getAge(idCard);
        String gender = IdCardService.getGender(idCard);
        System.out.println(age + " " + gender);
    }
}
