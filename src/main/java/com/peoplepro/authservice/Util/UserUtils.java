package com.peoplepro.authservice.Util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.peoplepro.authservice.Enum.UserRole;
import com.peoplepro.authservice.Util.DataModel.UserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Map;

public class UserUtils {

    public static UserDetails getuser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDetails  user = null;
        if (authentication != null && authentication.getDetails() != null) {
            Object credentials = authentication.getDetails();
            if (credentials instanceof Map<?,?>) {
                ObjectMapper objectMapper = new ObjectMapper();
                user = objectMapper.convertValue(credentials, UserDetails.class);
            }
        }
        return user;
    }

    public static Long getUserIdFromSpringContext(){
        UserDetails userDetails = getuser();
        if(userDetails != null) {
            return userDetails.getUserId();
        }
        return null;
    }

    public static String getUserNameFromSpringContext(){
        UserDetails userDetails = getuser();
        if(userDetails != null){
            return userDetails.getUserName();
        }
        return null;
    }

    public static boolean getIsTeamLeadFromSpringContext(){
        UserDetails userDetails = getuser();
        if(userDetails != null){
            return UserRole.valueOf(userDetails.getUserRole()).equals(UserRole.TEAM_LEAD);
        }
        return false;
    }

    public static String getUserRoleFromSpringContext(){
        UserDetails userDetails = getuser();
        if(userDetails != null){
            return userDetails.getUserRole();
        }
        return "";
    }


}
