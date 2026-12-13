package com.l1fu21.fileshare.service;

import com.l1fu21.fileshare.dto.SaveUserDTO;
import com.l1fu21.fileshare.dto.UserDTO;
import com.l1fu21.fileshare.entity.Role;
import com.l1fu21.fileshare.entity.User;
import com.l1fu21.fileshare.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    public UserServiceImp(UserRepository userRepository,
                          PasswordEncoder passwordEncoder,
                          ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDTO register(SaveUserDTO dto) {
        String cleanUsername = dto.getUsername().trim();
        String cleanEmail = dto.getEmail().trim().toLowerCase();

        if (this.userRepository.existsByUsername(cleanUsername)) {
            throw new ConflictException("Ez a felhasználónév már foglalt.");
        }
        if (this.userRepository.existsByEmail(cleanEmail)) {
            throw new ConflictException("Ezzel az e-mail címmel már regisztráltak.");
        }

        User user = this.modelMapper.map(dto, User.class);
        user.setId(null);
        user.setUsername(cleanUsername);
        user.setEmail(cleanEmail);
        user.setPassword(this.passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_USER);

        User saved = this.userRepository.save(user);
        return this.modelMapper.map(saved, UserDTO.class);
    }

    @Override
    public User getCurrentUserEntity() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            throw new ForbiddenException("Nincs bejelentkezett felhasználó.");
        }
        return this.userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new NotFoundException("A felhasználói fiók nem található."));
    }

    @Override
    public UserDTO getCurrentUser() {
        return this.modelMapper.map(this.getCurrentUserEntity(), UserDTO.class);
    }

    @Override
    public List<UserDTO> listOtherUsers() {
        User current = this.getCurrentUserEntity();
        return this.userRepository.findAllByUsernameNotOrderByUsernameAsc(current.getUsername())
                .stream()
                .map(u -> this.modelMapper.map(u, UserDTO.class))
                .toList();
    }
}
