package karol.multiplayertest;

import tools.jackson.databind.JsonNode;

public interface ModifierReader {
    void read(JsonNode json);
}
