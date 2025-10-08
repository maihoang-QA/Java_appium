# Context
* Different attribute data set (Có những data lúc có lúc ko)
* Nếu dùng contructor Overloading  -> Tạo ra rất nhiều multiple contructor
--> Nên dùng Builder Design Pattern
* Builder Design Pattern là sẽ tạo ra các Immutable Object
* Dùng the concept Encapsulation (tính bao đóng, đi đóng gói toàn bộ các house)
* Main Class: from Constructor, attribute: private
* Xây dựng 1 Inner class Builder: same atrribute with main class
* Có các service method(method có kiểu public) chứa attribute -> Nhưng kiểu trả về sẽ là Builder
* Finally: Trong cái Builder class:
* build -> House -> house : Immutable

## OOP concepts
- Encapsulation (tính đóng gói)
- Inheritance (tính kế thừa)
- Abstraction
- Polymorphism
#Cuộc đua
- Chỉ cho những con vật trên mặt đất dc thi
- 1 con vật sẽ có tốc độ và bay dc hay ko
- Dùng Builder Design Patter
Extend
- - Horse, Tiger, Dog, Goose, Eagle, Falcon...
- Run on the ground: Applicable
- Animal: flyAble, speed, 
- Racing: Filter những con nào chạy trên mặt đất ms dc đua
- tính ra speed
- Lọc ra list ko bay dc -> đứng cổ vũ thôi
- list bay dc-> đi vào đua -> lấy ra speed