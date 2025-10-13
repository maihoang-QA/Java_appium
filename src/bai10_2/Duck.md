##Duck game
- Vịt cỏ: Không bay được
- Vịt cỏ mẹ: kêu quác quác (quac quac)
- Vịt cỏ con: chíp chíp (squeak)
- Vịt trời : Bay dc
- > Khi nhắc tơí 1 behavior mà behavior đó lúc có lúc ko > Nghĩ tới interface vì chỉ có
  > interface ms implement dc multiple behavior
  > Mà những cái behavior này có thể nó tồn taị trong cùng 1 lớp vs nhau hoặc khác lớp nhau
  > Ví dụ case naỳ là cùng vịt nhưng lại có vịt trời, vịt cỏ...
  > Cách giải quyết vấn đề là dùng :Strategy Design Pattern
  > Sách : [PDF] clean code trên github, [PDF] headfirst design pattern trn github
  > 
> NOTE 1: Strategy Design Pattern
+ Ko implement trực tiếp interface (ko dùng trực tiếp interface)
+ Có các middle class to implement behaviors/abilities...
> NOTE 2: Không dc tạo instance từ abstract class và interface
> 