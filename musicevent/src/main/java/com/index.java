package com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class index
 */
@WebServlet("/index")
public class index extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public index() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		String name = request.getParameter("name");
		System.out.println(name);
		String e = request.getParameter("email");
		System.out.println(e);
		String a = request.getParameter("amt");
		System.out.println(a);
		String q = request.getParameter("quantity");
		System.out.println(q);
		PreparedStatement ps;
		ResultSet rs;

		try {
			String query = "insert into music (name,email,amt,quantity) values(?,?,?,?)";
			ps=connection.getConnection().prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, e);
			ps.setString(3, a);
			ps.setString(4, q);
			
			if(ps.executeUpdate()>0) {
				response.sendRedirect("new1.html?msg=new1");
				RequestDispatcher rd =request.getRequestDispatcher("new1.html");
				rd.include(request,response);
			}
			
		}catch(Exception ex) {
			System.out.println(ex);
		}
	}

}
