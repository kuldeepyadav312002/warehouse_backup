package com.warehouse.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Datawarehouse;
import com.warehouse.models.User;
import com.warehouse.repositories.UserRepository;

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
            throw new RuntimeException("User is already registered with this phone number");
        }

        List<Datawarehouse> datawarehouses = user.getDataWarehouses();
        if(datawarehouses!=null) {
        	for(Datawarehouse datawarehouse : datawarehouses) {
        		datawarehouse.setUser(user);
        	}
        }

        return userrepo.save(user);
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
