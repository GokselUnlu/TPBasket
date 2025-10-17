package fr.eni.tpbasket.Security;

import fr.eni.tpbasket.bo.Utilisateur;
import fr.eni.tpbasket.dal.UtilisateurDAO;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BasketUserDetailsService implements UserDetailsService {

    private UtilisateurDAO daoUtilisateur;

    public BasketUserDetailsService(UtilisateurDAO daoUtilisateur) {
        this.daoUtilisateur = daoUtilisateur;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{

        Optional<Utilisateur> utilisateurOpt = daoUtilisateur.getUtilisateurByUsername(username);

        if(utilisateurOpt.isEmpty()){
            throw new UsernameNotFoundException("Username " + username + " not found");
        }

        UserDetails userDetails = null;

        userDetails = User.builder()
                .username(username)
                .password(utilisateurOpt.get().getPassword())
                .build();

        return userDetails;
    }


}
