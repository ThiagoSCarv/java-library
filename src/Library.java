import java.util.ArrayList;
import java.util.List;

public class Library {
    public List<Book> books = new ArrayList<>();
    public List<Author> authors = new ArrayList<>();
    public List<Loan> loans = new ArrayList<>();

    public StringBuilder availableBooks() {
        StringBuilder Books = new StringBuilder();
        for (Book book: books) {
            if (book.getAvailable()){
                Books.append(book.showInfo());
                System.out.println("--------------------------------------");
            }
        }
        return Books;
    }

    public StringBuilder showLoans() {
        StringBuilder Loans = new StringBuilder();
        for (Loan loan: loans) {
            Loans.append(loan.showLoan());
            System.out.println("--------------------------------------");
        }
        return Loans;
    }

    public Boolean newLoan(int id, String client) {
        if (id > books.size()) {
            return false;
        };
        Book bookLoan = null;
        int idLoan = loans.size() + 1;
        for (Book book: books) {
            if (book.getId().equals(id)) {
                bookLoan = book;
            }
        }

       try {
           if (!bookLoan.getAvailable()) {
               System.out.println("--------------------------------------");
               System.out.println("Livro já emprestado!");
               System.out.println("--------------------------------------");
               return false;
           }
           Loan loan = new Loan(idLoan, bookLoan, client);

           loans.add(loan);

           bookLoan.setAvailable(false);

           System.out.println("--------------------------------------");
           System.out.println("Livro emprestado com sucesso");
           System.out.println("--------------------------------------");
       } catch (Exception error) {
           System.out.println(error);
       }

        return true;
    }
}
