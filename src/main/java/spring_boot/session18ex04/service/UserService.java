package spring_boot.session18ex04.service;

import spring_boot.session18ex04.model.entity.User;

public interface UserService {
    User updateRole(Long id, String role);
    User getCurrentUser();
}
