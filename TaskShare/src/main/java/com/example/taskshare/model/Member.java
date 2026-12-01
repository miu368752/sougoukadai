package com.example.taskshare.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Member implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer id;
	private String displayName;
	private String email;
	private Integer teamId;
	private String teamName;
}
