package com.panjiasmoro.catalog.service.impl;

import org.springframework.stereotype.Service;

import com.panjiasmoro.catalog.domain.Publisher;
import com.panjiasmoro.catalog.dto.PublisherCreateRequestDTO;
import com.panjiasmoro.catalog.dto.PublisherDetailResponseDTO;
import com.panjiasmoro.catalog.dto.PublisherUpdateRequestDTO;
import com.panjiasmoro.catalog.repository.PublisherRepository;
import com.panjiasmoro.catalog.service.PublisherService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository publisherRepository;

    @Override
    public void createPublisher(PublisherCreateRequestDTO dto) {
        // dto -> entity
        Publisher publisher = new Publisher();
        publisher.setName(dto.name());
        publisher.setDescription(dto.description());

        publisherRepository.save(publisher);
    }

    @Override
    public PublisherDetailResponseDTO findPublisherDetail(Long id) {
        // publisherRespositoy
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("publisher id not found"));

        // mapping ke DTO
        return new PublisherDetailResponseDTO(
                publisher.getId(),
                publisher.getName(),
                publisher.getDescription());
    }

    @Override
    public void updatedPublisher(Long id, PublisherUpdateRequestDTO dto) {
        // publisher by id
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("publisher id not found"));

        // update based on dto
        publisher.setName(dto.name());
        publisher.setDescription(dto.description());

        // save
        publisherRepository.save(publisher);
    }

    @Override
    public void deletePublisher(Long id) {
        publisherRepository.deleteById(id);
    }

}
