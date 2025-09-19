package com.panjiasmoro.catalog.service;

import java.util.List;

import com.panjiasmoro.catalog.dto.AuthorCreateRequestDTO;
import com.panjiasmoro.catalog.dto.AuthorDetailResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorListResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorUpdateRequestDTO;

public interface AuthorService {

    public void createAuthor(AuthorCreateRequestDTO dto);

    public AuthorDetailResponseDTO findAuthor(Long id);

    public List<AuthorListResponseDTO> findAuthorList(String name);

    public void updateAuthor(Long id, AuthorUpdateRequestDTO dto);

    public void deleteAuthor(Long id);

}
