<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Demandes</title>

    <style>
        * {
            font-family: "UD Digi Kyokasho N-B", sans-serif;
        }

        body {
            background-color: #f8f9fa;
            margin: 0;
            padding: 20px;
        }

        .dashboard-container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .dashboard-title {
            color: #333;
            font-weight: 600;
            margin-bottom: 25px;
            text-align: center;
        }

        .stats-row {
            display: flex;
            gap: 20px;
            flex-wrap: wrap;
            margin-bottom: 30px;
        }

        .card-stat {
            flex: 1;
            min-width: 250px;
            background: white;
            border-radius: 8px;
            padding: 20px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            text-align: center;
            transition: 0.2s ease;
        }

        .card-stat:hover {
            transform: translateY(-3px);
        }

        .card-stat h6 {
            color: #495057;
            font-weight: 500;
            margin-bottom: 10px;
        }

        .stat-value {
            font-size: 26px;
            font-weight: 700;
            color: #0d6efd;
        }

        a {
            text-decoration: none;
            color: inherit;
        }

        .status-row {
            display: flex;
            flex-wrap: wrap;
            gap: 20px;
        }

        .status-link {
            flex: 1;
            min-width: 250px;
            text-decoration: none;
            color: inherit;
        }

        .status-card {
            background: #ffffff;
            border-left: 4px solid #0d6efd;
            padding: 15px 20px;
            border-radius: 6px;
            box-shadow: 0 1px 6px rgba(0,0,0,0.06);
            text-align: center;
            transition: 0.2s ease;
        }

        .status-card:hover {
            transform: translateY(-3px);
        }

        .status-card h6 {
            color: #495057;
            margin-bottom: 5px;
        }

        .status-card h3 {
            margin: 0;
            color: #333;
        }

        @media (max-width: 768px) {
            .stats-row, .status-row {
                flex-direction: column;
            }
        }
    </style>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/resultat.css">
</head>

<body>

<jsp:include page="../inc/nav.jsp" />

<div class="dashboard-container">

    <h1 class="dashboard-title">ETU003537 - DASHBOARD</h1>

    <!-- STATS TOP -->
    <div class="stats-row">

        <div class="card-stat">
            <h6>Chiffre d'Affaire</h6>
            <div class="stat-value">
                <a href="${pageContext.request.contextPath}/details/list">
                    ${ca != null ? ca : 0}
                </a>
            </div>
        </div>

        <div class="card-stat">
            <h6>Total Devis</h6>
            <div class="stat-value">
                <a href="${pageContext.request.contextPath}/devis/list">
                    ${devis != null ? devis : 0}
                </a>
            </div>
        </div>

        <div class="card-stat">
            <h6>Total Client</h6>
            <div class="stat-value">
                <a href="${pageContext.request.contextPath}/clients/list">
                    ${client != null ? client : 0}
                </a>
            </div>
        </div>

    </div>

    <!-- STATUS -->
    <div class="status-row">

        <c:forEach var="stat" items="${status}">

            <c:set var="value" value="0" />

            <c:forEach var="s" items="${stats}">
                <c:if test="${s.key == stat.nom}">
                    <c:set var="value" value="${s.value}" />
                </c:if>
            </c:forEach>

            <a class="status-link" href="${pageContext.request.contextPath}/stats/${stat.id}">
                <div class="status-card">
                    <h6>${stat.nom}</h6>
                    <h3>${value}</h3>
                </div>
            </a>

        </c:forEach>

    </div>

</div>

</body>
</html>