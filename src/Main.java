import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.time.LocalDate.*;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();


        Author author1 = new Author(1, "John Doe", of(2000,10,10));
        Author author2 = new Author(2, "Loaine", of(2000,10,10));
        Author author3 = new Author(3, "George", of(2000,10,10));
        Book book1 = new Book(1, "Chapeuzinho vermelho", author1);
        Book book2 = new Book(2, "Estrutura de dados", author2);
        Book book3 = new Book(3, "Ice and Fire", author3);

        library.authors.add(author1);
        library.authors.add(author2);
        library.authors.add(author3);
        library.books.add(book1);
        library.books.add(book2);
        library.books.add(book3);

        while (true) {
            System.out.println("Bem vindo a Biblioteca");
            System.out.print("1 - Livros disponiveis \n" +
                    "2 - Emprestimos Feitos \n" +
                    "3 - Sair \n" +
                    "Digite uma opção: ");
            Scanner scan = new Scanner(System.in);
            String response = scan.next();
            if (response.equals("1")) {
                System.out.println(library.availableBooks());
                System.out.print("Digite seu nome: ");
                String clientName = scan.next();
                System.out.print("Digite o id do livro que deseja: ");
                int id = scan.nextInt();
                library.newLoan(id, clientName);
            } else if (response.equals("3")) {
                break;
            } else if (response.equals("2")) {
                System.out.println("Lista de emprestimos");
                System.out.println(library.showLoans());
            } else {
                System.out.println("Marque uma opção valida");
            }

        }
    }
}