package com.example.jk01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/calculator")
public class CalculatorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        req.getRequestDispatcher("/calculator.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        String num1Str = req.getParameter("num1");
        String num2Str = req.getParameter("num2");
        String operation = req.getParameter("operation");

        String resultMessage = "";
        String errorMessage = "";

        try
        {
            if (num1Str == null || num2Str == null || num1Str.isEmpty() || num2Str.isEmpty())
            {
                errorMessage = "Пожалуйста, заполните оба числа.";
            }
            else
            {
                double num1 = Double.parseDouble(num1Str.replace(",", "."));
                double num2 = Double.parseDouble(num2Str.replace(",", "."));
                double result = 0;
                boolean success = true;

                switch (operation)
                {
                    case "add":
                        result = num1 + num2;
                        break;
                    case "sub":
                        result = num1 - num2;
                        break;
                    case "mul":
                        result = num1 * num2;
                        break;
                    case "div":
                        if (num2 == 0)
                        {
                            errorMessage = "Ошибка: Деление на ноль!";
                            success = false;
                        }
                        else
                        {
                            result = num1 / num2;
                        }
                        break;
                    case "pow":
                        result = Math.pow(num1, num2);
                        break;
                    case "percent":
                        result = (num1 * num2) / 100;
                        break;
                    default:
                        errorMessage = "Неизвестная операция.";
                        success = false;
                }

                if (success)
                {
                    resultMessage = String.valueOf(result);
                }
            }

        }
        catch (NumberFormatException e)
        {
            errorMessage = "Ошибка: Введите корректные числа.";
        }

        req.setAttribute("result", resultMessage);
        req.setAttribute("error", errorMessage);

        req.setAttribute("num1", num1Str);
        req.setAttribute("num2", num2Str);
        req.setAttribute("op", operation);

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
