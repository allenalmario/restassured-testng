package testData;

import pojo.User;

import static utils.Utils.getFaker;

public class TestDataBuild {

//    public static String putValueIntoField(String field, String value) {
//
//    }

    public static User userSetUp() {
        User user = new User();

        user.setId(getFaker().idNumber().hashCode());
        user.setUsername(getFaker().name().username());
        user.setFirstName(getFaker().name().firstName());
        user.setLastName(getFaker().name().lastName());
        user.setEmail(getFaker().internet().emailAddress());
        user.setPassword(getFaker().internet().password());
        user.setPhone(getFaker().phoneNumber().cellPhone());

        return user;
    }

}
