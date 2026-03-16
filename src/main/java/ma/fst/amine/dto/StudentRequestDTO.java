package ma.fst.amine.dto;

import jakarta.validation.constraints.*;

public record StudentRequestDTO(

        @NotBlank(message = "Le prénom est nécessaire")
        String firstName,

        @NotBlank(message = "Le nom est nécessaire")
        String lastName,

        @NotBlank(message = "L'email est nécessaire")
        @Email(message = "Format d'email invalide")
        String email,

        @NotBlank(message = "La filière est nécessaire")
        String major,

        @NotNull(message = "L'âge est nécessaire")
        @Min(value = 17, message = "L'âge minimal est 17")
        @Max(value = 100, message = "L'âge maximal est 100")
        Integer age
) {
}