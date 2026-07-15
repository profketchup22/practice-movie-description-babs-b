package com.example.movieapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Scanner;

@SpringBootApplication
public class MovieappApplication implements CommandLineRunner {

	@Autowired
	private MovieRepository movieRepository;

	@Autowired
	private GeminiService geminiService;

	public static void main(String[] args) {
		SpringApplication.run(MovieappApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("=== Movie Manager ===");
		System.out.println("Enter movie title: ");
		String title = scanner.nextLine();

		System.out.println("Enter rating (0-10): ");
		double rating = Double.parseDouble(scanner.nextLine());

		String description = geminiService.generateDescription(title);

		Movie movie = new Movie(title, rating, description);
		movieRepository.save(movie);

		System.out.println("\nMovie added!");
		System.out.println("Title: " + movie.getTitle());
		System.out.println("Rating: " + movie.getRating());
		System.out.println("Description: " + movie.getDescription());

		System.out.println("\n=== All Movies ===");
		for (Movie m : movieRepository.findAll()) {
			System.out.println("- " + m.getTitle() + " (" + m.getRating() + "): " + m.getDescription());
		}
	}
}