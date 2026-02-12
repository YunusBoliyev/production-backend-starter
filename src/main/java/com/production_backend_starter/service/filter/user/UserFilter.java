package com.production_backend_starter.service.filter.user;

import com.production_backend_starter.entity.enums.UserType;
import com.production_backend_starter.service.filter.BasePage;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserFilter extends BasePage {

    private String searchKey;
    private UserType userType;

    public String getUserType(){
        return userType != null ? userType.name() : null;
    }
}
