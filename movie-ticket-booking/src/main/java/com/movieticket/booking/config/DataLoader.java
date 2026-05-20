package com.movieticket.booking.config;

import com.movieticket.booking.entity.*;
import com.movieticket.booking.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final TheaterRepository theaterRepository;
    private final ScreenRepository screenRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Database already seeded. Skipping...");
            return;
        }

        log.info("Seeding database...");
        seedUsers();
        seedMovies();
        seedTheatersAndScreens();
        seedShowsAndSeats();
        log.info("Database seeding complete.");
    }

    private void seedUsers() {
        User admin = User.builder()
                .name("Admin")
                .email("admin@gmail.com")
                .password(passwordEncoder.encode("Admin@123"))
                .role(Role.ROLE_ADMIN)
                .active(true)
                .build();

        List<User> users = List.of(
            admin,
            User.builder().name("Alice Johnson").email("alice@gmail.com").password(passwordEncoder.encode("User@123")).role(Role.ROLE_USER).active(true).build(),
            User.builder().name("Bob Smith").email("bob@gmail.com").password(passwordEncoder.encode("User@123")).role(Role.ROLE_USER).active(true).build(),
            User.builder().name("Carol White").email("carol@gmail.com").password(passwordEncoder.encode("User@123")).role(Role.ROLE_USER).active(true).build(),
            User.builder().name("David Brown").email("david@gmail.com").password(passwordEncoder.encode("User@123")).role(Role.ROLE_USER).active(true).build(),
            User.builder().name("Eve Davis").email("eve@gmail.com").password(passwordEncoder.encode("User@123")).role(Role.ROLE_USER).active(true).build()
        );

        userRepository.saveAll(users);
        log.info("Seeded {} users", users.size());
    }

    private void seedMovies() {
        List<Movie> movies = List.of(
            Movie.builder().title("Avengers: Endgame").description("The Avengers assemble once more to reverse Thanos' actions.").genre("Action").language("English").duration(181).releaseDate(LocalDate.of(2019, 4, 26)).rating(8.4).posterUrl("https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg").status(MovieStatus.NOW_SHOWING).build(),
            Movie.builder().title("Inception").description("A thief who steals corporate secrets through dream-sharing.").genre("Sci-Fi").language("English").duration(148).releaseDate(LocalDate.of(2010, 7, 16)).rating(8.8).posterUrl("https://image.tmdb.org/t/p/w500/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg").status(MovieStatus.NOW_SHOWING).build(),
            Movie.builder().title("The Dark Knight").description("Batman faces the menacing Joker in Gotham City.").genre("Action").language("English").duration(152).releaseDate(LocalDate.of(2008, 7, 18)).rating(9.0).posterUrl("https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg").status(MovieStatus.TRENDING).build(),
            Movie.builder().title("Interstellar").description("A team of explorers travel through a wormhole in space.").genre("Sci-Fi").language("English").duration(169).releaseDate(LocalDate.of(2014, 11, 7)).rating(8.6).posterUrl("https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg").status(MovieStatus.NOW_SHOWING).build(),
            Movie.builder().title("Spider-Man: No Way Home").description("Spider-Man faces villains from the multiverse.").genre("Action").language("English").duration(148).releaseDate(LocalDate.of(2021, 12, 17)).rating(8.2).posterUrl("https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg").status(MovieStatus.NOW_SHOWING).build(),
            Movie.builder().title("RRR").description("Two revolutionary leaders rise against the British Empire.").genre("Action").language("Telugu").duration(187).releaseDate(LocalDate.of(2022, 3, 25)).rating(7.8).posterUrl("https://image.tmdb.org/t/p/w500/nEufeZlyAOLqO2brrs0yeF1lgXO.jpg").status(MovieStatus.TRENDING).build(),
            Movie.builder().title("Pushpa: The Rise").description("A laborer rises through the ranks of a sandalwood smuggling syndicate.").genre("Action").language("Telugu").duration(179).releaseDate(LocalDate.of(2021, 12, 17)).rating(7.6).posterUrl("https://image.tmdb.org/t/p/w500/rugyJdeoJm7cSJL1q4jBpTNbxyU.jpg").status(MovieStatus.NOW_SHOWING).build(),
            Movie.builder().title("KGF Chapter 2").description("Rocky takes control of the Kolar Gold Fields.").genre("Action").language("Kannada").duration(168).releaseDate(LocalDate.of(2022, 4, 14)).rating(8.0).posterUrl("https://image.tmdb.org/t/p/w500/tqG1P3TahDrBFjDxgZMreeLNOHL.jpg").status(MovieStatus.TRENDING).build(),
            Movie.builder().title("Doctor Strange").description("A former neurosurgeon embarks on a journey of healing.").genre("Fantasy").language("English").duration(115).releaseDate(LocalDate.of(2016, 11, 4)).rating(7.5).posterUrl("https://image.tmdb.org/t/p/w500/uGBVAwjjkSfuDaBrnAoKGGQHIA2.jpg").status(MovieStatus.COMING_SOON).build(),
            Movie.builder().title("Top Gun: Maverick").description("Maverick faces his past while training a new generation.").genre("Action").language("English").duration(130).releaseDate(LocalDate.of(2022, 5, 27)).rating(8.3).posterUrl("https://image.tmdb.org/t/p/w500/62HCnUTHjWTObPnxhLUO7roMHsB.jpg").status(MovieStatus.NOW_SHOWING).build()
        );

        movieRepository.saveAll(movies);
        log.info("Seeded {} movies", movies.size());
    }

    private List<Theater> seededTheaters;

    private void seedTheatersAndScreens() {
        List<Theater> theaters = List.of(
            Theater.builder().theaterName("PVR Cinemas").city("Mumbai").address("Phoenix Mall, Lower Parel").totalScreens(5).facilities("Dolby Atmos, 4DX, Food Court").build(),
            Theater.builder().theaterName("INOX").city("Delhi").address("Select City Walk, Saket").totalScreens(4).facilities("IMAX, Dolby, Recliner Seats").build(),
            Theater.builder().theaterName("Cinepolis").city("Bangalore").address("Orion Mall, Rajajinagar").totalScreens(6).facilities("4K Laser, DBOX, Club Seats").build(),
            Theater.builder().theaterName("SPI Cinemas").city("Chennai").address("VR Mall, Porur").totalScreens(3).facilities("Dolby Vision, Premium Lounge").build(),
            Theater.builder().theaterName("Miraj Cinemas").city("Hyderabad").address("Forum Mall, Kukatpally").totalScreens(5).facilities("THX, Auro 3D, VIP Lounge").build()
        );

        seededTheaters = theaterRepository.saveAll(theaters);

        for (Theater theater : seededTheaters) {
            for (int i = 1; i <= theater.getTotalScreens(); i++) {
                Screen screen = Screen.builder()
                        .screenName("Screen " + i)
                        .totalSeats(100)
                        .theater(theater)
                        .build();
                screenRepository.save(screen);
            }
        }

        log.info("Seeded {} theaters with screens", seededTheaters.size());
    }

    private void seedShowsAndSeats() {
        List<Movie> movies = movieRepository.findAll();
        List<Theater> theaters = theaterRepository.findAll();

        if (movies.isEmpty() || theaters.isEmpty()) return;

        LocalDate today = LocalDate.now();
        LocalTime[] times = {LocalTime.of(10, 0), LocalTime.of(13, 30), LocalTime.of(17, 0), LocalTime.of(20, 30)};

        int count = 0;
        for (int m = 0; m < Math.min(5, movies.size()); m++) {
            Movie movie = movies.get(m);
            Theater theater = theaters.get(m % theaters.size());
            List<Screen> screens = screenRepository.findByTheaterId(theater.getId());
            if (screens.isEmpty()) continue;
            Screen screen = screens.get(0);

            for (int d = 0; d < 3; d++) {
                for (LocalTime time : times) {
                    Show show = Show.builder()
                            .movie(movie)
                            .theater(theater)
                            .screen(screen)
                            .showDate(today.plusDays(d))
                            .startTime(time)
                            .endTime(time.plusMinutes(movie.getDuration() != null ? movie.getDuration() : 120))
                            .ticketPrice(250.0)
                            .status(ShowStatus.ACTIVE)
                            .build();

                    show = showRepository.save(show);
                    generateSeatsForShow(show, screen.getTotalSeats(), 250.0);
                    count++;
                }
            }
        }
        log.info("Seeded {} shows with seats", count);
    }

    private void generateSeatsForShow(Show show, int totalSeats, double basePrice) {
        java.util.List<Seat> seats = new java.util.ArrayList<>();
        int silverCount = (int) (totalSeats * 0.5);
        int goldCount = (int) (totalSeats * 0.3);
        int platinumCount = totalSeats - silverCount - goldCount;

        for (int i = 1; i <= silverCount; i++) {
            seats.add(Seat.builder().seatNumber("S" + i).category(SeatCategory.SILVER).status(SeatStatus.AVAILABLE).price(basePrice).show(show).build());
        }
        for (int i = 1; i <= goldCount; i++) {
            seats.add(Seat.builder().seatNumber("G" + i).category(SeatCategory.GOLD).status(SeatStatus.AVAILABLE).price(basePrice * 1.5).show(show).build());
        }
        for (int i = 1; i <= platinumCount; i++) {
            seats.add(Seat.builder().seatNumber("P" + i).category(SeatCategory.PLATINUM).status(SeatStatus.AVAILABLE).price(basePrice * 2.0).show(show).build());
        }
        seatRepository.saveAll(seats);
    }
}
