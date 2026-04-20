package servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import db.dbHandler;

@WebServlet("/adduser2")
public class adduser2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
    /*   
    //생성자 순서 1  (생략가능)
    public adduser2() {
        System.out.println("생성자");
    }

	// init  순서 2  초기화  (생략가능)
	public void init(ServletConfig config) throws ServletException {
		System.out.println("init() 실행");
	}

	// destroy  순서 6   클래스의 인스턴스 소멸될떄:생략
	public void destroy() {
		System.out.println("destroy() 실행");
	}

	// service  순서 3  doget/dopost 판단
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("service() 실행");
	}
*/
	// doget  순서 4
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("dodget() 실행");
		String userid   = request.getParameter("userid");
		String username = request.getParameter("username");
		String email    = request.getParameter("email");
		
		dbHandler db = new dbHandler();
	 	try {
			db.addUser(userid, username, email);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	 	
	 	response.sendRedirect("/PrjJsp02/"); 
	 	
	 	/*
		//console 출력
		System.out.println(userid);
		
		// html 출력
		// application/xml(.xml), application/json(.json), plaint/text(.txt)
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.write(userid);
		out.close();
		*/
	 	
	 	
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	// doPost  순서 4
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("doPost() 실행");
		
		doGet(request, response);
	}

}
