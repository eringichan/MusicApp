package com.example.demo.entity;

import lombok.Data;

@Data
public class Song {
	
	private Long id;
	private String title;
	private String artist;
	private String url;
	private String mood;
	private int weight;

}
