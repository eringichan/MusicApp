package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.entity.Song;

@Mapper
public interface SongMapper {
	void insert(Song song);
	Song selectRandomByMood(String mood);
	
	List<Song> findAll();
	
	
	 
	 

}
