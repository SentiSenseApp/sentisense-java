# SentiSense market report

This Java 17 example uses the published SentiSense Java SDK to print a short report for each ticker. It includes the latest price and change, 30-day average SentiSense Score, analyst consensus, and one Market Mood line. Missing fields and preview responses are shown without stopping the report.

Set the `SENTISENSE_API_KEY` environment variable to your API key. The example reads it from the environment and does not print it.

Run with the default tickers AAPL, NVDA, and MSFT:

```sh
mvn -q compile exec:java
```

Or choose tickers:

```sh
mvn -q compile exec:java -Dexec.args="AAPL TSLA"
```
