package bai08;

import java.util.Arrays;
import java.util.List;

public class TestLoginPage {
    public static void main(String[] args) {
        testInternalLoginPage();
        testExternalLoginPage();

        //Khởi tạo đối tượng của Class abstract là class con1
        LoginPage loginPage = new InternalLoginPage();
        String systemInfor = "abc";
        if (systemInfor.equals("abc")){
            //override lại đối tượng là đối tượng khởi tạo của class con2
            loginPage = new ExternalLoginPage();
        }
//        InternalLoginPage loginPage2 = new InternalLoginPage();
        //Taọ ra 1 list nhưng fix lengh của nó, ko cho thêm mói hoặc xóa bớt
        //Chỉ cho phép override lại giá trị trong list thôi
        List<String> stringList1 = Arrays.asList("abc", "bnh");
    }

    private static void testInternalLoginPage() {
        LoginPage loginPage = new InternalLoginPage();
        loginPage.login();
    }

    private static void testExternalLoginPage() {
        LoginPage loginPage = new ExternalLoginPage();
        loginPage.login();
    }
}
