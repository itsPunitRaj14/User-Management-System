package com.punit.fullstack.usermgmt.service;

import com.punit.fullstack.usermgmt.entity.User;
import com.punit.fullstack.usermgmt.exceptions.DuplicateUserException;
import com.punit.fullstack.usermgmt.exceptions.UserNotFoundException;
import com.punit.fullstack.usermgmt.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User create(User user) {

        LOGGER.info("Creating user with username {}", user.getUsername());

        user.setName(user.getName().trim());
        user.setEmail(user.getEmail().trim());
        user.setUsername(user.getUsername().trim());

        if (userRepository.existsByEmail(user.getEmail())) {
            LOGGER.error("Duplicate email found: {}", user.getEmail());
            throw new DuplicateUserException("Email already exists: " + user.getEmail());
        }

        if (userRepository.existsByUsername(user.getUsername())) {
            LOGGER.error("Duplicate username found: {}", user.getUsername());
            throw new DuplicateUserException("Username already exists: " + user.getUsername());
        }

        User saved=userRepository.save(user);

        LOGGER.info("Employee created successfully with id {}", saved.getId());
        return saved;
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User getById(Long id) {

        LOGGER.info("Fetching user with id {}", id);
        return userRepository.findById(id)
                .orElseThrow(() -> {
                    LOGGER.error("User not found with id {}", id);
                    return new UserNotFoundException(id);
                });
    }

    @Override
    public User update(Long id, User user) {

        LOGGER.info("Updating user with id {}", id);

        User existing = getById(id);

        String newName = user.getName().trim();
        String newEmail = user.getEmail().trim();
        String newUsername = user.getUsername().trim();

        if (!existing.getEmail().equals(newEmail)
                && userRepository.existsByEmail(newEmail)) {

            LOGGER.error("Duplicate email during update: {}", newEmail);
            throw new DuplicateUserException("Email already exists: " + newEmail);
        }

        if (!existing.getUsername().equals(newUsername)
                && userRepository.existsByUsername(newUsername)) {

            LOGGER.error("Duplicate username during update: {}", newEmail);
            throw new DuplicateUserException("Username already exists: " + newUsername);
        }

        existing.setName(newName);
        existing.setEmail(newEmail);
        existing.setUsername(newUsername);

        LOGGER.info("User updated successfully with id {}", id);
        return userRepository.save(existing);
    }

    @Override
    public void delete(Long id) {

        User existing = getById(id);
        userRepository.delete(existing);
        LOGGER.info("User deleted successfully with id {}", id);

    }
}