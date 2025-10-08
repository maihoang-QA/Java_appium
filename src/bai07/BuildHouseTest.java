package bai07;

public class BuildHouseTest {
    public static void main(String[] args) {

        //Immutable Object
        //immutable object (đối tượng bất biến) là một đối tượng mà sau khi được khởi tạo, trạng thái của nó không thể thay đổi được.
        // Điều này có nghĩa là một khi các giá trị của các trường trong đối tượng đã được gán trong constructor, chúng không thể bị thay đổi bởi bất kỳ phương thức nào của đối tượng đó.
        //Ko có cách nào thay đổi attribute nào của các đối tượng house1, house2, house3 được nữa
        House house1 = new House.Builder().hasOngKhoi(true).color("black").build();
        House house2 = new House.Builder().hasOngKhoi(false).color("white").build();
        House house3 = new House.Builder().build();

        house1.buildHouse();
        house2.buildHouse();
        house3.buildHouse();



    }
}
