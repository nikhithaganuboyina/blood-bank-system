package com.bloodbank.controller;

import com.bloodbank.entity.Donor;
import com.bloodbank.entity.Hospital;
import com.bloodbank.entity.Role;
import com.bloodbank.entity.User;
import com.bloodbank.repository.DonorRepository;
import com.bloodbank.repository.HospitalRepository;
import com.bloodbank.repository.RoleRepository;
import com.bloodbank.repository.UserRepository;
import com.bloodbank.security.JwtUtils;
import com.bloodbank.security.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    DonorRepository donorRepository;

    @Autowired
    HospitalRepository hospitalRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody User loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("token", jwt);
        response.put("id", userDetails.getId());
        response.put("email", userDetails.getEmail());
        response.put("name", userDetails.getName());
        response.put("roles", roles);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    @org.springframework.transaction.annotation.Transactional
    public ResponseEntity<?> registerUser(@RequestBody java.util.Map<String, String> payload) {
        String email = payload.get("email");
        if (email == null || userRepository.existsByEmail(email)) {
            return ResponseEntity
                    .badRequest()
                    .body("Error: Email is already in use or empty!");
        }

        // Create new user's account
        User user = new User();
        user.setName(payload.get("name"));
        user.setEmail(email);
        user.setPassword(encoder.encode(payload.get("password")));

        // Dynamically find or create the role (since DB might be empty)
        String roleName = payload.getOrDefault("role", "ROLE_DONOR");
        Role userRole = roleRepository.findByName(roleName).orElseGet(() -> {
            Role newRole = new Role();
            newRole.setName(roleName);
            return roleRepository.save(newRole);
        });
        user.setRole(userRole);

        user = userRepository.save(user);

        // If Donor, create associated Donor record
        if ("ROLE_DONOR".equals(roleName)) {
            Donor donor = new Donor();
            donor.setUser(user);
            donor.setBloodGroup(payload.getOrDefault("bloodGroup", "Unknown"));
            donor.setContactNumber(payload.getOrDefault("contact", "0000000000"));
            donor.setCity(payload.getOrDefault("address", "Unknown"));
            donor.setIsAvailable(true);
            donorRepository.save(donor);
        }

        // If Hospital, create associated Hospital record
        if ("ROLE_HOSPITAL".equals(roleName)) {
            Hospital hospital = new Hospital();
            hospital.setUser(user);
            hospital.setHospitalName(payload.getOrDefault("hospitalName", user.getName()));
            hospital.setContactNumber(payload.getOrDefault("contactNumber", "0000000000"));
            hospital.setAddress(payload.getOrDefault("address", "Unknown"));
            hospital.setCity(payload.getOrDefault("city", "Unknown"));
            hospital.setArea(payload.getOrDefault("area", ""));
            hospitalRepository.save(hospital);
        }

        return ResponseEntity.ok("User registered successfully!");
    }
}
