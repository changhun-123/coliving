package com.lg.coliving.service.impl;

import com.lg.coliving.domain.Member;
import com.lg.coliving.repository.MemberRepository;
import com.lg.coliving.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public Member login(Long memberId, String password) {
    return memberRepository.findById(memberId)
            .filter(m -> m.getPassword().equals(password))
            .orElse(null);
}

}
