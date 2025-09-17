package vn.iotstar.services;


import java.util.Date;
import java.util.List;

import vn.iotstar.dao.UserDao;
import vn.iotstar.dao.UserDaoImpl;
import vn.iotstar.entity.User;

public class UserServiceImpl implements UserService {

	private UserDao userDao = new UserDaoImpl();

	@Override
	public User login(String username, String password) {
		// TODO Auto-generated method stub
		User u = userDao.get(username);
		if (u != null && u.getPassWord().equals(password)) {
			return u;
		}
		return null;
	}

	@Override
	public User get(String username) {
		// TODO Auto-generated method stub
		return userDao.get(username);
	}

	@Override
	public List<User> findAll() {
		return userDao.findAll();
	}

	@Override
    public void insert(User user) {
        if (user == null) throw new IllegalArgumentException("User must not be null");
        if (user.getUserName() == null || user.getUserName().isBlank()
         || user.getPassWord() == null || user.getPassWord().isBlank()
         || user.getEmail()    == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Username, password, and email are required");
        }


        if (userDao.get(user.getUserName()) != null) {
            throw new IllegalStateException("Username already exists");
        }

        for (User u : userDao.findAll()) {
            if (u.getEmail() != null && u.getEmail().equalsIgnoreCase(user.getEmail())) {
                throw new IllegalStateException("Email already exists");
            }
        }

        if (user.getCreatedDate() == null) user.setCreatedDate(new Date());
        userDao.insert(user);
    }

	@Override
	public void delete(int id) {
		userDao.delete(id);
	}
	
	@Override
	public void update(User user)
	{
		if (user == null) {
	        throw new IllegalArgumentException("User must not be null");
	    }
	    if (user.getId() <= 0) {
	        throw new IllegalArgumentException("User id is required");
	    }
	    if (user.getUserName() == null || user.getUserName().isBlank()
	     || user.getPassWord() == null || user.getPassWord().isBlank()
	     || user.getEmail()    == null || user.getEmail().isBlank()) {
	        throw new IllegalArgumentException("Username, password, and email are required");
	    }

	    User uByUsername = userDao.get(user.getUserName());
	    if (uByUsername != null && uByUsername.getId() != user.getId()) {
	        throw new IllegalStateException("Username already exists");
	    }

	    for (User u : userDao.findAll()) {
	        if (u.getEmail() != null
	                && u.getEmail().equalsIgnoreCase(user.getEmail())
	                && u.getId() != user.getId()) {
	            throw new IllegalStateException("Email already exists");
	        }
	    }

	    userDao.update(user);
	}
	
}



