- Finally Block: Dù có lỗi hay ko có lỗi thì chuyện này cũng pải xảy ra
- Try pải đi vs catch hoặc finally, try ko đi 1 minh dc
- Recap:
- Lỗi xảy ra thường có 3 loại:
+ Lỗi compie time
+ Lỗi Runtime
+ Lỗi logic
> Khi nói handle exception là handle lỗi xảy ra lúc Runtime
> Nếu ko handle exception khi chương trình xảy ra lỗi sẽ có 2 vấn đề:
+ Crash chương trình
+ Mình ko bit thực sự đang lỗi xảy ra ở đâu
> Khi mình mún catch thì ở đâu đó nó pải throw ra cái gì đó mình mới catch dc (có ng ném mình ms chộp dc)
> Finally block tức là dù có lỗi hay ko có lỗi ở catch block thì đều thực hiện dc
> Try đi vs catch hoặc try rồi finally chứ try ko đi 1 mình