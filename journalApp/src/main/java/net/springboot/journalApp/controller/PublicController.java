package net.springboot.journalApp.controller;

import lombok.extern.slf4j.Slf4j;
import net.springboot.journalApp.entity.User;
import net.springboot.journalApp.service.EmailService;
import net.springboot.journalApp.service.UserDetailsServiceImpl;
import net.springboot.journalApp.service.UserService;
import net.springboot.journalApp.utilis.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import static jdk.nashorn.internal.runtime.regexp.joni.Config.log;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;
    @Autowired
    private EmailService emailService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/signup")
    public void signup(@RequestBody User user)
    {
        userService.saveNewUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user)
    {
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));
            UserDetails userDetails=userDetailsService.loadUserByUsername(user.getUserName());
            String jwt= jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        }catch (Exception e){
            log.error("Error",e);
            return new ResponseEntity<>("Incorrect",HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping
    public void sendMail(){
        emailService.sendEmail("vishuanand309@gmail.com","Testing Java Mail Sender","Hello Test Success!");
    }

}
