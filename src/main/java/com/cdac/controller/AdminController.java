
package com.cdac.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cdac.dao.StudentDAO;
import com.cdac.dao.UserDAO;
import com.cdac.model.Student;
import com.cdac.model.User;

import net.bytebuddy.matcher.ModifierMatcher.Mode;


@Controller
@RequestMapping("/Admin")
public class AdminController {

    private final StudentController studentController;

	@Autowired
    private StudentDAO studentDAO;
    
    @Autowired
    private UserDAO userDAO;

	AdminController(StudentController studentController) {
		this.studentController = studentController;
	}

    @GetMapping("/Dashboard")
    public String dashboard(HttpSession session, Model model) {

        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/Login";
        }

        List<Student> list = studentDAO.getAllStudents();

        model.addAttribute("students", list);

        return "admin/dashboard";
    }


	@PostMapping("/Edit")
	public String editStudent(@RequestParam("sid") int sid,
	                          HttpSession session,
	                          Model model) {
	
	    if (session.getAttribute("loggedUser") == null) {
	        return "redirect:/Login";
	    }
	
	    Student student = studentDAO.getStudentById(sid);
	
	    model.addAttribute("student", student);
	
	    return "edit-student";
	}
	
	
	@PostMapping("/Delete")
	public String deleteStudent(@RequestParam("sid") int sid,
	                            HttpSession session,
	                            RedirectAttributes redirectAttributes) {
	
	    if (session.getAttribute("loggedUser") == null) {
	        return "redirect:/Login";
	    }
	
	    studentDAO.deleteStudent(sid);
	
	    redirectAttributes.addFlashAttribute(
	        "message", "Student deleted successfully!"
	    );
	
	    return "redirect:/admin/dashboard";
	}
	@GetMapping("/Register")
	private String register() {
		return "admin/register";
	}
	@PostMapping("/Register")
	private String register(@RequestParam Map<String , String> userInput, Model model,HttpSession session, RedirectAttributes redirectAttributes) {
		User user= new User(0, 
				userInput.get("username"), 
				userInput.get("name"), 
				userInput.get("role"), 
				userInput.get("password"), null);
		Student student = new Student(0, userInput.get("name"), userInput.get("email"), userInput.get("course"), null);
		user.setStudent(student);
		student.setUser(user);
		boolean registered = userDAO.registerUser(user, student);
		if (registered) {
			redirectAttributes.addFlashAttribute(
			        "message", "Student Registered successfully!"
			    );
			return  "redirect:/Admin/Dashboard";
		}
		else {
			redirectAttributes.addFlashAttribute(
			        "message", "Student Registeration Failed!"
			    );
			return  "redirect:/Admin/Dashboard";
		}
	}

}
