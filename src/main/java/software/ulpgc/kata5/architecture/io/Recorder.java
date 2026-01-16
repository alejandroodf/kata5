package software.ulpgc.kata5.architecture.io;

import java.util.stream.Stream;
import software.ulpgc.kata5.architecture.io.model.Movie;

public interface Recorder {
    void record(Stream<Movie> movies);
}
