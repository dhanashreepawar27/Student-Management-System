<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
<style>

body{

text-align: center;
 background-color:#b66964;
  padding: 170px; 
}


form{
     background-color: white;
    padding: 50px;
    border-radius: 10px;  <%--border are curved --%>
      display: inline-block; <%--compact block -with center elements--%>

}


h2{
font-size: 32px;
font-style:italic;
}

label{
font-size: 18px;
}

input[type="submit"]{
 margin-top: 10px; <%--space from top --%>
   padding: 14px 30px; <%--space within box--%>
  background-color: #4CAF50;
   color: white;
   font-size:16px; 
     cursor: pointer;  <%--hand pointer--%>
}


a
{
font-size:18px;
}

</style>
</head>
<body>

<form action="/log" method="post">
<h2>LOGIN PAGE</h2>

<label> USERNAME:- </label>
<input type="text" name="username"><br><br>

<label> PASSWORD:- </label>
<input type="password" name="password"><br><br>


<input type="submit" value="Login"><br><br>

<a href="Register.jsp">Click here to regitser..!!</a>



</form>
</body>
</html>