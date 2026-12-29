public class Main {

public static void main(String[] args) {

MovieFlix movieFlix = new MovieFlix();

User user1 = new User(1, "Ahmad");
User user2 = new User(2, "Sara");
User user3 = new User(3, "Omar");

// Set favorite genres
user1.addFavoriteGenre(Genre.HORROR);
user2.addFavoriteGenre(Genre.COMEDY);
user3.addFavoriteGenre(Genre.THRILLER);

// Subscribe users to their favorite genres
movieFlix.attach(user1, Genre.HORROR);
movieFlix.attach(user2, Genre.COMEDY);
movieFlix.attach(user3, Genre.THRILLER);

// Upload new movies
Movie movie1 = new Movie("The Haunted House", Genre.HORROR);
Movie movie2 = new Movie("Funny Days", Genre.COMEDY);
Movie movie3 = new Movie("Dark Secret", Genre.THRILLER);

movieFlix.uploadMovie(movie1);
movieFlix.uploadMovie(movie2);
movieFlix.uploadMovie(movie3);
}
}