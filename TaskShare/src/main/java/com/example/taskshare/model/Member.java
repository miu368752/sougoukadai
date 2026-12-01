package com.example.taskshare.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Member  {
	private Integer id;
	private String displayName;
	private String email;
	private Integer teamId;
	private String teamName;
}
