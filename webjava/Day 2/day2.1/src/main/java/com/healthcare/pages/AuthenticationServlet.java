package com.healthcare.pages;

import java.io.IOException;
import java.io.PrintWriter;

import com.healthcare.dao.UserDao;
import com.healthcare.dao.UserDaoImpl;
import com.healthcare.entities.User;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AuthenticationServlet
 */
@WebServlet(value = "/login", loadOnStartup = 1)
public class AuthenticationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserDao userDao;

	/**
	 * @see Servlet#init()
	 */
	@Override
	public void init() throws ServletException {
		// 1. create dao instance
		try {
			userDao = new UserDaoImpl();
		} catch (Exception e) {
			/*
			 * Centralized exc handling in Servlets
			 * Instead of just catching the exception , re - throw it back to WC
			 * so that WC aborts the life  cycle , in case of init's failure 
			 * API - public ServletException(String mesg,Throwable rootCause)
			 */
			throw new ServletException("err in init of - "+getClass(), e);
		}
	}

	/**
	 * @see Servlet#destroy()
	 */
	@Override
	public void destroy() {
		try {
		// dao's clean up
		userDao.cleanUp();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("err in destroy "+getClass(), e);//OPTIONAL !!!!!			
		}
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		//1. set resp cont type
		response.setContentType("text/html");
		//2. Get PrintWriter to send text resp
		try(PrintWriter pw=response.getWriter()) {
			//3 Read request parameters
			String email=request.getParameter("em");
			String password=request.getParameter("pass");
			//4. invoke user dao's authenticate method
			User user = userDao.authenticateUser(email, password);
			//5. check for auth status
			if(user == null) {
				//failed login
				pw.print("<h5> Invalid Email or Password , Please <a href='login.html'>Retry</a></h5>");
			} else {
				//successful login -> render user details
				pw.print("<h5> Login Successful </h5>");
				pw.print("<h5> User Details "+user+"</h5>");
			}
			
		} catch (Exception e) {
			// re throw the exc to WC
			throw new ServletException("err in servicing "+getClass(), e);
		}
	
	}

}
