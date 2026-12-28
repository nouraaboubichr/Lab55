package services;

import dao.IDao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;
import java.util.function.Function;

public abstract class AbstractService<T> implements IDao<T> {
    private final Class<T> type;
    protected AbstractService(Class<T> type) { this.type = type; }

    protected <R> R transaction(Function<Session,R> action) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                R result = action.apply(session);
                tx.commit();
                return result;
            } catch (RuntimeException e) {
                if (tx.isActive()) tx.rollback();
                throw e;
            }
        }
    }

    private boolean write(java.util.function.Consumer<Session> action) {
        try {
            return transaction(s -> { action.accept(s); return true; });
        } catch (RuntimeException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override public boolean create(T o) { return write(s -> s.persist(o)); }
    @Override public boolean update(T o) { return write(s -> s.merge(o)); }
    @Override public boolean delete(T o) { return write(s -> s.remove(s.merge(o))); }
    @Override public T findById(int id) { return transaction(s -> s.get(type, id)); }
    @Override public List<T> findAll() {
        return transaction(s -> s.createQuery("from " + type.getSimpleName() + " order by id", type).list());
    }
}
