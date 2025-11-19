package com.cujae.library.security.controller;

import com.cujae.library.security.dto.AssignRoleRequest;
import com.cujae.library.security.dto.UserRoleDto;
import com.cujae.library.security.service.UserRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/security/users")
public class UserRoleController {

    private final UserRoleService service;

    @GetMapping("/{userId}/roles")
    public List<UserRoleDto> listByUser(@PathVariable Long userId) {
        return service.listByUser(userId);
    }

    @PostMapping("/{userId}/roles")
    @ResponseStatus(HttpStatus.CREATED)
    public UserRoleDto assign(@PathVariable Long userId, @RequestBody AssignRoleRequest req) {
        return service.assign(userId, req);
    }

    @DeleteMapping("/{userId}/roles/{roleId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void revoke(@PathVariable Long userId, @PathVariable Long roleId) {
        service.revoke(userId, roleId);
    }

    @PostMapping("/{userId}/roles/{roleId}/active")
    public UserRoleDto setActive(@PathVariable Long userId,
                                 @PathVariable Long roleId,
                                 @RequestParam boolean value) {
        return service.setActive(userId, roleId, value);
    }
}