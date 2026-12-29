import java.util.HashSet;
import java.util.Set;

public class User implements Observer {

private int id;
private String name;
private Set<Genre> favoriteGenres;

public User(int id, String name) {
this.id = id;
this.name = name;
this.favoriteGenres = new HashSet<Genre>();
}
public int getId() {
return id;
}
public void addFavoriteGenre(Genre genre) {
favoriteGenres.add(genre);
}

public void removeFavoriteGenre(Genre genre) {
favoriteGenres.remove(genre);
}

public Set<Genre> getFavoriteGenres() {
return favoriteGenres;
}

@Override
public void update(Movie movie) {
System.out.println("Notification for " + name +
": New movie " + movie.getName() +
" in your favorite genre " + movie.getGenre());
}
}