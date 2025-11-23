<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home Page</title>
<style type="text/css">
h1{
text-align: center;
}
#main-div{
display: flex;
flex-direction: column;
justify-content: center;
max-width: 200px;
text-align: center;
/* height: 100vh; */
padding-left: 40%;
}
#sub-div{
display: flex;
padding-left: 40%;
padding-top: 10px;
justify-content: space-between;
max-width: 200px;
}
</style>
</head>
<body>
<form action="customer_data" method="post">
<div id="main-div">
<h1>Login Page</h1>
<span>UserId</span>
<input type="text" name="userId" id="userId" placeholder="Enter User Id">
<span>Password</span>
<input type="password" name="Pass" id="Pass" placeholder="Enter Password">
</div>
<div id="sub-div">
<input type="submit" id="sub" name="sub" value="Submit">
<input type="reset" id="restart" name="restart" value="Reset">
</div>
</form>
</body>
</html>