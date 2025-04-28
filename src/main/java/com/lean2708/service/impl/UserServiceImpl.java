package com.lean2708.service.impl;

import com.lean2708.common.UserStatus;
import com.lean2708.controller.request.UserCreationRequest;
import com.lean2708.controller.request.UserPasswordRequest;
import com.lean2708.controller.request.UserUpdateRequest;
import com.lean2708.controller.response.UserPageResponse;
import com.lean2708.controller.response.UserResponse;
import com.lean2708.exception.InvalidDataException;
import com.lean2708.exception.ResourceNotFoundException;
import com.lean2708.model.AddressEntity;
import com.lean2708.model.UserEntity;
import com.lean2708.repository.AddressRepository;
import com.lean2708.repository.UserRepository;
import com.lean2708.service.EmailService;
import com.lean2708.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RequiredArgsConstructor
@Slf4j(topic = "USER-SERVICE")
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;


    @Override
    public UserPageResponse findAll(String keyword, String sort, int page, int pageSize) {
        // Sort
        Sort.Order order = new Sort.Order(Sort.Direction.ASC, "id");
        if(StringUtils.hasLength(sort)){
            Pattern pattern = Pattern.compile("(\\w+?)(:)(.*)");  // field:(asc | desc)
            Matcher matcher = pattern.matcher(sort);
            if(matcher.find()){
                String columName = matcher.group(1);
                if(matcher.group(3).equalsIgnoreCase("asc")){
                    order = new Sort.Order(Sort.Direction.ASC, columName);
                }else{
                    order = new Sort.Order(Sort.Direction.ASC, columName);
                }
            }
        }

        // XU ly mac dinh bat dau voi page = 1
        int pageNo = 0;
        if(page > 0){
            pageNo = page - 1;
        }

        Pageable pageable = PageRequest.of(pageNo, pageSize, Sort.by(order));

        Page<UserEntity> entityPage = null;

        // Search
        if(StringUtils.hasLength(keyword)){
            keyword = "%" + keyword.toLowerCase() + "%";
            entityPage = userRepository.searchByKeyword(keyword, pageable);
        }else{
            entityPage = userRepository.findAll(pageable);
        }

        return getUserPageResponse(page,pageSize, entityPage);
    }

    @Override
    public UserResponse findById(Long id) {
        UserEntity user = getUserEntity(id);

        log.info("Find User By Id : {}", id);

        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .gender(user.getGender())
                .birthday(user.getBirthday())
                .username(user.getUsername())
                .email(user.getEmail())
                .phone(user.getPhone())
                .build();
    }

    @Override
    public UserResponse findByUsername(String username) {
        return null;
    }

    @Override
    public UserResponse findByEmail(String email) {
        return null;
    }

    @Transactional
    @Override
    public Long save(UserCreationRequest request) {
        log.info("Saving User : {}", request);

        UserEntity userByUsername = userRepository.findByUsername(request.getUsername());

        if(userByUsername != null){
            throw new InvalidDataException("Username already exists");
        }

        UserEntity userByEmail = userRepository.findByEmail(request.getEmail());
        if(userByEmail != null){
            throw new InvalidDataException("Email already exists");
        }

        UserEntity user = new UserEntity();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setBirthday(request.getBirthday());
        user.setType(request.getType());

        userRepository.save(user);

        if(user.getId() != null){
            List<AddressEntity> addressEntityList = new ArrayList<>();
            request.getAddresses().forEach(address ->{
                AddressEntity addressEntity = new AddressEntity();
                addressEntity.setApartmentNumber(address.getApartmentNumber());
                addressEntity.setFloor(address.getFloor());
                addressEntity.setBuilding(address.getBuilding());
                addressEntity.setStreetNumber(address.getStreetNumber());
                addressEntity.setStreet(address.getStreet());
                addressEntity.setCity(address.getCity());
                addressEntity.setCountry(address.getCountry());
                addressEntity.setAddressType(address.getAddressType());

                addressEntityList.add(addressEntity);
            });
            addressRepository.saveAll(addressEntityList);
            log.info("Save addresses: {}", addressEntityList);
        }
        // Send email verification
        try {
            emailService.emailVerification(request.getEmail(), request.getUsername());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return user.getId();
    }

    @Override
    public void update(UserUpdateRequest request) {
        log.info("Updating user: {}", request);

        // Get user by id
        UserEntity user = getUserEntity(request.getId());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setGender(request.getGender());
        user.setBirthday(request.getBirthday());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUsername(request.getUsername());

        userRepository.save(user);
        log.info("Updated user: {}", user);

        // save address
        List<AddressEntity> addresses = new ArrayList<>();

        request.getAddresses().forEach(address -> {
            AddressEntity addressEntity = addressRepository.findByUserIdAndAddressType(user.getId(), address.getAddressType());
            if (addressEntity == null) {
                addressEntity = new AddressEntity();
            }
            addressEntity.setApartmentNumber(address.getApartmentNumber());
            addressEntity.setFloor(address.getFloor());
            addressEntity.setBuilding(address.getBuilding());
            addressEntity.setStreetNumber(address.getStreetNumber());
            addressEntity.setStreet(address.getStreet());
            addressEntity.setCity(address.getCity());
            addressEntity.setCountry(address.getCountry());
            addressEntity.setAddressType(address.getAddressType());
            addressEntity.setUserId(user.getId());

            addresses.add(addressEntity);
        });

        // save addresses
        addressRepository.saveAll(addresses);
    }



    @Override
    public void changePassword(UserPasswordRequest request) {
        log.info("Changing password for user: {}", request);

        // Get user by id
        UserEntity user = getUserEntity(request.getId());
        if (request.getPassword().equals(request.getConfirmPassword())) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        userRepository.save(user);
        log.info("Changed password for user: {}", user);
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting user: {}", id);

        // Get user by id
        UserEntity user = getUserEntity(id);
        user.setStatus(UserStatus.INACTIVE);

        userRepository.save(user);
        log.info("Deleted user id: {}", id);
    }

    private UserEntity getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private static UserPageResponse getUserPageResponse(int page, int size, Page<UserEntity> userEntityList){
        List<UserResponse> userResponseList = userEntityList.stream()
                .map(userEntity -> UserResponse.builder()
                        .id(userEntity.getId())
                        .firstName(userEntity.getFirstName())
                        .lastName(userEntity.getLastName())
                        .gender(userEntity.getGender())
                        .birthday(userEntity.getBirthday())
                        .username(userEntity.getUsername())
                        .email(userEntity.getEmail())
                        .phone(userEntity.getPhone())
                        .build())
                .toList();

        UserPageResponse userPageResponse = new UserPageResponse();
        userPageResponse.setPageNumber(page);
        userPageResponse.setPageSize(size);
        userPageResponse.setTotalElements(userEntityList.getTotalElements());
        userPageResponse.setTotalPages(userEntityList.getTotalPages());
        userPageResponse.setUsers(userResponseList);

        return userPageResponse;
    }
}
