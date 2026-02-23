package helper.ext;

import org.jetbrains.annotations.NotNull;

public class ObjectExtension {
  public static String toSimpleString(@NotNull Object o) {
    return o.getClass().getSimpleName() + "@" + Integer.toHexString(o.hashCode());
  }
}
