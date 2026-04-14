package dasturlash.uz.repository;

import dasturlash.uz.dto.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public int save(Book book) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(book);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<Book> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                select b
                from Book b
                join fetch b.category
                where b.visible = true
                order by b.id
                """, Book.class)
                    .list();
        }
    }

    public List<Book> search(String query) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                select b
                from Book b
                join fetch b.category
                where b.visible = true
                and (
                    lower(b.title) like :q
                    or lower(b.author) like :q
                )
                order by b.id
                """, Book.class)
                    .setParameter("q", "%" + query.toLowerCase() + "%")
                    .list();
        }
    }

    public int delete(Integer bookId) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Book book = session.get(Book.class, bookId);
            if (book == null) {
                return 0;
            }
            book.setVisible(false);
            session.merge(book);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public Book getById(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                select b
                from Book b
                join fetch b.category
                where b.id = :id
                """, Book.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }
    public List<Book> getAllByCategoryId(Integer categoryId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                select b
                from Book b
                join fetch b.category
                where b.visible = true and b.category.id = :categoryId
                order by b.id
                """, Book.class)
                    .setParameter("categoryId", categoryId)
                    .list();
        }
    }

    public Book get(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                select b
                from Book b
                join fetch b.category
                where b.id = :id and b.visible = true
                """, Book.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }
}