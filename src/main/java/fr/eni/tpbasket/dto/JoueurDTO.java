package fr.eni.tpbasket.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JoueurDTO(@NotBlank @Size(min = 2, max = 30) String nomJoueur,
                        @NotBlank @Size(min = 2, max = 30) String prenomJoueur,
                        @Email String email,
                        int noEquipe)
{

}
