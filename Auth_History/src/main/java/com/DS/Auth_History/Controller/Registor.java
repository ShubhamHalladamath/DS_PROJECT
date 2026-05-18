package com.DS.Auth_History.Controller;

import com.DS.Auth_History.Entity.History;
import com.DS.Auth_History.Entity.User;
import com.DS.Auth_History.Repo.HistRepo;
import com.DS.Auth_History.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")

public class Registor {

    private final UserRepository userRepository;

    @Autowired
    private HistRepo hist;

    public Registor(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // =========================
    // SIGNUP
    // =========================

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User request) {

        if (request == null ||
                request.getName() == null || request.getName().isBlank() ||
                request.getPassword() == null || request.getPassword().isBlank()) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Name and password are required");
        }

        if (userRepository.existsByName(request.getName())) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("User already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .password(request.getPassword())
                .build();

        userRepository.save(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new User(
                        user.getId(),
                        user.getName(),
                        "User created"
                ));
    }

    // =========================
    // LOGIN
    // =========================

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User request) {

        if (request == null ||
                request.getName() == null || request.getName().isBlank() ||
                request.getPassword() == null || request.getPassword().isBlank()) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Name and password are required");
        }

        Optional<User> optionalUser =
                userRepository.findByName(request.getName());

        if (optionalUser.isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("User not found, please sign up");
        }

        User user = optionalUser.get();

        if (!request.getPassword().equals(user.getPassword())) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials");
        }

        return ResponseEntity.ok(
                new User(
                        user.getId(),
                        user.getName(),
                        "Login successful"
                )
        );
    }

    // =========================
    // SAVE HISTORY
    // =========================

    @PostMapping("/save")

    public ResponseEntity<?> saveUser(@RequestBody History request) {

        History history = History.builder()
                .userId(request.getUserId())
                .a(request.getA())
                .b(request.getB())
                .operation(request.getOperation())
                .time(request.getTime())
                .res(request.getRes())
                .build();

        hist.save(history);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(history);
    }

    // =========================
    // GET HISTORY
    // =========================

    @GetMapping("/get")
    public ResponseEntity<?> getHistory(@RequestParam Long id) {

        List<History> historyList = hist.findByUserId(id);

        if (historyList.isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("History not found");
        }

        return ResponseEntity.ok(historyList);
    }
}