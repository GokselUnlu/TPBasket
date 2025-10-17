package fr.eni.tpbasket.bo;

import java.util.Objects;

public class Utilisateur {

    private int noUtilisateur;
    private String login;
    private String password;

    public Utilisateur(int noUtilisateur, String login, String password) {
        this.noUtilisateur = noUtilisateur;
        this.login = login;
        this.password = password;
    }

    public int getNoUtilisateur() {
        return noUtilisateur;
    }

    public void setNoUtilisateur(int noUtilisateur) {
        this.noUtilisateur = noUtilisateur;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Utilisateur that = (Utilisateur) o;
        return noUtilisateur == that.noUtilisateur && Objects.equals(login, that.login) && Objects.equals(password, that.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noUtilisateur, login, password);
    }


}
