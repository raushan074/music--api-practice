package com.music.streaming.platform.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.music.streaming.platform.dto.TrackRequest;
import com.music.streaming.platform.model.Track;
import com.music.streaming.platform.service.TrackService;

@RestController
@RequestMapping("/music/platform/v1/tracks")
public class TrackController {

    @Autowired
    private TrackService trackService;


    @PostMapping()
    public ResponseEntity<Track>createTrack(@RequestBody TrackRequest trackRequest){
           
        return ResponseEntity.ok().body(trackService.createTrack(trackRequest));
            
    }

    @GetMapping()
    public ResponseEntity<List<Track>>getAllTracks(){
           
        return ResponseEntity.ok().body(trackService.getAllTracks());
            
    }
   @GetMapping("/{trackId}")
    public ResponseEntity<Track>getTrackById(@PathVariable("trackId") Long id ){

        if(trackService.getTrackById(id)==null){
               return ResponseEntity.notFound().build();
        }
           
        return ResponseEntity.ok().body(trackService.getTrackById(id));
            
    }
    @PutMapping("/{trackId}")
    public ResponseEntity<Track>updateTrackById(@PathVariable ("trackId") Long id,   @RequestBody TrackRequest trackRequest){
           
        
        return ResponseEntity.ok().body(trackService.updateTrack(id, trackRequest));
    }

    @DeleteMapping("/{trackId}")
    public ResponseEntity<Void>deleteTrackById(@PathVariable("trackId") Long id){
           
          trackService.deleteTrack(id);

          return ResponseEntity.noContent().build();
    }
}
