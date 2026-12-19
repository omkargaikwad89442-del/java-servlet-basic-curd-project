package com.omkar.service;

import com.omkar.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer,User> userDb;

    public UserService(Map<Integer, User> userDb) {
        this.userDb = userDb;
    }




    public User createUser(User user){
        userDb.put(user.getId(),user);
        return user;



    }


    public  User getUserById(Integer id){
        return userDb.get(id);


    }

    public List<User> getUsers(){
        List<User> users=new ArrayList<>();
        for(User user : userDb.values()){
          users.add(user);
        }
return users;

    }

    public void  deleteById(Integer id){
      userDb.remove(id);

    }


    public User updateUser(User user, Integer id){

        userDb.put(id,user);
        return user;


    }


}
