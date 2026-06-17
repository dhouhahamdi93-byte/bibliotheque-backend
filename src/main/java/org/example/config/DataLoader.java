package org.example.config;

import org.example.entity.Book;
import org.example.entity.User;
import org.example.repository.BookRepository;
import org.example.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(BookRepository bookRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        System.out.println("🚀 DataLoader started...");

        if (bookRepository.count() == 0) {
            bookRepository.save(new Book("Le Petit Prince", "Antoine de Saint-Exupéry"));
            bookRepository.save(new Book("1984", "George Orwell"));
            bookRepository.save(new Book("Harry Potter", "J.K. Rowling"));
            System.out.println("✅ 3 livres créés");
        } else {
            System.out.println("📚 Des livres existent déjà, aucun ajout nécessaire");
        }

        // إنشاء مستخدم admin
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@library.com");
            admin.setFullName("Administrateur");
            admin.setRole(User.Role.ADMIN);
            userRepository.save(admin);
            System.out.println("✅ Admin créé: admin / admin123");
        } else {
            System.out.println("👤 Admin existe déjà");
        }

        // إنشاء مستخدم عادي
        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@library.com");
            user.setFullName("Utilisateur");
            user.setRole(User.Role.USER);
            userRepository.save(user);
            System.out.println("✅ User créé: user / user123");
        } else {
            System.out.println("👤 User existe déjà");
        }

        System.out.println("✅ DataLoader finished!");
    }
}