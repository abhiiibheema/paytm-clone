package com.abhi.paytm.mapper;


import com.abhi.paytm.dto.SignUpRequest;
import com.abhi.paytm.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User mapSignUpRequesttoUser(SignUpRequest user);
}
