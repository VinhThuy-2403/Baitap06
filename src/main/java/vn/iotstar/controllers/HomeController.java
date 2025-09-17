package vn.iotstar.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.User;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.CategoryServiceImpl;

import java.io.IOException;

/**
 * Servlet implementation class HomeController
 */
@WebServlet({ "/user/home", "/manager/home", "/admin/home" })
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CategoryService categoryService = new CategoryServiceImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public HomeController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User user = (User) req.getSession().getAttribute("account");
		String uri = req.getRequestURI();

		if (uri.endsWith("/user/home")) {
			req.setAttribute("categories", categoryService.findByUserId(user.getId()));
			req.setAttribute("role", "/user"); // 
			req.getRequestDispatcher("/views/user/home.jsp").forward(req, resp);
		} else if (uri.endsWith("/manager/home")) {
			req.setAttribute("categories", categoryService.findAll());
			req.setAttribute("role", "/manager"); 
			req.getRequestDispatcher("/views/manager/home.jsp").forward(req, resp);
		} else if (uri.endsWith("/admin/home")) {
			req.setAttribute("categories", categoryService.findAll());
			req.setAttribute("role", "/admin"); 
			req.getRequestDispatcher("/views/admin/home.jsp").forward(req, resp);
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
