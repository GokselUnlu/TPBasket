package fr.eni.tpbasket.exceptions;

public class EquipeDejaExistante extends RuntimeException {
    public EquipeDejaExistante(String message) {
        super(message);
    }
}
