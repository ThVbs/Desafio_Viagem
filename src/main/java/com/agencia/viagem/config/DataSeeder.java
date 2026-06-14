package com.agencia.viagem.config;

import com.agencia.viagem.model.Perfil;
import com.agencia.viagem.model.Usuario;
import com.agencia.viagem.repository.PerfilRepository;
import com.agencia.viagem.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UsuarioRepository usuarioRepository, 
                      PerfilRepository perfilRepository, 
                      PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verifica se já existem perfis cadastrados para não duplicar dados
        if (perfilRepository.count() == 0) {
            
            // 1. Criando os perfis de acesso (Roles)
            Perfil adminPerfil = new Perfil();
            adminPerfil.setNome("ROLE_ADMIN");
            perfilRepository.save(adminPerfil);

            Perfil userPerfil = new Perfil();
            userPerfil.setNome("ROLE_USER");
            perfilRepository.save(userPerfil);

            // 2. Criando o usuário Administrador
            Usuario admin = new Usuario();
            admin.setLogin("admin@agencia.com");
            // A senha "123456" será criptografada e salva no banco
            admin.setSenha(passwordEncoder.encode("123456")); 
            admin.setPerfis(List.of(adminPerfil));
            usuarioRepository.save(admin);

            // 3. Criando o usuário Cliente (Comum)
            Usuario cliente = new Usuario();
            cliente.setLogin("cliente@agencia.com");
            // A senha "123456" será criptografada e salva no banco
            cliente.setSenha(passwordEncoder.encode("123456"));
            cliente.setPerfis(List.of(userPerfil));
            usuarioRepository.save(cliente);
            
            System.out.println("Usuários de teste criados com sucesso!");
        }
    }
}