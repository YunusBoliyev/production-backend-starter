package com.production_backend_starter.service.filter;

import com.production_backend_starter.handler.exeption.PageSizeException;
import com.production_backend_starter.utill.AppConstants;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Getter
@Setter
public class BasePage {

    private Integer page = Integer.valueOf(AppConstants.DEFAULT_PAGE_NUMBER);
    private Integer size = Integer.valueOf(AppConstants.DEFAULT_PAGE_SIZE);

    public Pageable pageable() {
        validatePageAndSize(page - 1, size);
        return PageRequest.of(page - 1, size);
    }

    public void validatePageAndSize(int page, int size) {
        if (page < 0) {
            throw new PageSizeException("Invalid Page number. Page number must not be less than zero!");
        } else if (size < 0) {
            throw new PageSizeException("Invalid Page size. Page number must not be less zero!");
        } else if (size > AppConstants.MAX_PAGE_SIZE) {
            throw new PageSizeException("Invalid Page size. Page size must not be less than zero!");
        }
    }
}
