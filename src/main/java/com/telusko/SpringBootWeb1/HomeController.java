package com.telusko.SpringBootWeb1;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController
{
    @RequestMapping("/")
    public String home()
    {
        System.out.println("Home Method Called");
        return "index.jsp";
    }

//    @RequestMapping("add")
//    public String add(HttpServletRequest req, HttpSession session)
//    {
//        int num1 = Integer.parseInt(req.getParameter("num1"));
//        int num2 = Integer.parseInt(req.getParameter("num2"));
//        int result = num1 + num2;
//        System.out.println(result);
//
//        session.setAttribute("result", result);
//
//        return "result.jsp";
    @RequestMapping("add")
    public String add(@RequestParam("num1") int num1, @RequestParam("num2") int num2, Model model)
    {
        System.out.println("Add Method Called");

        int result = num1 + num2;

        model.addAttribute("result", result);

        return "result.jsp";
    }
}
