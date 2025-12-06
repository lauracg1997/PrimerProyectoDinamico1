package es.studium.proyectodinamico;

import java.io.IOException;
import java.util.ArrayList;

// IMPORTS CAMBIADOS A JAKARTA PARA TOMCAT 10
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ServletPractica extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        String cantidadStr = request.getParameter("cantidad");
        int cantidad = 0;

        try
        {
            cantidad = Integer.parseInt(cantidadStr);
        }
        catch (NumberFormatException e)
        {
            cantidad = 0;
        }

        ArrayList<String> desglose = Modelo.desglosar(cantidad);

        request.setAttribute("desglose", desglose);
        request.setAttribute("cantidad", cantidad);

        RequestDispatcher rd = request.getRequestDispatcher("resultado.jsp");
        rd.forward(request, response);
    }
}

