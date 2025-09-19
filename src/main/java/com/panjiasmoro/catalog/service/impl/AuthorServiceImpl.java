package com.panjiasmoro.catalog.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.panjiasmoro.catalog.domain.Author;
import com.panjiasmoro.catalog.dto.AuthorCreateRequestDTO;
import com.panjiasmoro.catalog.dto.AuthorDetailResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorListResponseDTO;
import com.panjiasmoro.catalog.dto.AuthorUpdateRequestDTO;
import com.panjiasmoro.catalog.repository.AuthorRepository;
import com.panjiasmoro.catalog.service.AuthorService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    public void createAuthor(AuthorCreateRequestDTO dto) {
        System.out.println("Received DTO: " + dto);

        if (dto.birthDate() == null) {
            throw new IllegalArgumentException("birthDate tidak boleh null");
        }
        // dto -> Author
        Author author = new Author();
        author.setName(dto.name());
        author.setBirthPlace(dto.birthPlace());
        author.setBirthDate(LocalDate.ofEpochDay(dto.birthDate()));
        author.setDescription(dto.description());

        // save authorRespository
        authorRepository.save(author);
    }

    @Override
    public AuthorDetailResponseDTO findAuthor(Long id) {
        // mengambil data dari database
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("author id not found"));

        // dimappingkan ke dto
        return new AuthorDetailResponseDTO(
                author.getId(),
                author.getName(),
                author.getBirthPlace(),
                author.getBirthDate().toEpochDay(),
                author.getDescription());
    }

    @Override
    public List<AuthorListResponseDTO> findAuthorList(String name) {
        // if name -> empty -> return all list
        // if name - have value -> return based on query
        // ? 'jika kosong' : 'jika tidak kosong'
        name = !StringUtils.hasText(name) ? "%" : name + "%";
        List<Author> authorList = authorRepository.findAllByNameLikeIgnoreCase(name);
        List<AuthorListResponseDTO> dtoList = authorList.stream().map(data -> {
            return new AuthorListResponseDTO(data.getId(), data.getName());
        }).collect(Collectors.toList());

        return dtoList;
    }

    @Override
    public void updateAuthor(Long id, AuthorUpdateRequestDTO dto) {
        // retrieve from database
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("author id not found"));

        // update from dto
        author.setName(dto.name());
        author.setBirthPlace(dto.birthPlace());
        author.setBirthDate(LocalDate.ofEpochDay(dto.birthDate()));
        author.setDescription(dto.description());
        authorRepository.save(author);
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

}
