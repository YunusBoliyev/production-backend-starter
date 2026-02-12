package com.production_backend_starter.annotation.validator;

import com.production_backend_starter.annotation.FieldTypeFile;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

public class FileTypeValidator implements ConstraintValidator<FieldTypeFile, MultipartFile> {

    private Long fileSize;

    private boolean notEmpty;

    private String[] extensions;

    @Override
    public boolean isValid(MultipartFile multipartFile, ConstraintValidatorContext constraintValidatorContext) {
        if (notEmpty && (multipartFile == null || multipartFile.isEmpty())) {
            addConstraintViolation("{validation.file.notEmpty}", constraintValidatorContext);
            return false;
        }

        if (multipartFile == null || multipartFile.isEmpty()) {
            return true;
        } else if (multipartFile.getSize() < fileSize) {
            if (this.extensions.length == 1 & this.extensions[0].equals("*")) {
                return true;
            }
            String contentType = multipartFile.getContentType();
            contentType = contentType.substring(contentType.indexOf('/') + 1);
            for (String extension : this.extensions) {
                if (extension.equals(contentType)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void initialize(FieldTypeFile constraintAnnotation) {
        this.fileSize = constraintAnnotation.size();
        this.notEmpty = constraintAnnotation.notEmpty();
        String extension = constraintAnnotation.extension();
        this.extensions = extension.split(",");
    }

    private void addConstraintViolation(String message, ConstraintValidatorContext ctx) {
        ctx.disableDefaultConstraintViolation();
        ctx.buildConstraintViolationWithTemplate(message).addConstraintViolation();

    }
}
