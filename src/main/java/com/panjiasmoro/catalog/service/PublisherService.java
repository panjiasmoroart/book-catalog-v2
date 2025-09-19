package com.panjiasmoro.catalog.service;

import com.panjiasmoro.catalog.dto.PublisherCreateRequestDTO;
import com.panjiasmoro.catalog.dto.PublisherDetailResponseDTO;
import com.panjiasmoro.catalog.dto.PublisherUpdateRequestDTO;

public interface PublisherService {

    public void createPublisher(PublisherCreateRequestDTO dto);

    public PublisherDetailResponseDTO findPublisherDetail(Long id);

    public void updatedPublisher(Long id, PublisherUpdateRequestDTO dto);

    public void deletePublisher(Long id);

}
