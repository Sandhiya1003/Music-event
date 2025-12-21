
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String name = request.getParameter("name");
	    String email = request.getParameter("email");
	    String ticketType = request.getParameter("amt");
	    int quantity = Integer.parseInt(request.getParameter("quantity"));
	      int totalAmt = Integer.parseInt(request.getParameter("total_amt"));

	    try {
	        String sql = "INSERT INTO music(name,email,ticket_type,quantity,total_amt) VALUES (?,?,?,?,?)";
	        PreparedStatement ps = connection.getConnection().prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, ticketType);
	        ps.setInt(4, quantity);
	        ps.setInt(5, totalAmt);

	        ps.executeUpdate();

	        response.sendRedirect("new1.html?msg=success");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}



}
