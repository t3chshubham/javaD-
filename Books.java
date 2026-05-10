public class Books {

    private String bookId;
    private String bookName;
    private float price;
    private String author;
    private String publishDate;
    private boolean isIssue;

    public Books(String bookId, String bookName, float price, String author, String publishDate) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.price = price;
        this.author = author;
        this.publishDate = publishDate;
        isIssue = false;
    }

    public String getBookId(){
        return bookId;
    }

    public void setBookId(String bookId){
        this.bookId = bookId;
    }

    public String getBookName(){
        return bookName;
    }

    public void setBookName(String bookName){
        this.bookName = bookName;
    }

    public float getPrice(){
        return price;
    }

    public void setPrice(float price){
        this.price = price;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public String getPublishDate(){
        return publishDate;
    }

    public void setPublishDate(String publishDate){
        this.publishDate = publishDate;
    }

    public boolean getIssue(){
        return isIssue;
    }

    public void setIssue(boolean isIssue){
        this.isIssue = isIssue;
    }

    public void displayBookDetails(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Name: " + bookName);
        System.out.println("Price: " + price);
        System.out.println("Author: " + author);
        System.out.println("Publish Date: " + publishDate);
        System.out.println("Issued: " + isIssue);
        System.out.println("----------------------");
    }
}




