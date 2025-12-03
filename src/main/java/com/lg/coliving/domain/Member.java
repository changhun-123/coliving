package com.lg.coliving.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Member")  // DB 테이블 이름
public class Member {

    @Id
    @Column(name = "member_id")
    private Long memberId;   // NUMBER → Long

    private String password;
    private String name;
    private String phone;
    private String email;

    @Column(name = "member_type")
    private String memberType;  // resident, admin 등
}
