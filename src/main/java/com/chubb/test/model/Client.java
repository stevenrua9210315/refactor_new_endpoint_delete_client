package com.chubb.test.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "client")
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;

	@Column(nullable = false, length = 100)
	String firstName;

	@Column(nullable = false, length = 100)
	String lastName;

	@Column(nullable = false, length = 100)
	String surname;

	@Column(nullable = false, length = 100)
	String phone;
}
