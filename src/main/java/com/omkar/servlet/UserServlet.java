package com.omkar.servlet;

import com.omkar.model.User;
import com.omkar.service.UserService;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;


@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService= new UserService(new HashMap<>());



    @Override
    public void doPost(HttpServletRequest req , HttpServletResponse res) throws IOException {
      Integer id = Integer.parseInt(req.getParameter("id"));
      String email = req.getParameter("email");
      String name = req.getParameter("name");
      String mobile = req.getParameter("mobile");

      if(id==null || email== null || name==null || mobile==null){
          res.setStatus(400);
          res.setContentType("appliccation/json");
          res.getWriter().write("{\n" +
                  " \"message\": \"Some fields are missing \"\n" +
                  "}\n");
          return;

      }



      User user = new User(name,id,email,mobile);

        User userRes =userService.createUser(user);

        res.setStatus(201);
        res.setContentType("application/json");
        res.getWriter().write("{\n" +
                " \"message\": \"User added sucessfully \"\n" +
                "}");

    }



    @Override
    public void doGet(HttpServletRequest req , HttpServletResponse res) throws IOException {
        String id1 = req.getParameter("id");
        Integer id=null;
        if(id1!=null)
        id = Integer.parseInt(id1);

        if(id!=null){
            User userRes = userService.getUserById(id);
            res.setContentType("application/json");
            res.setStatus(200);
            res.getWriter().write(userToJson(userRes));
            return;

        }

        List<User> users = userService.getUsers();

        res.setStatus(200);
        res.setContentType("application/json");
         res.getWriter().write(userToJson(users));

    }

    private String userToJson(User user) {
        return "{\n" +
                "    \"id\" : " + user.getId() + ",\n" +
                "    \"name\" : " + user.getName() + ",\n" +
                "    \"email\" : " + user.getEmail() + ",\n" +
                "    \"mobile\" : " + user.getMobile() + "\n" +
                "}";
    }


    private  String userToJson(List<User> user){
        StringBuilder string = new StringBuilder();
        string.append("[");


        for(int i = 0 ; i<user.size();i++){
            string.append(userToJson(user.get(i)));

            if(i<user.size()-1){
                string.append(",");
            }
        }

        string.append("]");

        return string.toString();

    }


    @Override

    public void doPut(HttpServletRequest req , HttpServletResponse res) throws IOException {

        Integer id = Integer.parseInt(req.getParameter("id"));
        if(id==null){
            res.setStatus(400);
            res.setContentType("appliccation/json");
            res.getWriter().write("{\n" +
                    " \"message\": \"Some fields are missing \"\n" +
                    "}\n");
            return;
        }
        User user = userService.getUserById(id);
        if(user ==null){

            res.setStatus(404);
            res.setContentType("appliccation/json");
            res.getWriter().write("{\n" +
                    " \"message\": \"User does not found in record  \"\n" +
                    "}\n");
            return;
        }

        String email = req.getParameter("email");
        String name = req.getParameter("name");
        String mobile = req.getParameter("mobile");


        user.setEmail(email);
        user.setMobile(mobile);
        user.setName(name);

        User userResp = userService.updateUser(user,id);
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(userToJson(userResp));

    }


    @Override
    public  void doDelete(HttpServletRequest req , HttpServletResponse res) throws IOException {
        Integer id = Integer.parseInt(req.getParameter("id"));

        if(id==null){
            res.setStatus(400);
            res.setContentType("appliccation/json");
            res.getWriter().write("{\n" +
                    " \"message\": \"Some fields are missing \"\n" +
                    "}\n");
            return;
        }
        User user = userService.getUserById(id);
        if(user ==null){

            res.setStatus(404);
            res.setContentType("appliccation/json");
            res.getWriter().write("{\n" +
                    " \"message\": \"User does not found in record  \"\n" +
                    "}\n");
            return;
        }

         userService.deleteById(id);
        res.setStatus(204);
        res.setContentType("application/json");
        res.getWriter().write("{\n" +
                " \"message\": \"User deleted sucessfully \"\n" +
                "}");






    }





}
