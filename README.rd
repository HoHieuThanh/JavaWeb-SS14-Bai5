Phần 1:
Entity: Order, OrderDetail, Product, Wallet, Vendor
Vendor 1 - n Product
Order 1 - n OrderDetail
OrderDetail n - 1 Product

Luồng dữ liệu:
- Menu Console
- Controller (giả lập bằng main)
- Service (Business Logic + Transaction)
- Repository (Hibernate Session)
- Database

Phần 2:
1. Mất kết nối DB giữa chừng
Nếu không transaction: ví đã trừ tiền nhưng order chưa tạo

2. User nhập sai dữ liệu
Nhập "abc" thay vì số -> crash nếu không validate

3. Concurrent mua cùng lúc
-> stock âm nếu không lock