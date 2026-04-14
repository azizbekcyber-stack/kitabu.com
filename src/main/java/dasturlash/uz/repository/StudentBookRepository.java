package dasturlash.uz.repository;

import dasturlash.uz.dto.StudentBook;
import dasturlash.uz.enums.StudentBookStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class StudentBookRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public int save(StudentBook studentBook) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(studentBook);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<StudentBook> studentBookOnHand(Integer studentId, StudentBookStatus status) {
        try (Session session = sessionFactory.openSession()) {
            if (status == null) {
                return session.createQuery("""
                        from StudentBook sb
                        where sb.student.id = :studentId
                        order by sb.createdDate
                        """, StudentBook.class)
                        .setParameter("studentId", studentId)
                        .list();
            }

            return session.createQuery("""
                    from StudentBook sb
                    where sb.student.id = :studentId
                    and sb.status = :status
                    order by sb.createdDate
                    """, StudentBook.class)
                    .setParameter("studentId", studentId)
                    .setParameter("status", status)
                    .list();
        }
    }

    public StudentBook getStudentBook(Integer sId, Integer bId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    from StudentBook sb
                    where sb.student.id = :sId
                    and sb.book.id = :bId
                    and sb.status = :status
                    """, StudentBook.class)
                    .setParameter("sId", sId)
                    .setParameter("bId", bId)
                    .setParameter("status", StudentBookStatus.TAKEN)
                    .uniqueResult();
        }
    }

    public int returnBook(Integer sId, Integer bId) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();

            StudentBook sb = session.createQuery("""
                    from StudentBook sb
                    where sb.student.id = :sId
                    and sb.book.id = :bId
                    and sb.status = :status
                    """, StudentBook.class)
                    .setParameter("sId", sId)
                    .setParameter("bId", bId)
                    .setParameter("status", StudentBookStatus.TAKEN)
                    .uniqueResult();

            if (sb == null) {
                return 0;
            }

            sb.setStatus(StudentBookStatus.RETURNED);
            sb.setReturnedDate(LocalDateTime.now());
            session.merge(sb);

            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<StudentBook> booksOnHand() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    from StudentBook sb
                    where sb.status = :status
                    order by sb.createdDate
                    """, StudentBook.class)
                    .setParameter("status", StudentBookStatus.TAKEN)
                    .list();
        }
    }

    public List<StudentBook> bookHistory(Integer bId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    from StudentBook sb
                    where sb.book.id = :bId
                    order by sb.createdDate
                    """, StudentBook.class)
                    .setParameter("bId", bId)
                    .list();
        }
    }

    public List<Object[]> bestBooks() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    select sb.book, count(sb.id)
                    from StudentBook sb
                    group by sb.book
                    order by count(sb.id) desc
                    """, Object[].class)
                    .list();
        }
    }
}