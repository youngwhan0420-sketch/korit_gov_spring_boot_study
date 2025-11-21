package com_korit.kor_it_gov_spring_boot.service;

import com_korit.kor_it_gov_spring_boot.dto.request.AddMemberReqDto;
import com_korit.kor_it_gov_spring_boot.entity.Member;
import com_korit.kor_it_gov_spring_boot.repository.MemberRepository;

import java.util.List;

public class Memberservice {
    private static Memberservice instance;
    private MemberRepository memberRepository;

    //동적인 요소가 없는 정적 웹페이지
    private Memberservice() {
        memberRepository = MemberRepository.getInstance();
    }

    public static Memberservice getInstance() {
        if (instance == null) {
            instance = new Memberservice();
        }
        return instance;
    }

    public boolean isDuplicatedName(String name) {
        Member member = memberRepository.findMemberByname(name);
        return member != null;
    }
        public void addMember (AddMemberReqDto addMemberReqDto){
            memberRepository.addMember(addMemberReqDto.toEntity());
        }

        public List<Member> getMembersAll(){
            return memberRepository.getMemberAllList();
        }
}