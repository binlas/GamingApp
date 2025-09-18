package com.sdpproject2.gamingapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sdpproject2.gamingapp.entity.Member;
import com.sdpproject2.gamingapp.service.MemberService;

@RestController
@RequestMapping("/members")
@CrossOrigin("*")

public class MemberController {
	@Autowired
	private MemberService memberService;
	
	@PostMapping("/save")
	public Member save(@RequestBody Member member) {
		return memberService.create(member);
	}
	
	@GetMapping("/{id}")
	public Member findById(@PathVariable String id) {
		return memberService.findById(id);
	}
	
	@GetMapping("/all")
	public List<Member> findAll() {
		return memberService.findAll();
	}
	
	@PutMapping("/{id}")
	public Member updateMember(@RequestBody Member member, @PathVariable String id) {
		return memberService.update(id, member);
	}
	
	@DeleteMapping("/{id}")
	public boolean deleteMember(@PathVariable String id) {
		return memberService.delete(id);
	}
}
