package com.example.artworkmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "artworks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Artwork {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên tác phẩm không được để trống")
    @Size(min = 5, max = 150, message = "Tên tác phẩm phải từ 5 đến 150 ký tự")
    @Column(nullable = false, length = 150)
    private String title;

    @NotBlank(message = "Tên họa sĩ không được để trống và không được chứa khoảng trắng")
    @Pattern(regexp = "\\S+", message = "Tên họa sĩ không được chứa khoảng trắng")
    @Column(nullable = false, length = 100)
    private String artist;

    @NotNull(message = "Ngày sáng tác không được để trống")
    @PastOrPresent(message = "Ngày sáng tác không được là ngày trong tương lai")
    @Column(nullable = false)
    private LocalDate date;
}
