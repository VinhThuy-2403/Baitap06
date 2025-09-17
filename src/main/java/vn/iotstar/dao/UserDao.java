package vn.iotstar.dao;

import java.util.List;

import vn.iotstar.entity.User;

public interface UserDao {
	User get(String username);
	void insert(User user);
	void update(User user);
	List<User> findAll();
	void delete(int id);
}
