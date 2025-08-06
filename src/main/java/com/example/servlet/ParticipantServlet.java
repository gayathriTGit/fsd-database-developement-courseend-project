package com.example.servlet;

import com.example.dao.BatchDAO;
import com.example.dao.BatchDAOImpl;
import com.example.dao.ParticipantDAO;
import com.example.dao.ParticipantDOAImpl;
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

@WebServlet("/register")
public class ParticipantServlet extends HttpServlet {

    private final ParticipantDAO participantDAO = new ParticipantDOAImpl();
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
                participantDAO.deleteParticipant(id);
                resp.sendRedirect(req.getContextPath() + "/register");
                return;
            }
            else if ("edit".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                Participant participant = participantDAO.getParticipant(id);
                List<Batch> allBatches = batchDAO.getAllBatches();
                req.setAttribute("participant", participant);
                req.setAttribute("allBatches", allBatches);
                req.getRequestDispatcher("/ZumbaAddParticipant.jsp")
                        .forward(req, resp);
                return;
            }
            else if ("add".equals(action)) {
                List<Batch> allBatches = batchDAO.getAllBatches();
                req.setAttribute("allBatches", allBatches);
                req.getRequestDispatcher("/ZumbaAddParticipant.jsp")
                        .forward(req, resp);
                return;
            }

            // default: list all participants
            List<Participant> participants = participantDAO.getAllParticipants();
            req.setAttribute("listParticipants", participants);
            req.getRequestDispatcher("/ZumbaRegistration.jsp")
                    .forward(req, resp);

        } catch (
        SQLException e) {
            throw new ServletException("Database error in ZumbaRegistration Servlet", e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String action = req.getParameter("action");
            String fullname = req.getParameter("fullname");
            String address = req.getParameter("address");
            String cityState = req.getParameter("cityState");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String b  = req.getParameter("batch");
            int batchId = (b != null && !(b.equals(""))) ? Integer.parseInt(b) : 0;
            // System.out.println(action + ", " + fullname + ", " + address + ", " + cityState + ", " + email + ", " + phone + ", " + batchId);
            if ("update".equals(action)) {
                int id = Integer.parseInt(req.getParameter("id"));
                 //System.out.println(id + ", " + action + ", " + fullname + ", " + address + ", " + cityState + ", " + email + ", " + phone + ", " + batchId);
                Participant participant = new Participant(id, fullname, address, cityState, email, phone, batchId);
                participantDAO.updateParticipant(participant);
            } else {
                // insert participant
                Participant participant = new Participant(fullname, address, cityState, email, phone, batchId);
                participantDAO.addParticipant(participant);
            }
            resp.sendRedirect(req.getContextPath() + "/register");
        } catch (SQLException e) {
            throw new ServletException("Database error in Zumba registration Servlet", e);
        }
    }

}
