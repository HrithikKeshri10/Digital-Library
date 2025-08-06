package com.example.digitallibrary.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

public class BookCreationResponse {

    private String bookNo;
    private String bookName;
}
