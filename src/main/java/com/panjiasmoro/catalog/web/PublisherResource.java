package com.panjiasmoro.catalog.web;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.panjiasmoro.catalog.dto.PublisherCreateRequestDTO;
import com.panjiasmoro.catalog.dto.PublisherDetailResponseDTO;
import com.panjiasmoro.catalog.dto.PublisherListRecordDTO;
import com.panjiasmoro.catalog.dto.PublisherListResponseDTO;
import com.panjiasmoro.catalog.dto.PublisherUpdateRequestDTO;
import com.panjiasmoro.catalog.service.PublisherService;

import lombok.RequiredArgsConstructor;

// @Controller
// @RequestMapping("/v1/publishers")
// public class PublisherResource {

//     @GetMapping
//     // untuk memberitahukan yang direturn bukan view melainkan response data atau
//     // json
//     @ResponseBody
//     // penggunaan dto cara lama
//     // public PublisherListResponseDTO hello() {
//     // PublisherListResponseDTO dto = new PublisherListResponseDTO();
//     // dto.setId(1L);
//     // dto.setName("Manning publications");

//     // return dto;
//     // }

//     // penggunaan dto cara baru
//     public PublisherListRecordDTO hello() {
//         return new PublisherListRecordDTO(1L, "Running Applications DTO");
//     }

// }

@RequiredArgsConstructor
// dengan anotasi @RestController kita tidak perlu lagi menambakan @ResponseBody
@RestController
@RequestMapping("/v1/publishers")
public class PublisherResource {

    private final PublisherService publisherService;

    @GetMapping
    // ResponseEntity untuk menampilkan header, 2xx, 4xx dll
    public ResponseEntity<PublisherListRecordDTO> hello() {
        return ResponseEntity.accepted().body(new PublisherListRecordDTO(1L, "Running Applications DTO"));
    }

    @PostMapping
    public ResponseEntity<Void> createNewPublisher(@RequestBody PublisherCreateRequestDTO dto) {
        publisherService.createPublisher(dto);
        return ResponseEntity.created(URI.create("/v1/publishers")).build();
    }

    @GetMapping("{id}")
    public ResponseEntity<PublisherDetailResponseDTO> findPublisherDetail(@PathVariable Long id) {
        PublisherDetailResponseDTO dto = publisherService.findPublisherDetail(id);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> updatePublisher(@PathVariable Long id, @RequestBody PublisherUpdateRequestDTO dto) {
        publisherService.updatedPublisher(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }

}
