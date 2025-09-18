package com.sdpproject2.gamingapp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sdpproject2.gamingapp.entity.Member;

@Repository
public interface MemberRepository extends MongoRepository<Member, String> {
	
}
