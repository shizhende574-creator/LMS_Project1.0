import java.util.ArrayList;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;

public class LibraryManager {
    //创建书架
    private ArrayList<Book> books = new ArrayList<>();

    // 构造方法
    public LibraryManager() {
        loadBooks();
    }

    //根据 ISBN 找书
    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    //添加图书
    public void addBook(Book newBook) {
        for (Book existingBook : books) {
            if (existingBook.getIsbn().equals(newBook.getIsbn())) {
                System.out.println("❌ 错误：图书《" + newBook.getTitle() + "》已存在(ISBN重复)，拒绝入库！");
                return;
            }
        }

        books.add(newBook);
        System.out.println("✅ 图书《" + newBook.getTitle() + "》已入库！");
    }

    //借书
    public void borrowBook(String isbn) {
        //找书
        Book foundBook = findBookByIsbn(isbn);

        //没找到
        if (foundBook == null) {
            System.out.println("❌ 错误：找不到 ISBN 为 " + isbn + " 的图书！");
            return;
        }

        //检查状态
        if (foundBook.isBorrowed()) {
            System.out.println("❌ 错误：图书《" + foundBook.getTitle() + "》已被借出！");
        } else {
            foundBook.setBorrowed(true);
            System.out.println("✅ 成功：您已借阅《" + foundBook.getTitle() + "》");
        }
    }

    //还书
    public void returnBook(String isbn) {
        //找书
        Book foundBook = findBookByIsbn(isbn);

        //没找到
        if (foundBook == null) {
            System.out.println("❌ 错误：找不到 ISBN 为 " + isbn + " 的图书！");
            return;
        }

        //校验状态
        if (!foundBook.isBorrowed()) {
            System.out.println("❌ 错误：图书《" + foundBook.getTitle() + "》在架上，无需归还！");
        } else {
            foundBook.setBorrowed(false);
            System.out.println("✅ 成功：图书《" + foundBook.getTitle() + "》已归还！");
        }
    }

    //遍历查看图书
    public void printAllBooks() {
        System.out.println("--- 目前馆藏图书 ---");

        for (Book book : books) {
            String statusStr = (book.isBorrowed() ? "[已借出]" : "[在架]");

            System.out.println("状态: " + statusStr + " | 书名: " + book.getTitle() + " | 作者: " + book.getAuthor());
        }

        System.out.println("共计: " + books.size() + " 本");
    }

    //保存数据到文件
    public void saveBooks() {
        try {
            //创建一个写文件的流
            BufferedWriter writer = new BufferedWriter(new FileWriter("books.txt"));

            //遍历内存里的每一本书
            for (Book book : books) {
                //把书变成一行逗号分隔的字符串
                String line = book.getTitle() + "," +
                        book.getAuthor() + "," +
                        book.getPrice() + "," +
                        book.getIsbn() + "," +
                        book.isBorrowed();

                //写入文件
                writer.write(line);
                writer.newLine();
            }

            //关掉流
            writer.close();
            System.out.println("💾 数据保存成功！");

        } catch (IOException e) {
            //打印错误信息
            System.out.println("❌ 保存失败：" + e.getMessage());
        }
    }

    //从文件读取数据
    public void loadBooks() {
        try {
            //创建读取流
            BufferedReader reader = new BufferedReader(new FileReader("books.txt"));
            String line;

            //行一行地读
            while ((line = reader.readLine()) != null) {
                //切割字符串
                String[] parts = line.split(",");

                //确保这一行数据是完整的
                if (parts.length >= 5) {
                    String title = parts[0];
                    String author = parts[1];
                    double price = Double.parseDouble(parts[2]); // 文字转数字
                    String isbn = parts[3];
                    boolean isBorrowed = Boolean.parseBoolean(parts[4]); // 文字转布尔

                    //还原为 Book 对象
                    Book book = new Book(title, author, price, isbn);
                    //恢复借阅状态
                    book.setBorrowed(isBorrowed);

                    //放回书架
                    books.add(book);
                }
            }
            reader.close();
            System.out.println("📂 成功加载历史数据！");

        } catch (FileNotFoundException e) {
            System.out.println("🆕 暂无历史数据，初始化新库。");
        } catch (IOException e) {
            System.out.println("❌ 读取失败：" + e.getMessage());
        }
    }
}
