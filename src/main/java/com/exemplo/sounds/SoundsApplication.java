package com.exemplo.sounds;

import com.exemplo.sounds.principal.Principal;
import com.exemplo.sounds.repository.ArtistaRepository;
import com.exemplo.sounds.repository.MusicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoundsApplication  implements CommandLineRunner {


	@Autowired
	private ArtistaRepository artistaRepositorio;

	@Autowired
	private MusicaRepository musicaRepositorio;

	public static void main(String[] args) {
		SpringApplication.run(SoundsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(artistaRepositorio,musicaRepositorio);
		principal.exibeMenu();
	}
}
