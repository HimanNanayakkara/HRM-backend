package iil.learning.hrm.auth.security;

import iil.learning.hrm.user.repo.UserRepo;
import iil.learning.hrm.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User user = userRepo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("User not Found"));
        System.out.println("DB password: " + user.getPassword());
        System.out.println("DB password length: " + user.getPassword().length());
        return new CustomUserDetails(user);

    }
}
