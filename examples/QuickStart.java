import ai.sentisense.SentiSense;
import ai.sentisense.models.AnalystConsensus;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.models.StockQuote;
import java.util.List;

/**
 * A first look at the API. Set SENTISENSE_API_KEY, build the SDK with {@code mvn package}, then
 * run this file from the repository root:
 *
 * <pre>
 * mvn -q dependency:build-classpath -Dmdep.outputFile=cp.txt
 * java -cp "target/classes:$(cat cp.txt)" examples/QuickStart.java
 * </pre>
 */
public class QuickStart {
    public static void main(String[] args) {
        SentiSense client = new SentiSense(); // reads SENTISENSE_API_KEY

        List<String> tickers = client.stocks().list();
        System.out.println(tickers.size() + " stocks covered");

        StockQuote quote = client.stocks().getQuote("NVDA");
        System.out.println("NVDA " + quote.getCurrentPrice() + " (" + quote.getChangePercent() + "%)");

        PreviewResponse<AnalystConsensus> consensus = client.analyst().consensus("NVDA");
        AnalystConsensus street = consensus.getData();
        System.out.println("Street: " + street.getConsensusLabel() + ", mean target " + street.getTargetMean()
                + (Boolean.TRUE.equals(consensus.getIsPreview()) ? " (preview)" : ""));
    }
}
