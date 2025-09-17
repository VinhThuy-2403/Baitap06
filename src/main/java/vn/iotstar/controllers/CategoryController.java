package vn.iotstar.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.CategoryServiceImpl;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Servlet implementation class CategoryController
 */
@WebServlet({ "/user/category", "/manager/category", "/admin/category", "/user/category/add", "/manager/category/add",
		"/admin/category/add", "/user/category/edit", "/manager/category/edit", "/admin/category/edit",
		"/user/category/delete", "/manager/category/delete", "/admin/category/delete" })
public class CategoryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CategoryService categoryService = new CategoryServiceImpl();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CategoryController() {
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

		if (uri.contains("category/add")) {
			req.setAttribute("role", getRolePath(user));
			req.getRequestDispatcher("/views" + getRolePath(user) + "/category-form.jsp").forward(req, resp);
		} else if (uri.contains("category/edit")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Category category = categoryService.findById(id);
			req.setAttribute("category", category);
			req.setAttribute("role", getRolePath(user));
			req.getRequestDispatcher("/views" + getRolePath(user) + "/category-form.jsp").forward(req, resp);
		} else if (uri.contains("category")) {
			List<Category> categories;
			if (user.getRoleid() == 1) {
				categories = categoryService.findByUserId(user.getId());
			} else {
				categories = categoryService.findAll();
			}
			req.setAttribute("categories", categories);
			req.setAttribute("role", getRolePath(user));
			req.getRequestDispatcher("/views" + getRolePath(user) + "/category-list.jsp").forward(req, resp);
		}
	}

	/**
	 * @throws IOException 
	 * @throws ServletException 
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		User user = (User) req.getSession().getAttribute("account");
		String uri = req.getRequestURI();

		if (uri.contains("category/add")) {
			String name = req.getParameter("name");
			String iconPath = handleFileUpload(req);
			Category category = new Category();
			category.setCateName(name);
			category.setIcon(iconPath);
			category.setUser(user);
			categoryService.create(category);
		} else if (uri.contains("category/edit")) {
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			Category category = categoryService.findById(id);
			category.setCateName(name);
			String iconPath = handleFileUpload(req);
			if (iconPath != null) {
				category.setIcon(iconPath);
			}
			categoryService.update(category);
		} else if (uri.contains("category/delete")) {
			int id = Integer.parseInt(req.getParameter("id"));
			categoryService.delete(id);
		}

		resp.sendRedirect(req.getContextPath() + getRolePath(user) + "/category");
	}

	private String handleFileUpload(HttpServletRequest req) throws ServletException, IOException {
		Part filePart = req.getPart("icon");
		String filePath = null;
		if (filePart != null && filePart.getSize() > 0) {
			String fileName = filePart.getSubmittedFileName();
			String uploadDir = getServletContext().getRealPath("/uploads");
			File uploadDirectory = new File(uploadDir);
			if (!uploadDirectory.exists()) {
				uploadDirectory.mkdir();
			}
			filePart.write(uploadDir + File.separator + fileName);
			filePath = "/uploads/" + fileName;
		}
		return filePath;
	}

	private String getRolePath(User user) {
		if (user.getRoleid() == 1)
			return "/user";
		if (user.getRoleid() == 2)
			return "/manager";
		return "/admin";
	}

}
