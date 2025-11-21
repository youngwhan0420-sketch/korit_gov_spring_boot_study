package com_korit.kor_it_gov_spring_boot.repository;

import com_korit.kor_it_gov_spring_boot.entity.Member;

import java.util.ArrayList;
import java.util.List;

public class MemberRepository {
    private static MemberRepository instance;
    private List<Member> memberList;

    private MemberRepository() {
        memberList = new ArrayList<>();
    }

    public static MemberRepository getInstance() {
        if(instance == null) {
            instance = new MemberRepository();
        }
        return instance;
    }
    public Member findMemberByname(String name) {
        return memberList.stream()
                .filter(member -> member.getName().equals(name))
                .findFirst()
                .orElse(null);
    }
    public void addMember(Member member) {
        member.setMemberId(memberList.size() + 1);
        memberList.add(member);
    }
    public List<Member> getMemberAllList() {
        return memberList;
    }
}
