package com.l1fu21.fileshare.service;

import com.l1fu21.fileshare.dto.SaveUserDTO;
import com.l1fu21.fileshare.dto.UserDTO;
import com.l1fu21.fileshare.entity.User;

import java.util.List;

public interface UserService {
    UserDTO register(SaveUserDTO dto);
    User getCurrentUserEntity();
    UserDTO getCurrentUser();
    List<UserDTO> listOtherUsers();
}
