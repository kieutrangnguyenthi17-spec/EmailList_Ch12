package murach.email;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import murach.business.User;
import murach.data.UserDB;

public class EmailListServlet extends HttpServlet  {

    @Override
    protected void doPost(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String url = "/index.jsp";

        // get current action 
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  
        }
        
        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/index.jsp";    // the "join" page
        }
        else if (action.equals("add")) {                
            // get parameters from the request
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            // store data in User object and save User object in db
            User user = new User(firstName, lastName, email);

            String message;
            if (UserDB.emailExists(user.getEmail())){
                message = "This email address already exists.<br>" +
                          "Please enter another email address.";
                url = "/thanks.jsp";   
            }
            else {
                message = "";
                url = "/thanks.jsp";
                UserDB.insert(user);
            }
            request.setAttribute("user", user);
            request.setAttribute("message", message);

            ArrayList<User> users = UserDB.selectUsers();
            request.setAttribute("users", users);
        }
        // forward request and response objects to specified URL - Đi từ trang này sang trang khác vẫn giữ nguyên nội dung = RequestDispatcher
        getServletContext()
            .getRequestDispatcher(url)
            .forward(request, response);
    }       
    @Override
        protected void doGet(HttpServletRequest request,
                            HttpServletResponse response)
                            throws ServletException, IOException {
            doPost(request, response);
        }
}