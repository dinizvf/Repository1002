package com.sistemaPetshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import sistemaPetshop.entities.Pet;

public interface PetRepository extends JpaRepository<Pet, Long> {

}
