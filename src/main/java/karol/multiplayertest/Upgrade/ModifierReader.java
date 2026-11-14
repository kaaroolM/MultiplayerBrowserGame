package karol.multiplayertest.Upgrade;

import tools.jackson.databind.JsonNode;

public interface ModifierReader<T> {
    T read(JsonNode jsonNode, T target);
}
