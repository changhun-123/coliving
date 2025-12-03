package com.lg.coliving.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lg.coliving.domain.Member;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByMemberIdAndPassword(Long memberId, String password);
}
