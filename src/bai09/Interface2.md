Interface
-	Selenium có 2 interface: WebDriver, WebElement
-	Fully abstraction
-	Tất cả method trong interface là public. Ví dụ chỉ cần double speed (ko pải public double speed). Tương tự variable : String lesson1 = “123”;
-	Static method trong interface pải có 1 body
-	Class mà implements interface thì pải implement tất cả method trong interface (giống abstraction)
-	Nếu mun trừu tượng hóa 1 group của nhèo member và bắt n pải implement những method nào đó để có thể return về cho Controller > trong ngữ cảnh này thì abstract class và interface đều đáp ứng dc
-	Giống:
+ Khi muốn trừu tượng hóa 1 group gồm có các member có mối quan hệ closely (mối liên hệ mật thiết như trong cùng 1 công ty, trong cùng 1 gia đình) thì trong thiết kế hệ thống dùng abstract class hoặc interface đều giải quyết dc bằng cách cho các abstract method
+ Abstract method của abstract class thì pải declare là abstract method: protected abstract String makeSound().
+ Còn Abstract method của interface thì chỉ cần ghi kiểu trả về + tên method = public abstract method. Ví dụ int speed() nó sẽ dc default public abstract method trong interface

-	Khác:
+ 1 class muốn implement 1 behavior nào đó mà cái behavior có thể tồn tại trong nhiều cái group member khác nhau . Ví dụ: con chim thuộc lớp lông vũ, con người thuộc lớp thú không có mối liên hệ gì với nhau nhưng đều tồn tại đặc tính chung: đều có khả năng giao tiếp giữa cùng loài vs nhau > mình cần implement 1 cái behavior là communicate . Communicate giữa chim vs người khác nhau nhưng đều là communicate.
+ Khi muốn cung cấp behavior cho 1 tập hợp các lớp đối tượng nào đó và có nhiều hơn 1 behavior > Thì dùng interface vì nó sẽ cung cấp đa kế thừa (cho phép kế thừa nhiều behavior để cho class con đi override lại)
+ Abstract class sẽ ko thể cung cấp behavior cho các lớp khác (không nhất thiết pải quan hệ class cha – con) nhưng Interface thì có thể cho implement nhiều behavior khác nhau ko nhất thiết pải từ class cha.
+ Có thể implement nhiều interface để cung cấp những tính năng j đó cho lớp của mình mà interface đó ko cần pải nằm trong những group member có liên hệ mật thiết với nhau (ko cần cùng lớp với nhau)
+ Interface xây dựng tập hợp các hằng số mà các hằng số này cho phép override (khác vs final) _ dc áp dụng trong appium
+ Một interface có thể đi kế thừa 1 hoặc nhiều interface khác.
+ Một class có thể implement 1 hoặc nhiều interface
+ Không có quyền đi dùng static block để override 1 giá trị final bên trong interface. Nhưng khi extends 1 interface khác từ interface đó thì có thể override lại . Ví dụ:

Pubic interface Slug{
String lesson1 = “/abs”;
}
Public interface SlugEx extends Slug {
String lesson1 = “abc”; //override lại giá trị lesson1
String lesson2 = “253”; //thêm giá trị lesson2
}
	Xử lý class Controller
Public class Blog implements SlugEx {
Public static void main (String[] args){
System.out.printn (lesson1); > ra abc (ko pải giá trị cũ abs)
System.out.printn (lesson2);
}
}
	Vừa có giá trị mới và vừa có giá trị cũ đã override
	Tóm tắt có 3 ý chính về interface:
+ Dùng fully abstraction (method: đều là abstract method/ variable: đều là public static final /Nếu có static method thì pải có body của method đó)
+ Interface cung cấp 1 behavior nào đó cần trả về giá trị cho controller mà cái behavior ko nhất thiết phải nằm trong các class member chung các group giống nhau
+ Dùng interface để tạo ra các constance pool > nằm ở mobile capalibity của appium
-	Defaul method trong interface:
     Public interface Sth {
     Void sayHello (String name);
     Default void getting(){} //default method > Cẩn thận ít dùng, ko nên nhét quá nhiều thứ trong interface
     }
