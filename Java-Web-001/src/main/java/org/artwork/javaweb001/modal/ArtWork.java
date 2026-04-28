package org.artwork.javaweb001.modal;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Data
public class ArtWork {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Tên tác phẩm không được để trống")
    private String title;
    @NotBlank(message = "Tên tác giả không được để trống")
    private String artist;
    @FutureOrPresent(message = "Ngày không được thấp hơn ngày hiện tại")
    private LocalDate date;
}
