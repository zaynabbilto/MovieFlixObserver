import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MovieFlix implements Subject {

private Map<Genre, List<Observer>> subscribers = new HashMap<Genre, List<Observer>>();

public MovieFlix() {
for (Genre genre : Genre.values()) {
subscribers.put(genre, new ArrayList<Observer>());
}
}

@Override
public void attach(Observer observer, Genre genre) {
List<Observer> list = subscribers.get(genre);

if (!list.contains(observer)) {
list.add(observer);
}
}

@Override
public void detach(Observer observer, Genre genre) {
subscribers.get(genre).remove(observer);
}

@Override
public void notifyObservers(Movie movie) {
List<Observer> list = subscribers.get(movie.getGenre());

for (Observer observer : list) {
observer.update(movie);
}
}

public void uploadMovie(Movie movie) {
System.out.println("New movie uploaded: " + movie.getName());
notifyObservers(movie);
}
}