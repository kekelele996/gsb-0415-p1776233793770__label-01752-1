package com.petadoption.service;
import com.petadoption.common.BusinessException;
import com.petadoption.dto.LoginDTO;
import com.petadoption.dto.RegisterDTO;
import com.petadoption.dto.UserUpdateDTO;
import com.petadoption.entity.User;
import com.petadoption.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock private UserMapper userMapper;
    @InjectMocks private UserService userService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    private RegisterDTO registerDTO;
    private LoginDTO loginDTO;
    @BeforeEach void setUp() {
        registerDTO = new RegisterDTO(); registerDTO.setUsername("newuser"); registerDTO.setPassword("123456"); registerDTO.setNickname("newNick");
        loginDTO = new LoginDTO(); loginDTO.setUsername("testuser"); loginDTO.setPassword("123456");
    }
    @Test @DisplayName("register ok") void register_success() {
        when(userMapper.findByUsername("newuser")).thenReturn(null);
        when(userMapper.insert(any(User.class))).thenReturn(1);
        User r = userService.register(registerDTO); assertNotNull(r); assertEquals("newuser", r.getUsername()); assertNull(r.getPassword()); verify(userMapper).insert(any(User.class));
    }
    @Test @DisplayName("register dup") void register_duplicate() {
        when(userMapper.findByUsername("newuser")).thenReturn(new User());
        assertThrows(BusinessException.class, () -> userService.register(registerDTO)); verify(userMapper, never()).insert(any());
    }
    @Test @DisplayName("login ok") void login_success() {
        User s = new User(); s.setId(1L); s.setUsername("testuser"); s.setPassword(encoder.encode("123456")); s.setNickname("t");
        when(userMapper.findByUsername("testuser")).thenReturn(s);
        User r = userService.login(loginDTO); assertNotNull(r); assertEquals("testuser", r.getUsername()); assertNull(r.getPassword());
    }
    @Test @DisplayName("login wrong pwd") void login_wrongPwd() {
        User s = new User(); s.setPassword(encoder.encode("correct"));
        when(userMapper.findByUsername("testuser")).thenReturn(s); loginDTO.setPassword("wrong");
        assertThrows(BusinessException.class, () -> userService.login(loginDTO));
    }
    @Test @DisplayName("login not found") void login_notFound() {
        when(userMapper.findByUsername("testuser")).thenReturn(null);
        assertThrows(BusinessException.class, () -> userService.login(loginDTO));
    }
    @Test @DisplayName("getById ok") void getById_ok() {
        User u = new User(); u.setId(1L); u.setUsername("testuser"); u.setPassword("h");
        when(userMapper.findById(1L)).thenReturn(u); User r = userService.getById(1L); assertEquals("testuser", r.getUsername()); assertNull(r.getPassword());
    }
    @Test @DisplayName("getById 404") void getById_404() {
        when(userMapper.findById(999L)).thenReturn(null); assertThrows(BusinessException.class, () -> userService.getById(999L));
    }
    @Test @DisplayName("update profile") void update_ok() {
        User u = new User(); u.setId(1L); u.setPassword("h"); when(userMapper.findById(1L)).thenReturn(u);
        when(userMapper.update(any(User.class))).thenReturn(1);
        UserUpdateDTO d = new UserUpdateDTO(); d.setNickname("nn"); d.setPhone("139");
        User r = userService.updateProfile(1L, d); assertEquals("nn", r.getNickname()); assertNull(r.getPassword()); verify(userMapper).update(any(User.class));
    }
}
