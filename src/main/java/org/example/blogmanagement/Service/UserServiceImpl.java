package org.example.blogmanagement.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Dto.UserDto;

import org.example.blogmanagement.Repository.UserRepository;
import org.example.blogmanagement.Service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private UserDto convertToDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getPassword());
    }

    private User convertToEntity(UserDto dto) {
        return new User(dto.getId(), dto.getUsername(), dto.getEmail(), dto.getPassword());
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        // Check for existing email
        userRepository.findByEmail(userDto.getEmail())
                .ifPresent(u -> { throw new RuntimeException("User already exists with email: " + userDto.getEmail()); });

        User user = convertToEntity(userDto);
        return convertToDto(userRepository.save(user));
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return convertToDto(user);
    }

    @Override
    public UserDto updateUser(Long id, UserDto userDto) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        existingUser.setUsername(userDto.getUsername());
        existingUser.setEmail(userDto.getEmail());
        existingUser.setPassword(userDto.getPassword());

        return convertToDto(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}
