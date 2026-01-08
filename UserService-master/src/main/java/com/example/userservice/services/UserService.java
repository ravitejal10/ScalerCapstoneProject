package com.example.userservice.services;

import com.example.userservice.models.Token;
import com.example.userservice.models.User;
import com.example.userservice.repos.TokenRepo;
import com.example.userservice.repos.UserRepo;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

@Service
public class UserService {

    private BCryptPasswordEncoder  bCryptPasswordEncoder;
    private UserRepo userRepo;
    private TokenRepo tokenRepo;

    public UserService(BCryptPasswordEncoder bCryptPasswordEncoder, UserRepo userRepo, TokenRepo tokenRepo) {
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.userRepo = userRepo;
        this.tokenRepo = tokenRepo;
    }

    public User signup(String email, String name, String password) {
        User user = new User();
        user.setEmail(email);
        user.setName(name);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepo.save(user);
    }

    public User validateToken(String tokenValue) {
        Optional<Token> token =
                tokenRepo.findByValueAndExpiryAtGreaterThan(tokenValue, new Date());
        if (token.isEmpty()) {
            throw new RuntimeException("Invalid token");
        }

        return token.get().getUser();
    }

    public Token login(String email, String password) {
        //1. Check if the user exists
        Optional<User> user = userRepo.findByEmail(email);
        if (user.isEmpty()) {
            throw new UsernameNotFoundException("User not found for email " + email);
        }

        //2. Validate the password
        if (!bCryptPasswordEncoder.matches(password, user.get().getHashedPassword())) {
           throw new RuntimeException(("Password not matching"));
        }

        //3. Generate Token
        Token token = generateToken(user.get());
        tokenRepo.save(token);
        return token;
    }

    private Token generateToken(User user) {
        Token token = new Token();
        token.setUser(user);
        token.setValue(RandomStringUtils.randomAlphanumeric(10));
        LocalDate currentDate = LocalDate.now();
        LocalDate thirtyDaysLater = currentDate.plusDays(30);
        Date expiryDate = Date.from(thirtyDaysLater.atStartOfDay(ZoneId.systemDefault()).toInstant());
        token.setExpiryAt(expiryDate);
        return token;
    }
}
