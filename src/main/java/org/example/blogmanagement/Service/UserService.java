package org.example.blogmanagement.Service;

import org.example.blogmanagement.Dto.PagedResponse;
import org.example.blogmanagement.Dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto userDto);
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto updateUser(Long id, UserDto userDto);
    void deleteUser(Long id);
    PagedResponse<UserDto> getAllUsersPaged(int page, int size, String sortBy);
}
