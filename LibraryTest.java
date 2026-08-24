/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.libraryapp.Book;
import com.mycompany.libraryapp.Library;
import com.mycompany.libraryapp.Loan;
import com.mycompany.libraryapp.Member;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



/**
 *
 * @author Ndala
 */
public class LibraryTest {

    @Test
    public void testAddItemIncreasesCount() {
        Library library = new Library(5, 5, 5);
        Book book = new Book("B100", "Test Book", "Test Author");
        
        library.addItem(book);
        
        assertNotNull(library.findItem("B100"));
    }

    @Test
    public void testFindItemReturnsNullWhenNotFound() {
        Library library = new Library(5, 5, 5);
        
        assertNull(library.findItem("DOESNOTEXIST"));
    }

    @Test
    public void testBorrowItemSucceeds() {
        Library library = new Library(5, 5, 5);
        library.addItem(new Book("B101", "Another Book", "Author"));
        Member member = new Member("M100", "Test Member");
        library.addMember(member);
        
        assertTrue(library.borrowItem("B101", member));
    }

    @Test
    public void testLoanIsOverdueWhenDaysExceedLoanPeriod() {
        Book book = new Book("B102", "Overdue Test", "Author");
        Member member = new Member("M101", "Member");
        Loan loan = new Loan(book, member);
        
        loan.setDaysBorrowed(30);
        
        assertTrue(loan.isOverdue());
    }
}