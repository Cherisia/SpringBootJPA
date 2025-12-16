package com.cherisia.sb.controller;

import com.cherisia.sb.dto.CharacterCreateRequest;
import com.cherisia.sb.dto.CharacterResponse;
import com.cherisia.sb.service.CharacterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/characters")
@RequiredArgsConstructor
public class CharacterController {

    private final CharacterService characterService;

    @PostMapping
    public ResponseEntity<CharacterResponse> createCharacter(@RequestBody @Valid CharacterCreateRequest request) {
        CharacterResponse characterResponse = characterService.createCharacter(request);
        return new ResponseEntity<>(characterResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<String> get() {
        return ResponseEntity.ok("api running");
    }
}
