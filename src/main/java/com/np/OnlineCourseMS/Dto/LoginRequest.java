package com.np.OnlineCourseMS.Dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest (
        @NotBlank(message = "Fill Username")
        String username,
        @NotBlank(message = "Fill Password")
        String password){
}
