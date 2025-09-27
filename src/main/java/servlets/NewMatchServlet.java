package servlets;

import dto.PlayersDto;
import lombok.NoArgsConstructor;
import services.BaseConnectionService;
import services.OngoingMatchesService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

@NoArgsConstructor
@WebServlet("/new-match")
public class NewMatchServlet extends HttpServlet {

    private final BaseConnectionService baseConnectionService = new BaseConnectionService();
    private final OngoingMatchesService ongoingMatchesService = OngoingMatchesService.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        request.setAttribute("message","Введите имена игроков");
        request.getRequestDispatcher("/new-match.jsp").forward(request, response);
    }

    @Override
    protected void doPost (HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String playerOne = request.getParameter("playerOne");
        String playerTwo = request.getParameter("playerTwo");

        PlayersDto playersDto = baseConnectionService.createPlayers(playerOne,playerTwo);

        if (playersDto.getMessage().equals("Имена игроков одинаковы")){
            request.setAttribute("message",playersDto.getMessage());
            request.getRequestDispatcher("/new-match.jsp").forward(request, response);
        } else {
            UUID newUUID = ongoingMatchesService.generateNewMatch(playersDto);
            response.sendRedirect("/match-score?uuid="+newUUID.toString());
        }
    }
}
