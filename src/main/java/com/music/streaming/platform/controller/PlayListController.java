package com.music.streaming.platform.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.music.streaming.platform.dto.PlayListRequest;
import com.music.streaming.platform.model.PlayList;
import com.music.streaming.platform.service.PlayListService;

@RestController
@RequestMapping("/music/platform/v1/playlists")
public class PlayListController {

    @Autowired

    private PlayListService playListService;


    @PostMapping
    public ResponseEntity<PlayList>createPlayList(@RequestBody PlayListRequest playListRequest){
           return ResponseEntity.status(HttpStatus.OK).body(playListService.createPlayList(playListRequest));
    }

    @GetMapping("/{artistId}")
    public ResponseEntity<PlayList>getPlayListById(@PathVariable ("artistId") Long id){
           
            PlayList playList=playListService.getPlayListById(id);

            if(playList==null){
                   return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok().body(playList);
    
    }

    @DeleteMapping("/{artistId}")
    public ResponseEntity<Void>deletePlayListById(@PathVariable("artistId") Long id)
    {
            playListService.deletePlayList(id);

            return ResponseEntity.noContent().build();
    }
}
