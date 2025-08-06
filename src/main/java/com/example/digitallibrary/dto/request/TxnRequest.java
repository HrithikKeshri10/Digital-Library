package com.example.digitallibrary.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder

public class TxnRequest {

    @NotBlank(message = "User email must not be blank")
    private String userEmail;

    @NotBlank(message = "Book number must not be blank")
    private String bookNo;
}
