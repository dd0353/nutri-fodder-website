package src;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
@WebServlet("/QuoteServlet")
public class QuoteServlet extends HttpServlet {
    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response) 
    throws IOException  
    {
        String quantityString = request.getParameter("quantity");

double quantity;

if(quantityString.equals("custom"))
{
    quantity = Double.parseDouble(
        request.getParameter("custom_quantity"));
}
else
{
    quantity = Double.parseDouble(quantityString);
}
String distanceString = request.getParameter("distance");
String product_type = request.getParameter("product");
String delivery_place = request.getParameter("place");

double distance = Double.parseDouble(distanceString);
double transport_price = 0;
String vehicle = "";

if(quantity <= 3)
{
    vehicle = "1 * Pickup";
    transport_price = quantity * distance * 160;
}
else if(quantity <= 12)
{
    vehicle = "1 * DCM";
    transport_price = quantity * distance * 85;
}
else if(quantity <= 30)
{
    vehicle = "1 * Truck";
    transport_price = quantity * distance * 55;
}
else
{
    double remainingQuantity = quantity;

    int truckCount = 0;
    double truckQuantity = 0;
    double dcmQuantity = 0;
    double pickupQuantity = 0;

    while(remainingQuantity > 30)
    {
        truckCount++;
        truckQuantity += 30;
        remainingQuantity -= 30;
    }

    if(remainingQuantity <= 3)
    {
        pickupQuantity = remainingQuantity;
        vehicle = truckCount + " * Truck + 1 * Pickup";
    }
    else if(remainingQuantity <= 12)
    {
        dcmQuantity = remainingQuantity;
        vehicle = truckCount + " * Truck + 1 * DCM";
    }
    else
    {
        truckCount++;
        truckQuantity += remainingQuantity;
        vehicle = truckCount + " * Truck";
    }

    transport_price =
            (truckQuantity * distance * 55)
          + (dcmQuantity * distance * 85)
          + (pickupQuantity * distance * 160);
}

double pricePerKg = 7.3;

double silage_price =
        (quantity * 1000 * pricePerKg);
double total = silage_price + transport_price;

response.setContentType("text/html");

response.getWriter().println("<html>");
response.getWriter().println("<body style='background-color:#f4f7f2;font-family:Arial;'>");
response.getWriter().println(
"<div style='background-color:darkgreen;" +
"padding:20px;color:white;text-align:center;'>"

+

"<img src=\"logo.png\" width=\"140\"><br>"

+

"<h1 style='margin-top:10px;" +
"color:transparent;" +
"-webkit-text-stroke:2px white;'>"

+

"Nutri Fodder Enterprises"

+

"</h1>"

+

"</div>");

response.getWriter().println(
"<div style='width:800px;margin:auto;margin-top:50px;" +
"background-color:white;padding:40px;" +
"border:4px solid darkgreen;border-radius:25px;" +
"box-shadow:0px 0px 15px lightgray;'>");

response.getWriter().println(
"<h1 style='color:darkgreen;text-align:center;'>Quotation Summary</h1>");

response.getWriter().println("<hr>");

response.getWriter().println("<p><b>Product Type:</b> " + product_type + "</p>");

response.getWriter().println("<p><b>Delivery Location:</b> " + delivery_place + "</p>");

response.getWriter().println("<p><b>Distance From Plant:</b> " + distance + " km</p>");

response.getWriter().println("<p><b>Vehicle Required:</b> " + vehicle + "</p>");

response.getWriter().println("<p><b>Silage Cost:</b> ₹" + silage_price + "</p>");

response.getWriter().println("<p><b>Transportation Cost:</b> ₹" + transport_price + "</p>");

response.getWriter().println(

"<div style='background-color:darkgreen;" +
"color:white;" +
"padding:20px;" +
"border-radius:15px;" +
"text-align:center;" +
"font-size:30px;" +
"font-weight:bold;'>"

+

"Total Estimate: ₹" + total

+

"</div>");

String phoneNumber = "918920887494"; 

String message =
"Hello, I am interested in Nutri Fodder Enterprises.\n\n" +

"Product Type: " + product_type + "\n" +

"Vehicle Required: " + vehicle + "\n" +

"Quantity Required: " + quantity + " Ton\n" +

"Delivery Location: " + delivery_place + "\n" +

"Total Estimate: ₹" + total;
String whatsappURL =
"https://wa.me/" + phoneNumber +
"?text=" + URLEncoder.encode(message, "UTF-8");
response.getWriter().println(
"<br><a href='" + whatsappURL + "'>" +
"<button style='background-color:#25D366;" +
"color:white;" +
"padding:15px 30px;" +
"border:none;" +
"border-radius:12px;" +
"font-size:18px;" +
"cursor:pointer;'>" +
"Contact Us on WhatsApp" +
"</button></a>");
response.getWriter().println("<br><br>");

response.getWriter().println(
"<a href='quote.html'>" +

"<button style='background-color:darkgreen;" +
"color:white;" +
"padding:15px 30px;" +
"border:none;" +
"border-radius:12px;'>"

+

"Create Another Quote"

+

"</button></a>");
response.getWriter().println("<br><br>");


response.getWriter().println("</div>");
response.getWriter().println(
"<footer style='margin-top:80px;" +
"background:linear-gradient(to right,#0b5d1e,#0f7a28);" +
"color:white;" +
"text-align:center;" +
"padding:45px 30px;" +
"border-top:5px solid #d4af37;'>"

+

"<h2 style='font-size:36px;letter-spacing:2px;'>"

+

"Nutri Fodder Enterprises"

+

"</h2>"

+

"<p style='font-size:18px;color:#d8ffd8;font-style:italic;'>"

+

"Premium Quality Silage Solutions"

+

"</p>"

+

"<hr style='width:60%;margin:25px auto;'>"

+

"<p>📍 Uttar Pradesh, India</p>"

+

"<p>📞 +91 8920887494</p>"

+

"<p>✉ nutrifodderenterprises@gmail.com</p>"

+

"<br>"

+

"<p style='color:#d8ffd8;font-size:14px;'>"

+

"© 2026 Nutri Fodder Enterprises. All Rights Reserved."

+

"</p>"

+

"</footer>");
response.getWriter().println("</body>");
response.getWriter().println("</html>");
    }}
