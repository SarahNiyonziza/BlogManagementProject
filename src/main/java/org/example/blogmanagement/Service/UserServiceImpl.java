package org.example.blogmanagement.Service;

import lombok.RequiredArgsConstructor;
import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Model.User;
import org.example.blogmanagement.Dto.UserDto;

import org.example.blogmanagement.Repository.UserRepository;
import org.example.blogmanagement.Service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private UserDto convertToDto(User user) {
        return new UserDto(user.getUser_id(), user.getUsername(), user.getEmail(), user.getPassword());
    }

    private User convertToEntity(UserDto dto) {
        return new User(dto.getUser_id(), dto.getUsername(), dto.getEmail(), dto.getPassword());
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

    @Override
    public PagedResponse<UserDto> getAllUsersPaged(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<User> userPage = userRepository.findAll(pageable);

        List<UserDto> userDtos = userPage.getContent()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return new PagedResponse<>(
                userDtos,
                userPage.getNumber(),
                userPage.getSize(),
                userPage.getTotalElements(),
                userPage.getTotalPages(),
                userPage.isLast()
        );
    }
}
