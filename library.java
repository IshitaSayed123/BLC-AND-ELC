package blc_and_elc;
public class library {
int bookid;
String title;
String author;
int pages;
double price;
public void setDetails(int id, String t, String a, int p, int cost) {
	bookid=id;
	title=t;
	author=a;
	p=pages;
	price=cost;
}
	public void displayDetails() {
		System.out.println("Book Id:"+bookid);
		System.out.println("Book Id:"+author);
		System.out.println("Book Id:"+title);
		System.out.println("Book Id:"+pages);
		System.out.println("Book Id:"+price);
	}
}
