package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Song;
import com.example.demo.mapper.SongMapper;

@Controller
public class MoodController {

	@Autowired
	private SongMapper songMapper;
	
	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/shuffle")
	public String shuffle(@RequestParam String mood, Model model) {
		
        // 1曲ランダム取得（Mapper呼び出し）
        Song song = songMapper.selectRandomByMood(mood);
        
        String embedUrl = song.getUrl() + "?autoplay=1&mute=1&enablejsapi=1";
        model.addAttribute("song", song);
        model.addAttribute("embedUrl", embedUrl);

        // .html表示
		return "nowplaying";

	}
	
	@GetMapping("/songs")
	public String songList(Model model) {
		List<Song> songs = songMapper.findAll();
		model.addAttribute("songs",songs);
		return "songs";
	}

}
