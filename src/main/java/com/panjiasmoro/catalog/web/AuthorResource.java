package com.panjiasmoro.catalog.web;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.panjiasmoro.catalog.dto.AuthorCreateRequestDTO;
import com.panjiasmoro.catalog.dto.AuthorDetailResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorListResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorUpdateRequestDTO;
import com.panjiasmoro.catalog.service.AuthorService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/authors")
public class AuthorResource {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<Void> createAuthor(@RequestBody AuthorCreateRequestDTO dto) {
        authorService.createAuthor(dto);
        return ResponseEntity.created(URI.create("/v1/authors")).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<AuthorDetailResponseDTO> findAuthorDetail(@PathVariable Long id) {
        AuthorDetailResponseDTO dto = authorService.findAuthor(id);
        return ResponseEntity.ok(dto);
    }

    // dengan menambahkan @RequestParam(required = false) request paramsnya opsional
    // http://localhost:8081/v1/authors
    // [atau]
    // http://localhost:8081/v1/authors?authorName
    @GetMapping
    public ResponseEntity<List<AuthorListResponseDTO>> findAuthorList(
            @RequestParam(required = false) String authorName) {
        List<AuthorListResponseDTO> dtoList = authorService.findAuthorList(authorName);
        return ResponseEntity.ok(dtoList);
    }

    @PutMapping("{authorId}")
    // artinya kita tidak mengirimkan bodyna, public ResponseEntity<Void>
    public ResponseEntity<Void> updateAuthor(@PathVariable Long authorId, @RequestBody AuthorUpdateRequestDTO dto) {
        authorService.updateAuthor(authorId, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{authorId}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long authorId) {
        authorService.deleteAuthor(authorId);
        return ResponseEntity.noContent().build();
    }

}
