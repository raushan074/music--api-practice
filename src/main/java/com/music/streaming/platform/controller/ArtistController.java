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

import com.music.streaming.platform.dto.ArtistRequest;
import com.music.streaming.platform.model.Artist;
import com.music.streaming.platform.service.ArtistService;

import lombok.Delegate;

@RestController
@RequestMapping("/music/platform/v1/artists")
public class ArtistController {

    @Autowired
    ArtistService artistService;


      @PostMapping()
      public ResponseEntity<Artist>createArtist(@RequestBody ArtistRequest artistRequest){
           
           return ResponseEntity.status(200).body(artistService.createArtist(artistRequest));
      }

      @GetMapping()
      public  ResponseEntity<List<Artist>>getAllArtist(){
           
           return ResponseEntity.status(200).body(artistService.getAllArtists());
      }

      @GetMapping("/{artistId}")
      public ResponseEntity<Artist>findArtistById(@PathVariable("artistId") Long id){
           
           return ResponseEntity.ok().body(artistService.getArtistById(id));
      }

      @PutMapping("/{artistId}")

      public ResponseEntity<Artist>updateArtistById(@PathVariable("artistId") Long id, @RequestBody ArtistRequest artistRequest){

           return ResponseEntity.ok().body(artistService.updateArtist(id, artistRequest));
      }

      @DeleteMapping("/{artistId}")
      public ResponseEntity<Void>deleteArtistById(@PathVariable("artistId") Long id){
             
          artistService.deleteArtist(id);

          return ResponseEntity.noContent().build();
      }


}
