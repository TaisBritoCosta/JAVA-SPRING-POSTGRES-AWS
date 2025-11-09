package com.eventostec.api.domain.coupom;

import com.eventostec.api.domain.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Table(name = "coupon")
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue
    private UUID id;
    private String code;
    private Integer discount;
    private Date valid;

    //1 evento pode ter varios cupons e 1 cupom só pode ter um evento
    @ManyToOne
    //Quando faço o join, faço por esse campo abaixo
    @JoinColumn(name = "event_id")
    private Event event;


}
