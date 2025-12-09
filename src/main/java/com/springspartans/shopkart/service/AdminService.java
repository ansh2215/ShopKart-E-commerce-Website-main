package com.springspartans.shopkart.service;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springspartans.shopkart.model.Admin;
import com.springspartans.shopkart.repository.AdminRepository;
import com.springspartans.shopkart.util.PasswordEncoder;
import jakarta.servlet.http.HttpSession;


@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private HttpSession httpSession;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // public boolean login(String email, String password , String security_key) {
    // Optional<Admin> admin = adminRepository.findByEmail(email);
    // if (admin.isPresent() && passwordEncoder.matches(password,
    // admin.get().getPassword()) &&
    // security_key.equals(admin.get().getSecurity_key())) {
    // httpSession.setAttribute("loggedInAdmin", admin.get());
    // return true;
    // }
    // return false;
    // }

    public boolean login(String email, String password, String security_key) {
        Optional<Admin> admin = adminRepository.findByEmail(email);

        if (admin.isPresent()) {
            Admin a = admin.get();
            System.out.println("✅ Admin found: " + a.getEmail());
            System.out.println("🔐 Input password: " + password);
            System.out.println("🔐 DB password hash: " + a.getPassword());
            System.out.println("🔐 Password matches? " + passwordEncoder.matches(password, a.getPassword()));
            System.out.println("🔑 Input security key: " + security_key);
            System.out.println("🔑 DB security key: " + a.getSecurity_key());
            System.out.println("🔑 Security key matches? " + security_key.equals(a.getSecurity_key()));
        } else {
            System.out.println("❌ Admin not found for email: " + email);
        }

        if (admin.isPresent()
                && passwordEncoder.matches(password, admin.get().getPassword())
                && security_key.equals(admin.get().getSecurity_key())) {

            httpSession.setAttribute("loggedInAdmin", admin.get());
            System.out.println("✅ Login successful!");
            return true;
        }

        System.out.println("❌ Login failed.");
        return false;
    }

    public void logout() {
        httpSession.invalidate();
    }

    public Admin getAdmin() {
        return (Admin) httpSession.getAttribute("loggedInAdmin");
    }
}




