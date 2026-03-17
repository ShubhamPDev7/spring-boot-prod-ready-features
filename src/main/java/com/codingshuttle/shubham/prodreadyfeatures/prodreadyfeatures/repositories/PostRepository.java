package com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.repositories;


import com.codingshuttle.shubham.prodreadyfeatures.prodreadyfeatures.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<PostEntity, Long> {


}
