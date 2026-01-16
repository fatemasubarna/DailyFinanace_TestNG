package config;

import org.testng.annotations.DataProvider;

import java.nio.file.Paths;

public class RegisterDataSet {

    private static final String Register_USERS_CSV = "./src/test/resources/userRegister.csv";

    @DataProvider(name = "RegisterDataSet")
    public static Object[][] getCSVData() {
        // Will throw a clear IllegalArgumentException if headers are missing
        return utils.CsvIO.readCsvAsObjectArray(
                Paths.get(Register_USERS_CSV ),
                "firstName",
                "lastName",
                "email",
                "password",
                "phone",
                "address",
                "gender",
                "termsAccepted"
        );
    }
}