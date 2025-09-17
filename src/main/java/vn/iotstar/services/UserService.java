package vn.iotstar.services;

import java.util.List;

import vn.iotstar.entity.User;

public interface UserService {
	User login(String username, String password);
	User get(String username);
	List<User> findAll();
	void insert(User user);
	void delete(int id);
	void update(User user);
}
