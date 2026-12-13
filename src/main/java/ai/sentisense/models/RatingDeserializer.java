package ai.sentisense.models;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.io.IOException;

/**
 * Picks {@link StockRating} or {@link StockNotRated} from the {@code rated} flag of a rating
 * response.
 */
final class RatingDeserializer extends StdDeserializer<StockRatingResponse> {
    private static final long serialVersionUID = 1L;

    RatingDeserializer() {
        super(StockRatingResponse.class);
    }

    @Override
    public StockRatingResponse deserialize(JsonParser parser, DeserializationContext context)
            throws IOException {
        JsonNode node = parser.readValueAsTree();
        JsonNode rated = node == null ? null : node.get("rated");
        Class<? extends StockRatingResponse> target =
                rated != null && rated.asBoolean(false) ? StockRating.class : StockNotRated.class;
        return parser.getCodec().treeToValue(node, target);
    }
}
