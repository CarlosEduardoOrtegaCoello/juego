package mx.edu.utez.juegodelasuerte;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Random;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Random random = new Random();
        int numero = random.nextInt(12) + 1;

        String mensaje;

        if (numero >= 7) {
            mensaje = " ¡GANASTE! Número obtenido: " + numero;
        } else if (numero >= 3) {
            mensaje = " PERDISTE. Número obtenido: " + numero;
        } else {
            mensaje = " VUELVE A INTENTAR. Número obtenido: " + numero;
        }

        request.setAttribute("mensaje", mensaje);
        request.getRequestDispatcher("/resultado.jsp").forward(request, response);
    }
}