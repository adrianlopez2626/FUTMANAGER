package com.futmanager.config;

import com.futmanager.entity.CartaFut;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.repository.CartaFutRepository;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final EquipoRepository equipoRepository;
    private final JugadorRepository jugadorRepository;
    private final CartaFutRepository cartaFutRepository;

    public DataLoader(EquipoRepository equipoRepository, JugadorRepository jugadorRepository,
            CartaFutRepository cartaFutRepository) {
        this.equipoRepository = equipoRepository;
        this.jugadorRepository = jugadorRepository;
        this.cartaFutRepository = cartaFutRepository;
    }

    @Override
    public void run(String... args) {
        if (equipoRepository.count() > 0)
            return; // Already seeded

        // Create teams
        Equipo realMadrid = equipoRepository.save(new Equipo("Real Madrid CF", "La Liga"));
        Equipo barcelona = equipoRepository.save(new Equipo("FC Barcelona", "La Liga"));
        Equipo psg = equipoRepository.save(new Equipo("Paris Saint-Germain", "Ligue 1"));
        Equipo city = equipoRepository.save(new Equipo("Manchester City", "Premier League"));
        Equipo bayern = equipoRepository.save(new Equipo("Bayern München", "Bundesliga"));

        // Create players
        Jugador vinicius = jugadorRepository.save(new Jugador("Vinícius Jr.", "EI", "Brasil", realMadrid));
        Jugador bellingham = jugadorRepository.save(new Jugador("Jude Bellingham", "MC", "Inglaterra", realMadrid));
        Jugador lamine = jugadorRepository.save(new Jugador("Lamine Yamal", "ED", "España", barcelona));
        Jugador pedri = jugadorRepository.save(new Jugador("Pedri", "MC", "España", barcelona));
        Jugador mbappe = jugadorRepository.save(new Jugador("Kylian Mbappé", "DC", "Francia", realMadrid));
        Jugador haaland = jugadorRepository.save(new Jugador("Erling Haaland", "DC", "Noruega", city));
        Jugador debruyne = jugadorRepository.save(new Jugador("Kevin De Bruyne", "MC", "Bélgica", city));
        Jugador musiala = jugadorRepository.save(new Jugador("Jamal Musiala", "MCO", "Alemania", bayern));
        Jugador dembele = jugadorRepository.save(new Jugador("Ousmane Dembélé", "ED", "Francia", psg));
        Jugador saka = equipoRepository.save(new Equipo("Arsenal FC", "Premier League")).getId() != null
                ? jugadorRepository.save(new Jugador("Bukayo Saka", "ED", "Inglaterra",
                        equipoRepository.findByNombre("Arsenal FC").orElseThrow()))
                : null;

        // Create FUT cards
        cartaFutRepository.save(new CartaFut(vinicius, "TOTY", 97, 99, 93, 89, 96, 35, 68));
        cartaFutRepository.save(new CartaFut(bellingham, "TOTY", 96, 82, 90, 88, 90, 82, 85));
        cartaFutRepository.save(new CartaFut(lamine, "Future Stars", 93, 96, 88, 86, 95, 38, 62));
        cartaFutRepository.save(new CartaFut(pedri, "Gold Rare", 88, 78, 72, 87, 89, 78, 65));
        cartaFutRepository.save(new CartaFut(mbappe, "TOTY", 97, 99, 96, 86, 95, 39, 78));
        cartaFutRepository.save(new CartaFut(haaland, "TOTY", 96, 89, 97, 72, 82, 48, 92));
        cartaFutRepository.save(new CartaFut(debruyne, "TOTS", 95, 76, 88, 96, 90, 70, 78));
        cartaFutRepository.save(new CartaFut(musiala, "Future Stars", 92, 84, 82, 88, 93, 58, 68));
        cartaFutRepository.save(new CartaFut(dembele, "Gold Rare", 87, 95, 80, 82, 90, 36, 58));
        if (saka != null) {
            cartaFutRepository.save(new CartaFut(saka, "TOTS", 94, 92, 87, 85, 91, 65, 72));
        }
    }
}
