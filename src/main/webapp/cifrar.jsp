<%@page import="util.CifradoCesar"%>
<%
    String mensajeOrigen=request.getParameter("txtNombre");
    
    String mensajeCifrado= CifradoCesar.cifrar(mensajeOrigen);    
    String mensajeDescifrado= CifradoCesar.descifrar(mensajeCifrado);    
    
    out.print("Mensaje Origen:" + mensajeOrigen +"<br/>");
    out.print("Mensaje Cifrado:" + mensajeCifrado +"<br/>");
    out.print("Mensaje Descifrado:" + mensajeDescifrado +"<br/>");

%>