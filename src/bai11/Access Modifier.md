- Gồm các từ khóa: private, default, protected, public
> Dùng để giới hạn phạm vi truy cập từ bên ngoài vào nội hàm 
+ Default package method: chỉ cho phép truy cập từ con và cùng package (khác package mà kế thừa lại cũng ko truy cập dc)
> Ví dụ: 
public class Animal{
 void sayHello(){
System.out.println("Say hello");
}
}
> Muốn abstract hoặc inheritance thì dùng protected (ở đâu cũng sẽ override dc dù cùng hay khác package)
NOTE: Access Modifier ở ngữ cảnh kế thừa:
+ Access Modifier của con ít nhất phải bằng level của cha hoặc lớn hơn
+ Chung package thì tất cả các method để default hết
+ Khác package thì tất cả các method để protected hết
+ Ở đời con sẽ để là public vì mong muốn ở bên ngoài dùng lại thằng con của nó
