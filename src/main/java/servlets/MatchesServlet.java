package servlets;

import entities.Match;
import lombok.NoArgsConstructor;
import services.BaseConnectionService;
import utils.CommonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@NoArgsConstructor
@WebServlet("/matches")
public class MatchesServlet extends HttpServlet {

    private final BaseConnectionService baseConnectionService = new BaseConnectionService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        int page = CommonUtil.setPage(request.getParameter("page"));
        String filterByName = request.getParameter("filter_by_player_name");
        List<Match> matches;

        if (filterByName == null) {
            matches = baseConnectionService.getAllMatches(page);
        } else {
            matches = baseConnectionService.getAllMatchesByName(page,filterByName);
        }

        request.setAttribute("matches", matches);
        request.setAttribute("page",page);
        request.getRequestDispatcher("/matches.jsp").forward(request, response);
    }
}
