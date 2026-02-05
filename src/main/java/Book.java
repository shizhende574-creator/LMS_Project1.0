public class Book {
    //属性
    private String title;
    private String author;
    private double price;
    private String isbn;
    private boolean isBorrowed;

    //构造窗口
    public Book(String title, String author, double price, String isbn) {
        this.title = title;
        this.author = author;
        this.setPrice(price);
        this.isbn = isbn;
    }

    //getter\setter窗口
    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("错误：价格不能是负数！已重置为 0。");
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

