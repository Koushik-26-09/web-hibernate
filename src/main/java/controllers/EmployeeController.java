package controllers;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.EmployeeDAO;
import entities.EmployeeEntity;

/**
 * Servlet implementation class EmployeeController
 */
//@WebServlet("/EmployeeController")
public class EmployeeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EmployeeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd=request.getRequestDispatcher("allemp.jsp");
		try {
			EmployeeDAO dao=new EmployeeDAO();
			List<EmployeeEntity> l1=dao.findAllEmployees();
			request.setAttribute("list", l1);
			rd.forward(request, response);
		} catch (Exception e) {
			request.setAttribute("msg", e.getMessage());
			rd.forward(request, response);
		}
	}

}
