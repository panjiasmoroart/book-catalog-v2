package com.panjiasmoro.catalog.service.impl;

import org.springframework.stereotype.Service;

import com.panjiasmoro.catalog.config.ApplicationProperties;
import com.panjiasmoro.catalog.domain.Author;
import com.panjiasmoro.catalog.service.GreetingService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class GreetingServiceImpl implements GreetingService {

    private ApplicationProperties applicationProperties;

    @Override
    public String sayGreeting() {
        Author author = new Author();
        author.setId(1L);
        author.setName("Karen Armstrong");
        author.setDescription("test description");
        return applicationProperties.getWelcomeText() + "; Your TimeZone :" + applicationProperties.getTimezone()
                + "; your currency:" + applicationProperties.getCurrency();
    }

}
