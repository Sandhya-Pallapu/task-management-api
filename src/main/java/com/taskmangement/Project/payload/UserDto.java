package com.taskmangement.Project.payload;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;
    private String name;
    private String email;

    // accepted in the request, not sent back in the response
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
}