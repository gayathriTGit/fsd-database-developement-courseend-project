package com.example.servlet;

import com.example.dao.BatchDAO;
import com.example.dao.BatchDAOImpl;
import com.example.model.Batch;
import com.example.model.Participant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/batches")
public class BatchServlet extends HttpServlet {

    private final BatchDAO batchDAO = new BatchDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {

            HttpSession session = req.getSession();
            String username = (String) session.getAttribute("username");
            if (username == null) {
                req.getRequestDispatcher("/index.jsp")
                        .forward(req, resp);
                return;
            }

            String action = req.getParameter("action");
            if ("delete".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                batchDAO.deleteBatch(id);
                resp.sendRedirect(req.getContextPath() + "/batches");
                return;
            }
            else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Batch batch = batchDAO.getBatch(id);
                //System.out.println(id + ", " +  batch.getName() + ", " + batch.getDescription() + ", " + batch.getTime());
                req.setAttribute("batch",batch);
                req.getRequestDispatcher("/ZumbaAddBatch.jsp")
                        .forward(req, resp);
                return;
            }
            else if ("add".equals(action)) {
                req.getRequestDispatcher("/ZumbaAddBatch.jsp")
                        .forward(req, resp);
                return;
            }

            // default: list all batches
            List<Batch> batches = batchDAO.getAllBatches();
            req.setAttribute("listBatches", batches);
            req.getRequestDispatcher("/ZumbaListBatches.jsp")
                    .forward(req, resp);

        } catch (
                SQLException e) {
            throw new ServletException("Database error in ZumbaListBatches Servlet", e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String action = req.getParameter("action");
            String name = req.getParameter("name");
            String description = req.getParameter("description");
            String time = req.getParameter("time");
            //System.out.println(action + ", " + name + ", " + description + ", " + time);
            if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                //System.out.println(id + ", " + action + ", " + name + ", " + description + ", " + time);
                Batch batch = new Batch(id, name, description, time );
                batchDAO.updateBatch(batch);
            } else {
                // insert batch
                Batch batch = new Batch(name, description, time);
                batchDAO.addBatch(batch);
            }
            resp.sendRedirect(req.getContextPath() + "/batches");
        } catch (SQLException e) {
            throw new ServletException("Database error in Zumba batches Servlet", e);
        }

    }

}
