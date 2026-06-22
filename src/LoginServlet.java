package src;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import jakarta.servlet.http.HttpSession;
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
  @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response) 
    throws IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        boolean valid = true;

if(email == null || email.isEmpty())
{
    response.getWriter().println("Email cannot be empty");
    valid = false;
}

if(password == null || password.isEmpty())
{
    response.getWriter().println("Password cannot be empty");
    valid = false;
}
if(valid){
    try{
    Connection con = DriverManager.getConnection(
        "jdbc:postgresql://localhost:5432/silage_db",
        "postgres",
        "Dd@211007");
        PreparedStatement x = con.prepareStatement(
        "SELECT * FROM users WHERE email = ? AND password = ?");
        x.setString(1, email);
x.setString(2, password);
ResultSet result = x.executeQuery();
if(result.next())
{
    HttpSession session = request.getSession();

    session.setAttribute("userEmail", email);

    response.sendRedirect("QuotePageServlet");
}
else
{
    response.getWriter().println("Invalid email or password");
}

}
catch(SQLException e)
    {
        response.getWriter().println("Database Error");
    }}
}
}
