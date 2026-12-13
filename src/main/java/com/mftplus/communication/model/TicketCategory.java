package com.mftplus.communication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.Cascade;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ticket_categories")

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder

public class TicketCategory extends BaseEntity{


    //نام دسته بندی
    @Column(nullable = false, length = 150)
    private String name;

    //توضیحات دسته بندی
    @Column(length = 255)
    private String description;


    //لیست تیکت های این دسته بندی
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Ticket> tickets = new ArrayList<>();
}
