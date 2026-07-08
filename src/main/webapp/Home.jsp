<%@ page import="java.sql.*, com.conn.JdbcConnection"%>
<%@ page session="true"%>
<!DOCTYPE html>
<html>
<head>
<title>Home</title>
<style>
table {
	width: 80%;
	margin: auto;
	border-collapse: collapse;
	margin-top: 50px;
}

th, td {
	padding: 10px;
	border: 1px solid black;
	text-align: center;
}

th {
	background-color: #4CAF50;
	color: white;
}

h2 {
	text-align: center;
}
</style>
</head>
<body>
	<h2>Student Details</h2>

	<table>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Mobile</th>
			<th>Username</th>
		</tr>
		<tr>
		<td></td>
		</tr>
	</table>
</body>
</html>
