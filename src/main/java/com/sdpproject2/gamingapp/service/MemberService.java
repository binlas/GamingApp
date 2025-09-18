package com.sdpproject2.gamingapp.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sdpproject2.gamingapp.config.BusinessException;
import com.sdpproject2.gamingapp.config.ResourceNotFoundException;
import com.sdpproject2.gamingapp.entity.Member;
import com.sdpproject2.gamingapp.repository.MemberRepository;

@Service
public class MemberService {
	
		private static final Logger log = LoggerFactory.getLogger(MemberService.class);

		@Autowired
		private MemberRepository repo;
		
		public Member create(Member member) {
			log.info("Adding member: {}", member.getName());
			member.setId(null);
			validate(member);
			Member savedMember = repo.save(member);		
			return savedMember;
		}
		public List<Member> findAll() {
			log.info("Finding All Member");
			List<Member> members = repo.findAll();
			return members;
		}
		public Member findById(String id) {
			log.info("Finding Member By id {}", id);
			Optional<Member> optionalMember = repo.findById(id);
			if(optionalMember.isEmpty()) {
				log.error("Attempted to find non-existing member id: " + id);
				throw new ResourceNotFoundException("Member not found: " + id);
			}
			
			return optionalMember.get();
		}
		public Member update(String id, Member member) {
			Optional<Member> optionalMember = repo.findById(id);
			if(optionalMember.isEmpty()) {
				log.error("Attempted to update non-existing member id: " + id);
				throw new ResourceNotFoundException("Member not found: " + id);
			}
			log.info("Updating member By id {}", id);
			Member oldMember = optionalMember.get();
			oldMember.setName(member.getName());
			oldMember.setPhone_number(member.getPhone_number());
			oldMember.setBalance(member.getBalance());
			//
			Member updatedMember = repo.save(oldMember);
			return updatedMember;
		}
		public boolean delete(String id) { 
			Optional<Member> optionalMember = repo.findById(id);
			if(optionalMember.isEmpty()) {
				log.error("Attempted to delete non-existing member id: " + id);
				throw new ResourceNotFoundException("Member not found: " + id);
			}
			log.info("Deleting Member By id {}", id);
			repo.deleteById(id);
			return true;
		}
		
		private void validate(Member member) {
	        if (member.getBalance() < 0) { 
	        	log.error("Balance cannot be negative");
	        	throw new BusinessException("Balance cannot be negative");
	        }
	    }
	}

