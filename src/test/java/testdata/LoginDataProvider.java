package testdata;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "validUsers", parallel = true)
    public static Object[][] validUsers() {

        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            //{"wrong_user", "wrong_password"},                          //FAIL
            {"performance_glitch_user", "secret_sauce"}
        };
    }
}