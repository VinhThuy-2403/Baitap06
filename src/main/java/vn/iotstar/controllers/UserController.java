package vn.iotstar.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.User;
import vn.iotstar.services.UserService;
import vn.iotstar.services.UserServiceImpl;

import java.io.IOException;
import java.util.Date;
import java.util.List;

/**
 * Servlet implementation class UserController
 */
@WebServlet(urlPatterns = { "/admin/user", "/admin/user/add", "/admin/user/delete", "/admin/user/edit" })
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final UserService userService = new UserServiceImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UserController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		User sessionUser = (User) req.getSession().getAttribute("account");
		if (sessionUser == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		String uri = req.getRequestURI();

		if (uri.endsWith("/user/add")) {
			req.setAttribute("role", getRolePath(sessionUser));
			req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-form.jsp").forward(req, resp);
			return;
		}

		if (uri.endsWith("/user/edit")) {
			String idStr = req.getParameter("id");
			try {
				int id = Integer.parseInt(idStr);
				User editUser = userService.findAll().stream().filter(u -> u.getId() == id).findFirst().orElse(null);

				if (editUser == null) {
					resp.sendError(HttpServletResponse.SC_NOT_FOUND);
					return;
				}
				req.setAttribute("user", editUser); // để form bind sẵn dữ liệu
				req.setAttribute("role", getRolePath(sessionUser));
				req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-form.jsp").forward(req, resp);
				return;
			} catch (NumberFormatException e) {
				resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return;
			}
		}

		if (uri.contains("/user")) { // list tất cả user
			List<User> users = userService.findAll();
			req.setAttribute("users", users);
			req.setAttribute("role", getRolePath(sessionUser));
			req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-list.jsp").forward(req, resp);
			return;
		}
		resp.sendError(HttpServletResponse.SC_NOT_FOUND);
	}

	private String getRolePath(User user) {
		if (user.getRoleid() == 1)
			return "/user";
		if (user.getRoleid() == 2)
			return "/manager";
		return "/admin";
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		User sessionUser = (User) req.getSession().getAttribute("account");
		if (sessionUser == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		String uri = req.getRequestURI();

		// --- Handle Add User ---
		if (uri.endsWith("/user/add")) {
			String email = req.getParameter("email");
			String userName = req.getParameter("userName");
			String passWord = req.getParameter("passWord");
			String fullName = req.getParameter("fullName");
			String phone = req.getParameter("phone");
			String roleStr = req.getParameter("roleid");

			if (userName == null || userName.isBlank() || passWord == null || passWord.isBlank() || email == null
					|| email.isBlank()) {
				req.setAttribute("error", "Username, Password, Email là bắt buộc");
				req.setAttribute("role", getRolePath(sessionUser));
				req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-form.jsp").forward(req, resp);
				return;
			}

			Integer roleid = null;
			try {
				roleid = (roleStr == null || roleStr.isBlank()) ? null : Integer.parseInt(roleStr);
			} catch (NumberFormatException ignore) {
				roleid = null;
			}

			User u = new User();
			u.setEmail(email.trim());
			u.setUserName(userName.trim());
			u.setPassWord(passWord.trim()); 
			u.setFullName(fullName == null ? null : fullName.trim());
			u.setPhone(phone == null ? null : phone.trim());
			u.setRoleid(roleid);
			u.setCreatedDate(new Date());

			try {
				userService.insert(u);

				resp.sendRedirect(req.getContextPath() + getRolePath(sessionUser) + "/user");
			} catch (Exception ex) {
				ex.printStackTrace();
				req.setAttribute("error", "Thêm user thất bại: " + ex.getMessage());
				req.setAttribute("role", getRolePath(sessionUser));
				req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-form.jsp").forward(req, resp);
			}
			return;
		}

		// Delete
		if (uri.endsWith("/user/delete")) {
			String idStr = req.getParameter("id");
			try {
				int id = Integer.parseInt(idStr);
				if (sessionUser.getId() == id) {
				} else {
					userService.delete(id);
				}
			} catch (NumberFormatException ignore) {
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			resp.sendRedirect(req.getContextPath() + getRolePath(sessionUser) + "/user");
			return;
		}

		if (uri.endsWith("/user/edit")) {
			String idStr = req.getParameter("id");
			String email = req.getParameter("email");
			String userName = req.getParameter("userName");
			String passWord = req.getParameter("passWord");
			String fullName = req.getParameter("fullName");
			String phone = req.getParameter("phone");
			String roleStr = req.getParameter("roleid");

			try {
				int id = Integer.parseInt(idStr);

				Integer roleid = null;
				try {
					roleid = (roleStr == null || roleStr.isBlank()) ? null : Integer.parseInt(roleStr);
				} catch (NumberFormatException ignore) {
				}


				User u = new User();
				u.setId(id);
				u.setEmail(email == null ? null : email.trim());
				u.setUserName(userName == null ? null : userName.trim());
				u.setPassWord(passWord == null ? null : passWord.trim());
				u.setFullName(fullName == null ? null : fullName.trim());
				u.setPhone(phone == null ? null : phone.trim());
				u.setRoleid(roleid);

				userService.update(u);

				resp.sendRedirect(req.getContextPath() + getRolePath(sessionUser) + "/user");
				return;
			} catch (NumberFormatException e) {
				resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return;
			} catch (Exception ex) {
				ex.printStackTrace();
				req.setAttribute("error", "Cập nhật user thất bại: " + ex.getMessage());
				req.setAttribute("role", getRolePath(sessionUser));
				req.getRequestDispatcher("/views" + getRolePath(sessionUser) + "/user-form.jsp").forward(req, resp);
				return;
			}
		}

		// fallback
		doGet(req, resp);
	}
}
