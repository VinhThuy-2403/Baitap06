package vn.iotstar.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.entity.User;

public class UserDaoImpl implements UserDao {

	@Override
	public User get(String username) {
		// TODO Auto-generated method stub
		EntityManager enma = JPAConfig.getEntityManager(); 
		try {
			return enma.createQuery("SELECT u FROM User u WHERE u.userName=:username", User.class)
					.setParameter("username", username).getSingleResult();
		}
		catch (NoResultException e) {
			return null;
		}
		finally {
			enma.close();
		}
	}

	@Override
	public void insert(User user) {
		EntityManager enma = JPAConfig.getEntityManager();
        EntityTransaction trans = enma.getTransaction();
        try {
            trans.begin();
            enma.persist(user);  
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) trans.rollback();
            throw e;
        } finally {
            enma.close();
        }
		
	}

	@Override
	public void update(User user) {
		EntityManager enma = JPAConfig.getEntityManager();
        EntityTransaction trans = enma.getTransaction();
        try {
            trans.begin();
            enma.merge(user);     // merge để cập nhật entity detached
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) trans.rollback();
            throw e;
        } finally {
            enma.close();
        }
	}

	@Override
	public List<User> findAll() {
		EntityManager enma = JPAConfig.getEntityManager();
        try {
            return enma.createQuery("SELECT u FROM User u ORDER BY u.id DESC", User.class)
                       .getResultList();
        } finally {
            enma.close();
        }
	}

	@Override
	public void delete(int id) {
		EntityManager em = JPAConfig.getEntityManager();
	    var tx = em.getTransaction();
	    try {
	        tx.begin();
	        User managed = em.find(User.class, id);
	        if (managed != null) {
	            em.remove(managed);
	        }
	        tx.commit();
	    } catch (Exception e) {
	        if (tx.isActive()) tx.rollback();
	        throw e;
	    } finally {
	        em.close();
	    }
	}



	

}
