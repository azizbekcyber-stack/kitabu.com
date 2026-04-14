package dasturlash.uz.repository;

import dasturlash.uz.dto.Category;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public Category getByName(String name) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Category where lower(name) = lower(:name)", Category.class)
                    .setParameter("name", name)
                    .uniqueResult();
        }
    }

    public int save(Category category) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(category);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<Category> getAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Category where visible = true order by id", Category.class)
                    .list();
        }
    }

    public int deleteById(Integer id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Category category = session.get(Category.class, id);
            if (category == null) {
                return 0;
            }
            category.setVisible(false);
            session.merge(category);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public Category getById(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Category.class, id);
        }
    }

    public Category get(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Category where id = :id and visible = true", Category.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }
}