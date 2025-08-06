package se.lexicon.mb.OOP.TODO.DAO;

import se.lexicon.mb.OOP.TODO.AppUser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AppUserDaoImpl implements AppUserDao{
    // List to store all registered users
    private List<AppUser> users = new ArrayList<>();


    //Singleton
    private static AppUserDaoImpl instance;

    private AppUserDaoImpl(){}

    public static AppUserDaoImpl getInstance(){
        if (instance == null) {
            instance = new AppUserDaoImpl();
        }
        return instance;
    }

    @Override
    public AppUser persist (AppUser user) {
        if (!users.contains(user)){
            users.add(user);
            return user;
        } return null;
    }

    @Override
    public List<AppUser> findAll(){
        return users;
    }

    @Override
    public AppUser findByUsername(String username){
        return users.stream().filter(appUser -> appUser.getUsername()
                .equalsIgnoreCase(username)).findFirst().orElse(null);
    }
    //@Override
    //public void remove(String username){
        //AppUser userToRemove = null;
        //for(AppUser user:users) {
             //if(user.getUsername().equalsIgnoreCase(username)){
                 //userToRemove = user;
             //}
        //}
        //users.remove(userToRemove);
    //}
    @Override
    public void remove (String username){
       users.remove(users.stream().filter(appUser -> appUser.getUsername()
                    .equalsIgnoreCase(username)).findFirst().orElse(null));
    }
}
