public interface Subject {
void attach(Observer observer, Genre genre);
void detach(Observer observer, Genre genre);
void notifyObservers(Movie movie);
}