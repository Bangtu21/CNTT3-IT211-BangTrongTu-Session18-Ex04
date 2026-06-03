package spring_boot.session18ex04.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import spring_boot.session18ex04.model.dto.UpdateRoleRequest;
import spring_boot.session18ex04.model.entity.User;
import spring_boot.session18ex04.repository.UserRepository;
import spring_boot.session18ex04.service.impl.UserServiceImpl;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceImpl userService;
    private final UserRepository userRepository;

    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public User updateRole(@PathVariable Long id, @RequestBody UpdateRoleRequest request) {
        return userService.updateRole(id, request.getRole());
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public User me() {
        return userService.getCurrentUser();
    }
}
