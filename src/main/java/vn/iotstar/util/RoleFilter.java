package vn.iotstar.util;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.User;

import java.io.IOException;

/**
 * Servlet Filter implementation class RoleFilter
 */
@WebFilter("/*")
public class RoleFilter extends HttpFilter implements Filter {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpFilter#HttpFilter()
	 */
	public RoleFilter() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		HttpSession session = req.getSession();

		String uri = req.getRequestURI();

		if (uri.contains("login") || uri.contains("css") || uri.contains("js") || uri.contains("images")) {
			chain.doFilter(request, response);
			return;
		}

		User user = (User) session.getAttribute("account");

		if (user == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		if (uri.startsWith(req.getContextPath() + "/admin") && user.getRoleid() != 3) {
			resp.sendRedirect(req.getContextPath() + "/user/home"); 
			return;
		}

		if (uri.startsWith(req.getContextPath() + "/manager") && user.getRoleid() != 2) {
			resp.sendRedirect(req.getContextPath() + "/user/home");
			return;
		}

		if (uri.startsWith(req.getContextPath() + "/user") && user.getRoleid() != 1) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}
		chain.doFilter(request, response);
	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
	}

}
