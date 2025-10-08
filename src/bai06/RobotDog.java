package bai06;

public class RobotDog {

    private String name;

    //Muốn Class con Override lại biến nào thì để biến đó là protected
    protected static String defaultName ;

    public RobotDog() {
    }

    public RobotDog(String name) {
        this.name = name;
    }

    //Được sinh ra sau khi tạo biến static dogId nên sẽ dc sử dụng =  return dogId

    //Class Method: method có từ khóa static
    //Vì nó truy xuất trực tiếp từ Class chứ ko pải instance
    public static String getDefaultName(){
        if (defaultName==null){
            return "Dog";
        }
        return defaultName;
    }

}
