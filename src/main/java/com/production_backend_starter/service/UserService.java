package com.production_backend_starter.service;

import com.production_backend_starter.entity.User;
import com.production_backend_starter.handler.exeption.ConflictException;
import com.production_backend_starter.handler.exeption.NotFoundException;
import com.production_backend_starter.payload.admin.request.UserDto;
import com.production_backend_starter.repository.UserRepository;
import com.production_backend_starter.responseObject.AllApiResponse;
import com.production_backend_starter.service.filter.user.UserFilter;
import com.production_backend_starter.service.mapper.UserMapper;
import com.production_backend_starter.utill.MessageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final UserMapper mapper;
    private final MessageUtil messageUtil;

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> create(UserDto.CreatetionDto userDto) {
        validateUserUniqueness(userDto);

        User user = mapper.map2Entity(userDto);
        if (Objects.nonNull(userDto.password())) {
            user.setPassword(passwordEncoder.encode(userDto.password()));
        }
        userRepository.save(user);
        return AllApiResponse.createResponse(messageUtil.getMessage("info.success.created"), mapper.map2DTO(user));
    }

    private void validateUserUniqueness(UserDto.CreatetionDto userDto) {
        userRepository.findByUsernameAndDeletedFalse(userDto.username())
                .ifPresent(u -> {
                    log.error("Username already exists: {}", userDto.username());
                    throw new ConflictException(messageUtil.getMessage("warning.exist.already.username"), 409001);
                });
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> update(Long id, UserDto.CreatetionDto userDto) {
        userRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> {
                    log.error("User not found with id: {}", id);
                    return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                });

        validateUserUniqueness(id, userDto);

        User user = mapper.map2Entity(userDto);
        user.setId(id);
        if (Objects.nonNull(userDto.password())) {
            user.setPassword(passwordEncoder.encode(userDto.password()));
        }
        userRepository.save(user);
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success.updated"), mapper.map2DTO(user));
    }

    private void validateUserUniqueness(Long id, UserDto.CreatetionDto userDto) {
        userRepository.findByUsernameNotId(userDto.username(), id)
                .ifPresent(u -> {
                    log.error("Username already exists: {}", userDto.username());
                    throw new ConflictException(messageUtil.getMessage("warning.exist.already.username"), 409001);
                });
    }

    public HttpEntity<?> getById(Long id) {
        return AllApiResponse.successResponse("User retrieved successfully",
                mapper.map2DTO(userRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() -> {
                            log.error("User not found with id: {}", id);
                            return new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                        })));
    }

    public HttpEntity<?> getAll(UserFilter filter) {
        return AllApiResponse.successResponse(messageUtil.getMessage("info.success"),
                userRepository.findAllByFilter(filter.getSearchKey(), filter.getUserType(), filter.pageable()),
                filter.getPage(), filter.getSize());
    }

    @Transactional(rollbackFor = Exception.class)
    public HttpEntity<?> delete(Long id) {
        userRepository.findByIdAndDeletedFalse(id)
                .ifPresentOrElse(user -> {
                            user.setDeleted(true);
                            userRepository.save(user);
                        },
                        () -> {
                            log.error("User not found with id: {}", id);
                            throw new NotFoundException(messageUtil.getMessage("warning.not.found.by.id", id), 404001);
                        });
        return AllApiResponse.deleteResponse(messageUtil.getMessage("info.success.deleted"));
    }
}