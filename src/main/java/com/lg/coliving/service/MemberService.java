package com.lg.coliving.service;

import com.lg.coliving.domain.Member;

public interface MemberService {
    Member login(Long memberId, String password);
}
