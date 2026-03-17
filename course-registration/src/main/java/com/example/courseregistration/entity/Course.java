package com.example.courseregistration.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "course")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "image")
    private String image;

    @Column(name = "credits", nullable = false)
    private Integer credits;

    @Column(name = "lecturer", nullable = false)
    private String lecturer;

    // ✅ FIX: LAZY → EAGER
    // LAZY = chỉ load khi gọi, nhưng Thymeleaf render ngoài session → lỗi
    // EAGER = load category ngay khi load course → an toàn
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private Category category;
}