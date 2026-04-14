package dasturlash.uz.service;

import dasturlash.uz.container.ComponentContainer;
import dasturlash.uz.dto.Book;
import dasturlash.uz.dto.Category;
import dasturlash.uz.dto.Profile;
import dasturlash.uz.dto.StudentBook;
import dasturlash.uz.enums.StudentBookStatus;
import dasturlash.uz.repository.BookRepository;
import dasturlash.uz.repository.StudentBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentBookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentBookRepository studentBookRepository;

    public void takeBook(Integer bId) {
        Book book = bookRepository.getById(bId);
        if (book == null) {
            System.out.println("Mazgi. Book not exists");
            return;
        }

        Integer profileId = ComponentContainer.currentProfile.getId();
        List<StudentBook> studentBookList = studentBookRepository.studentBookOnHand(profileId, StudentBookStatus.TAKEN);
        if (studentBookList.size() >= 5) {
            System.out.println("You can take only 5 books");
            return;
        }

        Profile student = ComponentContainer.currentProfile;

        StudentBook studentBook = new StudentBook();
        studentBook.setBook(book);
        studentBook.setStudent(student);
        studentBook.setCreatedDate(LocalDateTime.now());
        studentBook.setStatus(StudentBookStatus.TAKEN);
        studentBook.setDeadlineDate(LocalDate.now().plusDays(book.getAvailableDay()));

        int result = studentBookRepository.save(studentBook);
        if (result == 1) {
            System.out.println("Book taken");
        } else {
            System.out.println("Error bo'ldi.");
        }
    }

    public void booksOnHandByStudentId() {
        List<StudentBook> studentBookList =
                studentBookRepository.studentBookOnHand(ComponentContainer.currentProfile.getId(), StudentBookStatus.TAKEN);

        for (StudentBook st : studentBookList) {
            String title = st.getBook().getTitle();
            String author = st.getBook().getAuthor();
            Integer availableDay = st.getBook().getAvailableDay();
            String categoryName = st.getBook().getCategory().getName();
            LocalDateTime takenDate = st.getCreatedDate();
            LocalDateTime deadLine = takenDate.plusDays(availableDay);

            String str = String.format("%s, %s, %s, %s, %s - %s",
                    st.getBook().getId(), title, author, categoryName, takenDate, deadLine);
            System.out.println(str);
        }
    }

    public void returnBook(Integer bId) {
        Integer sId = ComponentContainer.currentProfile.getId();
        int effectedRow = studentBookRepository.returnBook(sId, bId);
        if (effectedRow != 0) {
            System.out.println("Book returned");
        } else {
            System.out.println("Error ...");
        }
    }

    public void takenBookHistory() {
        List<StudentBook> studentBookList =
                studentBookRepository.studentBookOnHand(ComponentContainer.currentProfile.getId(), null);

        for (StudentBook st : studentBookList) {
            String title = st.getBook().getTitle();
            String author = st.getBook().getAuthor();
            String categoryName = st.getBook().getCategory().getName();

            String str = String.format("%s, %s, %s, %s, %s - %s",
                    st.getBook().getId(), title, author, categoryName, st.getCreatedDate(), st.getReturnedDate());
            System.out.println(str);
        }
    }

    public void booksOnHand() {
        List<StudentBook> studentBookList = studentBookRepository.booksOnHand();
        for (StudentBook st : studentBookList) {
            Book book = st.getBook();
            Profile student = st.getStudent();
            String categoryName = book.getCategory().getName();

            String str = String.format("%s, %s, %s, %s, %s - %s, %s, %s, %s",
                    book.getId(), book.getTitle(), book.getAuthor(),
                    categoryName, st.getCreatedDate(), st.getDeadlineDate(),
                    student.getName(), student.getSurname(), student.getPhone());
            System.out.println(str);
        }
    }

    public void bookHistory(Integer bookId) {
        List<StudentBook> studentBookList = studentBookRepository.bookHistory(bookId);
        for (StudentBook st : studentBookList) {
            Profile student = st.getStudent();

            String str = String.format("%s - %s, %s, %s, %s ",
                    st.getCreatedDate(), st.getReturnedDate(),
                    student.getName(), student.getSurname(), student.getPhone());
            System.out.println(str);
        }
    }

    public void bestBooks() {
        List<Object[]> resultList = studentBookRepository.bestBooks();
        for (Object[] item : resultList) {
            Book book = (Book) item[0];
            Long takenCount = (Long) item[1];
            Category category = book.getCategory();

            String str = String.format("%d %s, %s, %s, %s",
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    category.getName(),
                    takenCount);
            System.out.println(str);
        }
    }
}