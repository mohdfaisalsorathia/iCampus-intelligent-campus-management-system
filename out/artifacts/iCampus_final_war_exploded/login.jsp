<%@ page contentType="text/html;charset=UTF-8" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>iCampus ERP - Login</title>
        <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap"
            rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
        <style>
            * {
                margin: 0;
                padding: 0;
                box-sizing: border-box;
                font-family: 'Inter', sans-serif;
            }

            body {
                background: linear-gradient(135deg, #1e293b 0%, #0f172a 100%);
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                color: #334155;
            }

            .login-container {
                width: 100%;
                max-width: 420px;
                padding: 20px;
            }

            .login-box {
                background: #ffffff;
                padding: 40px;
                border-radius: 12px;
                box-shadow: 0 10px 25px rgba(0, 0, 0, 0.5);
                text-align: center;
            }

            .logo {
                font-size: 40px;
                color: #2563eb;
                margin-bottom: 10px;
            }

            h2 {
                font-size: 24px;
                font-weight: 700;
                color: #1e293b;
                margin-bottom: 5px;
            }

            p.subtitle {
                color: #64748b;
                font-size: 14px;
                margin-bottom: 30px;
            }

            .input-group {
                margin-bottom: 20px;
                text-align: left;
                position: relative;
            }

            .input-group i {
                position: absolute;
                left: 15px;
                top: 42px;
                color: #94a3b8;
            }

            .input-group label {
                display: block;
                margin-bottom: 8px;
                font-weight: 500;
                font-size: 14px;
                color: #475569;
            }

            .input-group input {
                width: 100%;
                padding: 12px 15px 12px 40px;
                border: 1px solid #cbd5e1;
                border-radius: 8px;
                font-size: 14px;
                transition: all 0.3s ease;
            }

            .input-group input:focus {
                outline: none;
                border-color: #2563eb;
                box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.1);
            }

            button {
                width: 100%;
                padding: 12px;
                background: #2563eb;
                color: white;
                border: none;
                border-radius: 8px;
                font-size: 16px;
                font-weight: 600;
                cursor: pointer;
                transition: all 0.3s ease;
                margin-top: 10px;
            }

            button:hover {
                background: #1d4ed8;
                transform: translateY(-2px);
                box-shadow: 0 4px 12px rgba(37, 99, 235, 0.2);
            }

            .error {
                background: #fee2e2;
                color: #dc2626;
                padding: 10px;
                border-radius: 6px;
                font-size: 14px;
                margin-top: 20px;
                border: 1px solid #fecaca;
                display: none;
            }
        </style>
    </head>

    <body>

        <div class="login-container">
            <div class="login-box">
                <div class="logo"><i class="fas fa-graduation-cap"></i></div>
                <h2>iCampus ERP</h2>
                <p class="subtitle">Enter your credentials to access your account</p>

                <form action="${pageContext.request.contextPath}/login" method="post">
                    <div class="input-group">
                        <label>Email Address</label>
                        <i class="fas fa-envelope"></i>
                        <input type="email" name="email" placeholder="name@domain.com" required>
                    </div>

                    <div class="input-group">
                        <label>Password</label>
                        <i class="fas fa-lock"></i>
                        <input type="password" name="password" placeholder="••••••••" required>
                    </div>

                    <button type="submit">Sign In to Dashboard</button>
                </form>

                <div class="error" style="display: <%= request.getParameter("error") != null ? "block" : "none" %>">
                    <i class="fas fa-exclamation-circle"></i> Invalid email or password. Please try again.
                </div>
            </div>
        </div>

    </body>

    </html>