package org.wg.com.login.vo;

import lombok.Data;

@Data
public class RegisterVo {
    private String username;
    private String password;
    private String name;
    private Integer type; // 1:Admin 2:Teacher 3:Student
    private String phone;
}
