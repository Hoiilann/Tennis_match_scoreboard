package servlets;

import dto.MatchDto;
import dto.MatchInfoDto;
import lombok.NoArgsConstructor;
import services.BaseConnectionService;
import services.score.MatchScoreCalculationService;
import services.OngoingMatchesService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@NoArgsConstructor
@WebServlet("/match-score")
public class MatchScoreServlet extends HttpServlet {

    private String uuid;
    private final OngoingMatchesService ongoingMatchesService = OngoingMatchesService.getInstance();
    private final MatchScoreCalculationService matchScoreCalculationService = new MatchScoreCalculationService();
    private final BaseConnectionService baseConnectionService = new BaseConnectionService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        uuid = request.getParameter("uuid");
        List<MatchInfoDto> newMatchInfoDto = ongoingMatchesService.getMatchByUUID(UUID.fromString(uuid));

        if (newMatchInfoDto == null) {
            response.sendRedirect("/new-match");
        } else {
            request.setAttribute("matchInfo",newMatchInfoDto);
            request.setAttribute("uuid",uuid);
            request.getRequestDispatcher("/match-score.jsp").forward(request, response);
        }
    }

    protected void doPost (HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        uuid = request.getParameter("uuid");
        int playerWins = Integer.parseInt(request.getParameter("player"));

        List<MatchInfoDto> matchInfoDto = matchScoreCalculationService.calculateMatchScore(ongoingMatchesService.getMatchByUUID(UUID.fromString(uuid)),
                                                                                           playerWins);
        List <String> resultOfMatch = matchScoreCalculationService.defineWinner(matchInfoDto);

        request.setAttribute("matchInfo",matchInfoDto);
        request.setAttribute("uuid",uuid);
        if(resultOfMatch.isEmpty()){
            request.getRequestDispatcher("/match-score.jsp").forward(request, response);
        } else {
            ongoingMatchesService.deleteMatchByUUID(UUID.fromString(uuid));
            baseConnectionService.insertFinishedMatch(MatchDto.builder().playerOneId(matchInfoDto.get(0).getPlayer().getId())
                                                                        .playerTwoId(matchInfoDto.get(1).getPlayer().getId())
                                                                        .winnerId(matchInfoDto.get(playerWins).getPlayer().getId())
                                                                        .build());
            request.setAttribute("results",resultOfMatch);
            request.getRequestDispatcher("/match-score-end.jsp").forward(request, response);
        }
    }
}
