package com.warehouse.serviceImpl;

import com.warehouse.models.Admin;
import com.warehouse.repositories.AdminRepository;
import com.warehouse.service.AdminAuthService;
import org.springframework.stereotype.Service;

@Service
public class AdminAuthServiceImpl implements AdminAuthService {

    private final AdminRepository adminRepository;

    public AdminAuthServiceImpl(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public Admin login(String username, String password) {
        Admin admin = adminRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Invalid username or password");
        }
        return admin;
    }
}
