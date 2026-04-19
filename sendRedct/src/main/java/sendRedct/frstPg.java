package sendRedct;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/loginInpt")

public class frstPg extends HttpServlet
{

	public void service(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		String name=req.getParameter("user1");
		int num=Integer.parseInt(req.getParameter("user2"));
		
		
		if(name.equals("amritha") && num==4525)
		{
			
			res.sendRedirect("https://www.facebook.com/");
			
		}
		
		else 
		{
			res.sendRedirect("home.html");
		}
	}
}
