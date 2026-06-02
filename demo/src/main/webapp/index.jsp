<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="el">
<head>
    <meta charset="UTF-8">
    <title>University App</title>

    <style>

        *{
            margin:0;
            padding:0;
            box-sizing:border-box;
            font-family:'Segoe UI',sans-serif;
        }

        body{
            height:100vh;
            background:url("unipi4.jpg") center center/cover no-repeat;
            overflow:hidden;
        }


        .overlay{
            position:absolute;
            inset:0;

            background:
                    linear-gradient(
                            90deg,
                            rgba(0,25,60,0.85) 0%,
                            rgba(0,25,60,0.75) 30%,
                            rgba(0,25,60,0.45) 50%,
                            rgba(0,25,60,0.15) 70%,
                            rgba(0,25,60,0) 100%
                    );
        }

        .container{
            position:relative;
            z-index:2;

            height:100vh;

            display:flex;
            justify-content:space-between;
            align-items:center;

            padding:0 80px;
        }

        .left{
            width:45%;
            color:white;
        }

        .logo{
            font-size:20px;
            font-weight:bold;
            margin-bottom:80px;
        }

        .left h1{
            font-size:80px;
            font-weight:800;
            line-height:1.05;
            margin-bottom:25px;
        }

        .line{
            width:70px;
            height:5px;
            background:#2196f3;
            margin-bottom:25px;
        }

        .left p{
            font-size:30px;
            line-height:1.5;
            max-width:650px;
        }

        .card{
            width:520px;

            background:rgba(255,255,255,0.95);

            border-radius:25px;

            padding:40px;

            box-shadow:0 20px 50px rgba(0,0,0,0.25);
        }

        .card h2{
            text-align:center;
            color:#0d47a1;
            font-size:42px;
            margin-bottom:40px;
        }

        .option{
            display:flex;
            justify-content:space-between;
            align-items:center;

            text-decoration:none;
            color:#111;

            border:1px solid #d9d9d9;

            border-radius:15px;

            padding:25px;
            margin-bottom:18px;

            font-size:28px;
            font-weight:600;

            transition:0.25s;
        }

        .option:hover{
            background:#0d47a1;
            color:white;
            transform:translateX(5px);
        }

        .arrow{
            font-size:30px;
        }


    </style>
</head>

<body>

<div class="overlay"></div>

<div class="container">

    <div class="left">

        <div class="logo">
            ΠΑΝΕΠΙΣΤΗΜΙΟ ΠΕΙΡΑΙΩΣ
        </div>

        <h1>Καλωσήρθατε</h1>

        <div class="line"></div>

        <p>
            στην εφαρμογή διαχείρισης πανεπιστημίου.
            Επιλέξτε τον ρόλο σας για να συνδεθείτε
            και να αποκτήσετε πρόσβαση στις υπηρεσίες
            του Πανεπιστημίου Πειραιώς.
        </p>

    </div>

    <div class="card">

        <h2>Επιλέξτε τρόπο σύνδεσης</h2>

        <a class="option" href="login.jsp">
            <span>Γραμματεία</span>
            <span class="arrow">›</span>
        </a>

        <a class="option" href="student_login.jsp">
            <span>Φοιτητής</span>
            <span class="arrow">›</span>
        </a>

        <a class="option" href="professor_login.jsp">
            <span>Καθηγητής</span>
            <span class="arrow">›</span>
        </a>

    </div>

</div>

</body>
</html>