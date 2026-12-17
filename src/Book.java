public class Book {
    private String title;
    private int pages;

    public Book(String title,int pages){
        this.pages=pages;
        this.title=title;
    }

    public void printInfo(){
        System.out.println(title + ": " + pages + "pages");
    }
    public int getPages(){
        return pages;
    }
    public void setPages(int pages){
        this.pages=pages;
    }
}
