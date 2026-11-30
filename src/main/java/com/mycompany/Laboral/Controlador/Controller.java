
package com.mycompany.Laboral.Controlador;

import com.mycompany.Laboral.DAO.EmpleadoDAO;
import com.mycompany.Laboral.DBUtils.DBUtils;
import com.mycompany.Laboral.Modelo.Empleado;
import com.mycompany.Laboral.Exceptions.DatosNoCorrectosException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;


@WebServlet("/controlador")

public class Controller extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        //Recogemos la acción que llega desde el JSP.
        String accion = req.getParameter("accion");

        if (accion == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "No se ha indicado ninguna acción");
            return;
        }

        String vista = null;

        try {

            try (Connection conn = DBUtils.getConnection()) {

                EmpleadoDAO dao = new EmpleadoDAO(conn);

                switch (accion) {

                    case "listar":

                        // Obtenemos todos los empleados .
                        List<Empleado> empleados = dao.obtenerTodosLosEmpleados();

                        // Guardamos la lista
                        req.setAttribute("empleados", empleados);

                        // Indicamos qué JSP mostrará los resultados.
                        vista = "/listarEmpleados.jsp";

                        break;


                    case "salario":

                        // Recogemos el DNI
                        String dni = req.getParameter("dni");

                        // Obtenemos el salario
                        double sueldo = dao.obtenerSalarioPorDni(dni);

                        // Enviamos los datos a la vista.
                        req.setAttribute("dniBuscado", dni);
                        req.setAttribute("sueldoEncontrado", sueldo);

                        // Indicamos qué JSP mostrará el salario.
                        vista = "/mostrarSalario.jsp";

                        break;


                    case "buscar":

                        // Recogemos el criterio introducido por el usuario.
                        String criterio = req.getParameter("criterio");

                        // Buscamos los empleados que coincidan con el criterio
                        List<Empleado> resultados = dao.buscarEmpleadosPorCriterio(criterio);

                        // Enviamos los resultados a la vista.
                        req.setAttribute("empleados", resultados);
                        req.setAttribute("criterioBuscado", criterio);

                        // Indicamos qué JSP mostrará los resultados.
                        vista = "/resultadoBusquedaEmpleado.jsp";

                        break;

                    case "editar":

                        //Cogemos el DNI a editar
                        String dniEditar = req.getParameter("dni");

                        //Obtenemos el empleado a editar
                        Empleado empleadoEditar = dao.obtenerEmpleadoPorDNI(dniEditar);

                        //Enviamos el empleado a la vista
                        req.setAttribute("empleado", empleadoEditar);

                        //Redirigimos al formulario de edición
                        vista = "/formEditarEmpleado.jsp";

                        break;

                    case "actualizar":

                        //Recogemos los datos modificados del formulario
                        String dniAct = req.getParameter("dni");
                        String nombreAct = req.getParameter("nombre");
                        String sexoAct = req.getParameter("sexo");
                        int categoriaAct = Integer.parseInt(req.getParameter("categoria"));
                        int anyosAct = Integer.parseInt(req.getParameter("anyosTrabajados"));

                        //Creamos el objeto empleado actualizado
                        Empleado empModificado = new Empleado(categoriaAct, anyosAct, nombreAct, dniAct, sexoAct.charAt(0));

                        //Llamamos al método de modificación
                        dao.modificarEmpleado(empModificado);

                        //Redirigimos de vuelta al listado general para ver los cambios
                        resp.sendRedirect("controlador?accion=listar");

                        return;
                    default:

                        // Si la acción no coincide con ninguna opción devolvemos un error al navegador.
                        resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida");

                        return;


                }

                // enviamos la petición al JSP.
                req.getRequestDispatcher(vista).forward(req, resp);

            } catch (SQLException | DatosNoCorrectosException e) {

                throw new ServletException("Error al realizar la operación", e);
            }
        } catch (Exception e) {
            throw new ServletException("Error al procesar la solicitud", e);
        }
    }
}
