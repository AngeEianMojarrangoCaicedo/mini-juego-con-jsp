<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Reto Final JSP</title>
</head>
<body>

<%
    // Obtener parámetros
    String paso = request.getParameter("paso");
    String nParam = request.getParameter("n");
    String[] valoresParam = request.getParameterValues("valores");

    // ===========================
    // PASO 1: Pedir la cantidad N
    // ===========================
    if (paso == null) {
%>

        <h2>Ingrese la cantidad de valores (N)</h2>

        <form method="post">
            <input type="hidden" name="paso" value="2">
            N: <input type="number" name="n" min="1" required>
            <br><br>

            <button type="submit">Continuar</button>
        </form>

<%
    // ===========================================
    // PASO 2: Pedir los N valores individualmente
    // ===========================================
    } else if (paso.equals("2") && valoresParam == null) {

        int n = Integer.parseInt(nParam);
%>

        <h2>Ingrese los <%= n %> valores</h2>

        <form method="post">
            <input type="hidden" name="paso" value="3">
            <input type="hidden" name="n" value="<%= n %>">

            <% for (int i = 0; i < n; i++) { %>
                Valor <%= (i + 1) %>:
                <input type="number" name="valores" step="any" required>
                <br><br>
            <% } %>

            <button type="submit">Procesar valores</button>
        </form>

<%
    // ====================================
    // PASO 3: Procesar los valores ingresados
    // ====================================
    } else if (paso.equals("3") && valoresParam != null) {

        int n = valoresParam.length;

        double max = Double.parseDouble(valoresParam[0]);
        double min = Double.parseDouble(valoresParam[0]);
        double suma = 0;
        int mayores50 = 0;

        for (int i = 0; i < n; i++) {
            double v = Double.parseDouble(valoresParam[i]);

            if (v > max) max = v;
            if (v < min) min = v;

            suma += v;

            if (v > 50) mayores50++;
        }

        double promedio = suma / n;
%>

        <h2>Resultados del procesamiento</h2>

        <p><strong>Máximo:</strong> <%= max %></p>
        <p><strong>Mínimo:</strong> <%= min %></p>
        <p><strong>Promedio:</strong> <%= promedio %></p>
        <p><strong>Cantidad de valores > 50:</strong> <%= mayores50 %></p>
        
        <br>

        <form method="post">
            <button type="submit">Volver a iniciar</button>
