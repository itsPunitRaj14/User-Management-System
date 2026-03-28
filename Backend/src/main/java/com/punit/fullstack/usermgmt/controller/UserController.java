package com.punit.fullstack.usermgmt.controller;

import com.punit.fullstack.usermgmt.entity.User;
import com.punit.fullstack.usermgmt.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/userapi")
@RequiredArgsConstructor
public class UserController {

	@Autowired
	private  UserService userService;

	private static final Logger LOGGER =
			LoggerFactory.getLogger(UserController.class);

	@PostMapping
	public ResponseEntity<User> create(@Valid @RequestBody User user) {

		User savedUser = userService.create(user);
		LOGGER.info("API called: User created successfully with id {}", savedUser.getId());
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<User>> getAll() {

		List<User> users = userService.getAll();
		LOGGER.info("API called: GET all users");
		return ResponseEntity.ok(users);
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getById(@PathVariable Long id) {

		User user = userService.getById(id);
		LOGGER.info("API called: GET user with id {}", id);
		return ResponseEntity.ok(user);
	}

	@PutMapping("/{id}")
	public ResponseEntity<User> update(@Valid @RequestBody User user,
										   @PathVariable Long id) {

		User updatedUser = userService.update(id, user);
		LOGGER.info("API called: Employee updating with id {}", id);
		return ResponseEntity.ok(updatedUser);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {

		userService.delete(id);
		LOGGER.info("API called: Employee deleting with id {}", id);
		return ResponseEntity.ok("User deleted successfully with ID: " + id);
	}
}