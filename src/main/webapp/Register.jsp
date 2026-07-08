<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>

body{

text-align: center;
 background-color:#b66964;
  padding: 110px; 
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

</style>

</head>
<body>

<form action="register" method="post">
<h2>Registration</h2>

<label>Name:</label>
<input type="text" name="name"><br><br>

<label>Email:</label>
<input type="text" name="email"><br><br>

<label>Phone No.:</label>
<input type="number" name="num"><br><br>

<label>Set Username:</label>
<input type="text" name="username"><br><br>

<label>Set Password:</label>
<input type="password" name="password"><br><br>



<input type="submit" value="Register">

</form>
</body>
</html>