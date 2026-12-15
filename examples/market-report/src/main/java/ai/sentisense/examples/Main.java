package ai.sentisense.examples;

import ai.sentisense.SentiSense;
import ai.sentisense.SentiSenseException;
import ai.sentisense.models.AnalystConsensus;
import ai.sentisense.models.MarketMood;
import ai.sentisense.models.PreviewResponse;
import ai.sentisense.models.StockPrice;
import ai.sentisense.models.StockSentiment;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        String apiKey = System.getenv("SENTISENSE_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("SENTISENSE_API_KEY is required. Set it before running this example.");
        }

        SentiSense client = new SentiSense(apiKey);
        String[] tickers = args.length == 0 ? new String[] {"AAPL", "NVDA", "MSFT"} : args;

        System.out.println("SentiSense market report");
        for (String argument : tickers) {
            String ticker = argument.trim().toUpperCase(Locale.ROOT);
            if (ticker.isEmpty()) {
                continue;
            }
            String price = available(() -> price(client.stocks().getPrice(ticker)));
            String sentiment = available(() -> sentiment(client.stocks().getSentiment(ticker)));
            String analyst = available(() -> analyst(client.analyst().consensus(ticker)));
            System.out.printf("%s | %s | %s | %s%n", ticker, price, sentiment, analyst);
        }
        System.out.println("Market Mood | " + available(() -> marketMood(client.marketMood().get())));
    }

    private static String price(StockPrice price) {
        if (price == null) {
            return "Price unavailable";
        }
        String current = price.getCurrentPrice() == null
                ? "unavailable" : String.format(Locale.US, "$%.2f", price.getCurrentPrice());
        String change = price.getChange() == null
                ? "unavailable" : String.format(Locale.US, "%+.2f", price.getChange());
        if (price.getChangePercent() != null) {
            change += String.format(Locale.US, " (%+.2f%%)", price.getChangePercent());
        }
        return "Price " + current + ", change " + change;
    }

    private static String sentiment(PreviewResponse<StockSentiment> response) {
        StockSentiment data = response == null ? null : response.getData();
        String result;
        // Today's Score is null until the day's first reading lands, and scoreLabel describes the
        // 30-day average, so the report pairs the label with the average.
        if (data != null && data.getSentisenseScoreAvg30d() != null) {
            result = String.format(Locale.US, "SentiSense Score %.2f, 30-day average",
                    data.getSentisenseScoreAvg30d());
            if (data.getScoreLabel() != null && !data.getScoreLabel().isBlank()) {
                result += " (" + data.getScoreLabel() + ")";
            }
        } else if (data != null && data.getScoreLabel() != null && !data.getScoreLabel().isBlank()) {
            result = "Sentiment " + data.getScoreLabel();
        } else {
            result = "Sentiment unavailable";
        }
        return preview(result, response);
    }

    private static String analyst(PreviewResponse<AnalystConsensus> response) {
        AnalystConsensus data = response == null ? null : response.getData();
        String result = data == null || data.getConsensusLabel() == null || data.getConsensusLabel().isBlank()
                ? "Analyst consensus unavailable" : "Analyst consensus " + data.getConsensusLabel();
        return preview(result, response);
    }

    private static String preview(String value, PreviewResponse<?> response) {
        return response != null && Boolean.TRUE.equals(response.getIsPreview())
                ? value + " (preview)" : value;
    }

    private static String marketMood(MarketMood mood) {
        if (mood == null || !(mood.getAdditionalProperty("market") instanceof Map<?, ?> market)) {
            return "unavailable";
        }
        Object score = market.get("currentScore");
        Object phase = market.get("phase");
        if (score instanceof Number number) {
            String result = String.format(Locale.US, "%.1f/100", number.doubleValue());
            return phase instanceof String label && !label.isBlank() ? result + " (" + label + ")" : result;
        }
        return phase instanceof String label && !label.isBlank() ? label : "unavailable";
    }

    private static String available(Supplier<String> request) {
        try {
            return request.get();
        } catch (SentiSenseException error) {
            String code = error.getCode();
            return "unavailable" + (code == null || code.isBlank() ? "" : " (" + code + ")");
        } catch (IllegalArgumentException error) {
            return "unavailable (invalid argument)";
        }
    }
}
