package devdojo.compiler.config;

import devdojo.schema.Constants;
import java.util.Optional;

public final class ServerConfig {

  public String token() {
    return get("xxx",
      "xxx");
  }

  public String rabbitHost() {
    return get("RABBIT_HOST", "xxx");
  }

  public int rabbitPort() {
    return getInt("RABBIT_PORT", Constants.RABBIT_MQ_PORT);
  }

  public String rabbitUsername() {
    return get("xxx", "xxx");
  }

  public String rabbitPassword() {
    return get("xxx", "xxx");
  }

  public String rabbitVirtualHost() {
    return get("RABBIT_VIRTUAL_HOST", "icarus");
  }

  private String get(final String key, final String defaultValue) {
    return Optional.ofNullable(System.getenv(key)).orElse(defaultValue);
  }

  private int getInt(final String key, final int defaultValue) {
    try {
      return Integer.parseInt(get(key, String.valueOf(defaultValue)));
    } catch (NumberFormatException e) {
      return defaultValue;
    }
  }
}
