package helper.util;

import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;

public class Resource {
  public static String get(Class<?> clazz, String path) {
    URL url = clazz.getResource(path);
    if (url != null) {
      if (url.getProtocol().equals("file")) {
        try {
          return Paths.get(url.toURI()).toAbsolutePath().toString();
        } catch (URISyntaxException ignored) {
          return path;
        }
      } else if (url.getProtocol().equals("jar")) {
        String urlPath = url.getPath();
        int sepIdx = urlPath.indexOf("!");
        if (sepIdx != -1) {
          String jarPath = urlPath.substring(0, sepIdx);
          try {
            return new File(new URI(jarPath)).getAbsolutePath();
          } catch (URISyntaxException ignored) {
            return path;
          }
        }
      }
    }
    return path;
  }
}
