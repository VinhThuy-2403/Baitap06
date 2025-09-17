package vn.iotstar.dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> findAll() {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			TypedQuery<Category> query = enma.createNamedQuery("Category.findAll", Category.class);
			return query.getResultList();
		} finally {
			enma.close();
		}
	}

	@Override
	public void create(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			enma.persist(category);
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			trans.rollback();
		} finally {
			enma.close();
		}
	}

	@Override
	public void update(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			enma.merge(category); 
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			trans.rollback();
		} finally {
			enma.close();
		}

	}

	@Override
	public void delete(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			Category cate = enma.find(Category.class, id);
			if (cate != null) {
				enma.remove(cate); 
			}
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			trans.rollback();
		} finally {
			enma.close();
		}

	}

	@Override
	public Category findById(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			return enma.find(Category.class, id);
		} finally {
			enma.close();
		}
	}

	@Override
	public List<Category> findByUserId(int userId) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			User user = enma.find(User.class, userId);
			if (user != null) {
				return user.getCategories();
			}
			return null;
		} finally {
			enma.close();
		}
	}

}
