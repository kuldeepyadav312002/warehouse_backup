package com.warehouse.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Datawarehouse;
import com.warehouse.models.User;
import com.warehouse.repositories.UserRepository;
import com.warehouse.service.UserService;

@Service
public class UserServiceImpl implements UserService {


    private UserRepository userrepo;

    @Autowired
    public UserServiceImpl(UserRepository userrepo) {
        this.userrepo = userrepo;
    }
    @Override
    public User registerUser(User user) {

        Optional<User> existingUser = userrepo.findByPhone(user.getPhone());

        if (existingUser.isPresent()) {

            User dbUser = existingUser.get();

            // 🔹 Basic details update
            dbUser.setFirstName(user.getFirstName());
            dbUser.setLastName(user.getLastName());
            dbUser.setPhoto(user.getPhoto());
            dbUser.setEmail(user.getEmail());
            dbUser.setAdditionalPhone(user.getAdditionalPhone());
            dbUser.setStarRating(user.getStarRating());
            dbUser.setComment(user.getComment());
            dbUser.setStatus(user.getStatus());

            //  New warehouses add karna 
            List<Datawarehouse> newWarehouses = user.getDataWarehouses();
            if (newWarehouses != null) {

                for (Datawarehouse warehouse : newWarehouses) {
                    warehouse.setUser(dbUser);   // existing user se map karo
                    dbUser.getDataWarehouses().add(warehouse);
                }
            }

            return userrepo.save(dbUser);

        } else {

            //  New user case
            List<Datawarehouse> datawarehouses = user.getDataWarehouses();
            if (datawarehouses != null) {
                for (Datawarehouse warehouse : datawarehouses) {
                    warehouse.setUser(user);
                }
            }

            return userrepo.save(user);
        }
    }
    @Override
    public List<User> getAllUser() {
        return userrepo.findAll();
    }

    @Override
    public User getUsersById(Long id) {
        return userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));
    }


    @Override
    public User editUser(Long id, User user) {
        User existing = userrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));

        // Update fields
        existing.setFirstName(user.getFirstName());
        existing.setLastName(user.getLastName());
        existing.setPhoto(user.getPhoto());
        existing.setEmail(user.getEmail());
        existing.setAdditionalPhone(user.getAdditionalPhone());
        existing.setStarRating(user.getStarRating());
        existing.setComment(user.getComment());

        existing.setStatus(user.getStatus());

        return this.userrepo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userrepo.existsById(id)) {
            throw new RuntimeException("User not found.");
        }
        userrepo.deleteById(id);
    }

    @Override
    public User loginOrRegister(String phone) {
        return userrepo.findByPhone(phone)
                .orElseGet(() -> {
                    // 🆕 Create and register new user
                    User newUser = new User();
                    newUser.setPhone(phone);

                    return userrepo.save(newUser);
                });
    }
}
