package com.cdac.nfcbusinesscard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "profiles")
public class Profile {
	@Id
	@Column(name = "id")
	@GeneratedValue(generator = "increment")
	Long id;
	
	
}
