package dasturlash.uz.repository;

import dasturlash.uz.dto.Profile;
import dasturlash.uz.enums.ProfileRole;
import dasturlash.uz.enums.ProfileStatus;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class ProfileRepository {

    @Autowired
    private SessionFactory sessionFactory;

    public Profile getByLogin(String login) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                            "from Profile where login = :login", Profile.class)
                    .setParameter("login", login)
                    .uniqueResult();
        }
    }

    public int create(Profile profile) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(profile);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public List<Profile> getAll(ProfileRole... roles) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    from Profile p
                    where p.role in (:roles)
                    order by p.createdDate
                    """, Profile.class)
                    .setParameterList("roles", Arrays.asList(roles))
                    .list();
        }
    }

    public List<Profile> search(String query, ProfileRole... roles) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("""
                    from Profile p
                    where p.role in (:roles)
                    and (
                        lower(p.name) like :q
                        or lower(p.surname) like :q
                        or lower(p.login) like :q
                        or lower(p.phone) like :q
                    )
                    order by p.createdDate
                    """, Profile.class)
                    .setParameterList("roles", Arrays.asList(roles))
                    .setParameter("q", "%" + query.toLowerCase() + "%")
                    .list();
        }
    }

    public Profile getById(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Profile.class, id);
        }
    }

    public int updateStatus(Integer id, ProfileStatus status) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Profile profile = session.get(Profile.class, id);
            if (profile == null) {
                return 0;
            }
            profile.setStatus(status);
            session.merge(profile);
            tx.commit();
            return 1;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException(e);
        }
    }

    public Profile get(Integer id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Profile.class, id);
        }
    }
}