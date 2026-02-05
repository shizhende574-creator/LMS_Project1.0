import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //创建管理员和扫描器
        LibraryManager manager = new LibraryManager();
        Scanner scanner = new Scanner(System.in);

        //运行程序
        while (true) {
            System.out.println("\n========== 图书管理系统 ==========");
            System.out.println("1. 添加图书");
            System.out.println("2. 查看所有图书");
            System.out.println("3. 借阅图书");
            System.out.println("4. 归还图书");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作 (输入数字): ");

            //读取用户输入的数字
            int choice = scanner.nextInt();
            scanner.nextLine();

            //分支判断
            if (choice == 1) {
                //添加图书
                System.out.println("请输入书名:");
                String title = scanner.nextLine();

                System.out.println("请输入作者:");
                String author = scanner.nextLine();

                System.out.println("请输入价格:");
                double price = scanner.nextDouble();
                scanner.nextLine();

                System.out.println("请输入ISBN:");
                String isbn = scanner.nextLine();

                //造书，入库
                Book newBook = new Book(title, author, price, isbn);
                manager.addBook(newBook);

            } else if (choice == 2) {
                //查看列表
                manager.printAllBooks();

            } else if (choice == 3) {
                //借书
                System.out.println("请输入要借阅图书的 ISBN:");
                String isbn = scanner.nextLine();
                manager.borrowBook(isbn);

            } else if (choice == 4) {
                //还书
                System.out.println("请输入要归还图书的 ISBN:");
                String isbn = scanner.nextLine();
                manager.returnBook(isbn);

            } else if (choice == 5){
                //存档
                System.out.println("正在保存数据...");
                manager.saveBooks();

                //退出
                System.out.println("再见！");
                break;

            } else {
                System.out.println("输入错误，请重新选择！");
            }
        }
    }
}