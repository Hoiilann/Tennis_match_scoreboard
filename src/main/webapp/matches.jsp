<%@ page isELIgnored="false" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tennis Scoreboard | Finished Matches</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/style.css">

    <script src="js/app.js"></script>
</head>

<body>
<header class="header">
    <section class="nav-header">
        <div class="brand">
            <div class="nav-toggle">
                <img src="images/menu.png" alt="Logo" class="logo">
            </div>
            <span class="logo-text">TennisScoreboard</span>
        </div>
        <div>
            <nav class="nav-links">
                <a class="nav-link" href="http://localhost:8082/menu">Home</a>
                <a class="nav-link" href="http://localhost:8082/matches">Matches</a>
            </nav>
        </div>
    </section>
</header>
<main>
    <div class="container">
        <h1>Matches</h1>
        <div class="input-container">
            <form method="get" action="http://localhost:8082//matches">
            <input class="input-filter" placeholder="Filter by name" type="text" name="filter_by_player_name" />
            <div>
                <a>
                     <button class="btn-filter">Reset Filter</button>
                </a>
            </div>
            </form>
        </div>

        <table class="table-matches">
            <tr>
                <th>Player One</th>
                <th>Player Two</th>
                <th>Winner</th>
            </tr>
            <tr>
            <c:if test="${matches.size() > 0}">
                 <td>${matches[0].playerOne.name}</td>
                 <td>${matches[0].playerTwo.name}</td>
                 <td><span class="winner-name-td">${matches[0].winner.name}</span></td>
            </c:if>
            <c:if test="${matches.size() == 0}">
                 <td></td>
                 <td></td>
                 <td><span class="winner-name-td"></span></td>
            </c:if>
            </tr>
            <tr>
            <c:if test="${matches.size() > 1}">
                <td>${matches[1].playerOne.name}</td>
                <td>${matches[1].playerTwo.name}</td>
                <td><span class="winner-name-td">${matches[1].winner.name}</span></td>
            </c:if>
            <c:if test="${matches.size() <=1}">
                 <td></td>
                 <td></td>
                 <td><span class="winner-name-td"></span></td>
            </c:if>
            </tr>
            <tr>
            <c:if test="${matches.size() > 2}">
                 <td>${matches[2].playerOne.name}</td>
                 <td>${matches[2].playerTwo.name}</td>
                 <td><span class="winner-name-td">${matches[2].winner.name}</span></td>
            </c:if>
            <c:if test="${matches.size() <= 2}">
                 <td></td>
                 <td></td>
                 <td><span class="winner-name-td"></span></td>
            </c:if>
            </tr>
            <tr>
            <c:if test="${matches.size() > 3}">
                 <td>${matches[3].playerOne.name}</td>
                 <td>${matches[3].playerTwo.name}</td>
                 <td><span class="winner-name-td">${matches[3].winner.name}</span></td>
            </c:if>
            <c:if test="${matches.size() <= 3}">
                  <td></td>
                  <td></td>
                  <td><span class="winner-name-td"></span></td>
            </c:if>
            </tr>
            <tr>
            <c:if test="${matches.size() > 4}">
                   <td>${matches[4].playerOne.name}</td>
                   <td>${matches[4].playerTwo.name}</td>
                   <td><span class="winner-name-td">${matches[4].winner.name}</span></td>
            </c:if>
            <c:if test="${matches.size() <= 4}">
                   <td></td>
                   <td></td>
                   <td><span class="winner-name-td"></span></td>
            </c:if>
            </tr>
        </table>

        <div class="pagination">
            <a class="prev" href="http://localhost:8082/matches?page=${page-1}"> < </a>
            <a class="num-page current" href="http://localhost:8082/matches?page=${page}">${page}</a>
            <a class="num-page" href="http://localhost:8082/matches?page=${page+1}">${page+1}</a>
            <a class="num-page" href="http://localhost:8082/matches?page=${page+2}">${page+2}</a>
            <a class="next" href="http://localhost:8082/matches?page=${page+1}"> > </a>
        </div>
    </div>
</main>
<footer>
    <div class="footer">
        <p>&copy; Tennis Scoreboard, project from <a href="https://zhukovsd.github.io/java-backend-learning-course/">zhukovsd/java-backend-learning-course</a>
            roadmap.</p>
    </div>
</footer>
</body>
</html>