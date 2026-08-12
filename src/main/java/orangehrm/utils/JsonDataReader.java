package orangehrm.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

import orangehrm.models.EmployeeData;
import java.io.File;

public class JsonDataReader {
	public static EmployeeData getEmployeeData() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                new File("src/main/resources/employee.json"),
                EmployeeData.class
        );
    }
}
