class Book{
    String name;
    int pages;
    Book(String name,int pages){
        this.name=name;
        this.pages=pages;
    }
    String display(){
        return this.name+" ("+this.pages+") pages";
    }
}
class Library{
    String name;
    int year;
    Book[] books;
    Library(String name,int year,Book[] books)
    {
        this.name=name;
        this.year=year;
        this.books=books;
    }
    void libinfo(){
        System.out.println( this.name+" "+this.year);
        System.out.println("the books availiable here is ");
        for(Book book:this.books){
            System.out.println(book.display());
        }
    }

}

public class agggreation {
    static void main(String[] args) {
        Book b1=new Book("bharat matters",400);
        Book b2=new Book("geopolitics",367);
       Book[] bb={b1,b2};
    Library lib=new Library("stmarys",1999,bb);
    lib.libinfo();
    }
}
