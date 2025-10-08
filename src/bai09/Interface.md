1. Mục đích sử dụng
- Fully abstraction method
- Mong muốn k dùng hàm đó thì thay vì vào thay đổi nội hàm của nó sẽ implement cái 
interface rồi override lại hàm đó ể dùng
- Một interface có thể kế thừa 1 hoặc nhiều interface khác
- Tất cả các biến của interface đều mặc định là public static final
-> Nên nếu dùng static block thì sẽ ko override lại dc giá trị mà pải dùng extends Interface đó
thì mới override lại dc giá trị của biến
- Selenium có 2 interface: WebDriver và WebElement

NOTE:
## Interface
- Complete/fully abstraction. It force the concrete classes to
implement all abstract methods. List interface<---ArrayList
- is also an extension/contract to provide ability for some classes
- Utility/API Collection: sort List<?> <------ implements IComparable compareTo
- Also, it provides some common methods by using default method
- Use interface like a constant pool/constant holder
###Interface vs Abstract
- Abilities/Extensions: Unrelated to classes -> interfaces
- Closely related + API to handle something from classes.