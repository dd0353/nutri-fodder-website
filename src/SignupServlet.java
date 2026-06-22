package src;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response) 
    throws IOException  
    {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String number= request.getParameter("number");
        String place = request.getParameter("place");
        String password = request.getParameter("password");
        boolean valid = true;
        if( number.length() != 10){
            response.getWriter().println("Number input is invalid");
            valid = false;
        }
        if(password.length() < 8 ){
            response.getWriter().println("The password needs to be atleast 8 characters");
            valid = false;
        }
        boolean hasCapital = false;
        boolean hasSpecial = false;
        for(int i=0; i<password.length();i++){
            char ch = password.charAt(i);
            if(Character.isUpperCase(ch)){
                hasCapital=true;
            }
            if(!Character.isLetterOrDigit(ch)){
                hasSpecial=true;
            }
        }
        if(!hasCapital){
            response.getWriter().println("The password requires a capital letter");
            valid = false;
        }
        if(!hasSpecial){
           response.getWriter().println("The password requires a special character");
           valid = false;
        }
         if(valid)
        {
            try
            {
                Connection con = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/silage_db",
                        "postgres",
                        "Dd@211007");
                        PreparedStatement x = con.prepareStatement(
                            "INSERT INTO users(name,email,number,place,password) VALUES (?,?,?,?,?)"
                        );
                        x.setString (1, name);
                        x.setString(2,email);
                        x.setString(3,number);
                        x.setString(4,place);
                        x.setString(5,password);

                        x.executeUpdate();
                        con.close();

                        response.sendRedirect("login.html");

                    }
           catch(SQLException e){
    response.getWriter().println("Database Error");
}
    }
}}