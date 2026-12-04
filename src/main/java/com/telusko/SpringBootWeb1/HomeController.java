package com.telusko.SpringBootWeb1;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

/**
 * Web MVC controller for the application's pages.
 * Handles the home page and the "addAlien" form submission.
 */
@Controller
public class HomeController
{
    /**
     * Serves the home page at the application root.
     * Returns the logical view name "index"; the view resolver
     * (prefix /views/, suffix .jsp from application.properties)
     * maps it to /views/index.jsp.
     */
    @RequestMapping("/")
    public String home()
    {
        System.out.println("Home Method Called");
        return "index";
    }

    // Legacy "add" endpoint, kept for reference.
    // It read two numbers from request parameters, summed them,
    // and stored the result in the HTTP session before returning "result".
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
//        return "result";
//    }

    /**
     * Handles the "addAlien" form submission from index.jsp.
     * Binds the "aid" and "aname" request parameters, builds an Alien
     * model object, and returns a ModelAndView rendering the "result"
     * view with the alien exposed as the "alien" model attribute.
     */
    @RequestMapping("addAlien")
    public ModelAndView add(@RequestParam("aid") int aid, @RequestParam("aname") String aname, ModelAndView mv)
    {
        System.out.println("Add Method Called");

        // Build the alien from the submitted form fields
        Alien alien = new Alien();
        alien.setAid(aid);
        alien.setAname(aname);

        // Expose it to the view as ${alien} and render /views/result.jsp
        mv.addObject("alien", alien);
        mv.setViewName("result");

        return mv;
    }
}
