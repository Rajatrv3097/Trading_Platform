package com.project.trading.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.trading.modal.Coin;
import com.project.trading.repository.CoinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;


@Service
public class CoinServiceImpl implements CoinService{

    @Autowired
    private CoinRepository coinRepository;

    @Autowired
    private ObjectMapper objectMapper;





    @Override
    public List<Coin> getCoinList(int page) throws Exception {
       /* String url="https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&per_page=10&page="+page;*/
        String url="https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&per_page=50&page=1";

        RestTemplate restTemplate = new RestTemplate();


        try{

                HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);

            List<Coin> coinList=objectMapper.readValue(response.getBody(), new TypeReference<List<Coin>>() {
            });

            return coinList;


        }

        catch (HttpClientErrorException | HttpServerErrorException e){

                throw new Exception(e.getMessage());


        }


    }

    @Override
    public String getMarketChart(String coinId, int days) throws Exception {

      /*  String url="https://api.coingecko.com/api/v3/coins/"+coinId+"market_chart?vs_currency=usd&days="+days;*/
        String url="https://api.coingecko.com/api/v3/coins/"+coinId+"/market_chart?vs_currency=usd&days="+days;

        RestTemplate restTemplate = new RestTemplate();


        try{

            HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);

            return response.getBody();

        }

        catch (HttpClientErrorException | HttpServerErrorException e){

            throw new Exception(e.getMessage());


        }

    }
/*
    @Override
    public String getCoinDetails(String coinId) throws Exception {

        String url="https://api.coingecko.com/api/v3/coins/"+coinId;

        RestTemplate restTemplate = new RestTemplate();


        try{

            HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);





            JsonNode jsonNode = objectMapper.readTree(response.getBody());

            Coin coin = new Coin();
            coin.setId(jsonNode.get("id").asText());
            coin.setName(jsonNode.get("name").asText());
            coin.setSymbol(jsonNode.get("symbol").asText());
            coin.setImage(jsonNode.get("image").get("large").asText());


            JsonNode marketData=jsonNode.get("market_data");

            coin.setCurrentPrice(marketData.get("current_price").get("usd").asDouble());
            coin.setMarketCap(marketData.get("market_cap").get("usd").asLong());
            coin.setMarketCapRank(marketData.get("market_cap_rank").asInt());
            coin.setTotalVolume(marketData.get("total_volume").get("usd").asLong());
            coin.setHigh24h(marketData.get("high_24h").get("usd").asDouble());
            coin.setLow24h(marketData.get("low_24h").get("usd").asDouble());
            coin.setPriceChange24h(marketData.get("price_change_24h").get("usd").asDouble());
            coin.setPriceChangePercentage24h(marketData.get("price_change_percentage_24h").get("usd").asDouble());

            coin.setMarketCapChange24h(marketData.get("market_cap_change_24h").asLong());

            coin.setPriceChangePercentage24h(marketData.get("market_cap_change_percentage_24h").asLong());

           *//* coin.setTotalSupply(marketData.get("total_supply").get("usd").asLong());*//*

            coin.setTotalSupply(
                    marketData.get("total_supply").asLong()
            );

            coinRepository.save(coin);

            return response.getBody();

        }

        catch (HttpClientErrorException | HttpServerErrorException e){

            throw new Exception(e.getMessage());


        }


    }*/


    @Override
    public String getCoinDetails(String coinId) throws Exception {
        String url = "https://api.coingecko.com/api/v3/coins/" + coinId;
        RestTemplate restTemplate = new RestTemplate();

        try {
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<String> entity = new HttpEntity<>("parameters", headers);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

            JsonNode jsonNode = objectMapper.readTree(response.getBody());

            // Check if the response contains error
            if (jsonNode.has("error")) {
                throw new Exception("API Error: " + jsonNode.get("error").asText());
            }

            Coin coin = new Coin();

            // Safely set basic fields
            coin.setId(jsonNode.has("id") && !jsonNode.get("id").isNull() ?
                    jsonNode.get("id").asText() : "N/A");
            coin.setName(jsonNode.has("name") && !jsonNode.get("name").isNull() ?
                    jsonNode.get("name").asText() : "N/A");
            coin.setSymbol(jsonNode.has("symbol") && !jsonNode.get("symbol").isNull() ?
                    jsonNode.get("symbol").asText() : "N/A");

            // Safely set image - check if image and large exist
            if (jsonNode.has("image") && jsonNode.get("image").has("large") &&
                    !jsonNode.get("image").get("large").isNull()) {
                coin.setImage(jsonNode.get("image").get("large").asText());
            } else {
                coin.setImage("");
            }

            // Check if market_data exists
            if (jsonNode.has("market_data") && !jsonNode.get("market_data").isNull()) {
                JsonNode marketData = jsonNode.get("market_data");

                // Current price
                if (marketData.has("current_price") && marketData.get("current_price").has("usd") &&
                        !marketData.get("current_price").get("usd").isNull()) {
                    coin.setCurrentPrice(marketData.get("current_price").get("usd").asDouble());
                } else {
                    coin.setCurrentPrice(0.0);
                }

                // Market cap
                if (marketData.has("market_cap") && marketData.get("market_cap").has("usd") &&
                        !marketData.get("market_cap").get("usd").isNull()) {
                    coin.setMarketCap(marketData.get("market_cap").get("usd").asLong());
                } else {
                    coin.setMarketCap(0L);
                }

                // Market cap rank
                if (marketData.has("market_cap_rank") && !marketData.get("market_cap_rank").isNull()) {
                    coin.setMarketCapRank(marketData.get("market_cap_rank").asInt());
                } else {
                    coin.setMarketCapRank(0);
                }

                // Total volume
                if (marketData.has("total_volume") && marketData.get("total_volume").has("usd") &&
                        !marketData.get("total_volume").get("usd").isNull()) {
                    coin.setTotalVolume(marketData.get("total_volume").get("usd").asLong());
                } else {
                    coin.setTotalVolume(0L);
                }

                // High 24h
                if (marketData.has("high_24h") && marketData.get("high_24h").has("usd") &&
                        !marketData.get("high_24h").get("usd").isNull()) {
                    coin.setHigh24h(marketData.get("high_24h").get("usd").asDouble());
                } else {
                    coin.setHigh24h(0.0);
                }

                // Low 24h
                if (marketData.has("low_24h") && marketData.get("low_24h").has("usd") &&
                        !marketData.get("low_24h").get("usd").isNull()) {
                    coin.setLow24h(marketData.get("low_24h").get("usd").asDouble());
                } else {
                    coin.setLow24h(0.0);
                }

                // Price change 24h
                if (marketData.has("price_change_24h") && marketData.get("price_change_24h").has("usd") &&
                        !marketData.get("price_change_24h").get("usd").isNull()) {
                    coin.setPriceChange24h(marketData.get("price_change_24h").get("usd").asDouble());
                } else {
                    coin.setPriceChange24h(0.0);
                }

                // Price change percentage 24h
                if (marketData.has("price_change_percentage_24h") &&
                        marketData.get("price_change_percentage_24h").has("usd") &&
                        !marketData.get("price_change_percentage_24h").get("usd").isNull()) {
                    coin.setPriceChangePercentage24h(marketData.get("price_change_percentage_24h").get("usd").asDouble());
                } else {
                    coin.setPriceChangePercentage24h(0.0);
                }

                // Market cap change 24h
                if (marketData.has("market_cap_change_24h") && !marketData.get("market_cap_change_24h").isNull()) {
                    coin.setMarketCapChange24h(marketData.get("market_cap_change_24h").asLong());
                } else {
                    coin.setMarketCapChange24h(0L);
                }

                // Fix: This was incorrectly set to market_cap_change_percentage_24h
                // You had priceChangePercentage24h being set to market_cap_change_percentage_24h
                if (marketData.has("market_cap_change_percentage_24h") &&
                        !marketData.get("market_cap_change_percentage_24h").isNull()) {
                    // You might want to create a separate field for this
                    // coin.setMarketCapChangePercentage24h(marketData.get("market_cap_change_percentage_24h").asLong());
                }

                // Total supply - Fix: Don't try to get "usd" from total_supply as it's not a currency object
                if (marketData.has("total_supply") && !marketData.get("total_supply").isNull()) {
                    coin.setTotalSupply(marketData.get("total_supply").asLong());
                } else {
                    coin.setTotalSupply(0L);
                }
            } else {
                // Set default values if market_data doesn't exist
                coin.setCurrentPrice(0.0);
                coin.setMarketCap(0L);
                coin.setMarketCapRank(0);
                coin.setTotalVolume(0L);
                coin.setHigh24h(0.0);
                coin.setLow24h(0.0);
                coin.setPriceChange24h(0.0);
                coin.setPriceChangePercentage24h(0.0);
                coin.setMarketCapChange24h(0L);
                coin.setTotalSupply(0L);
            }

            coinRepository.save(coin);
            return response.getBody();

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            throw new Exception(e.getMessage());
        }
    }

    @Override
    public Coin findById(String coinId) throws Exception {
        Optional<Coin>optionalCoin=coinRepository.findById(coinId);


        if(optionalCoin.isEmpty()) throw new Exception("coin now found");



        return optionalCoin.get();
    }

    @Override
    public String searchCoin(String Keyword) throws Exception {

        String url="https://api.coingecko.com/api/v3/search?query="+Keyword;

        RestTemplate restTemplate = new RestTemplate();


        try{

            HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);

            return response.getBody();

        }

        catch (HttpClientErrorException | HttpServerErrorException e){

            throw new Exception(e.getMessage());


        }










    }

    @Override
    public String getTop50CoinsByMarketCapRank() throws Exception {


       /* String url="https://api.coingecko.com/api/v3/coins/markets/vs_currency=usd&per_page=50&page=1";*/

        String url="https://api.coingecko.com/api/v3/coins/markets?vs_currency=usd&per_page=50&page=1";

        RestTemplate restTemplate = new RestTemplate();


        try{

            HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);

            return response.getBody();

        }

        catch (HttpClientErrorException | HttpServerErrorException e){

            throw new Exception(e.getMessage());


        }

    }

    @Override
    public String getTreadingCoins() throws Exception {


        String url="https://api.coingecko.com/api/v3/search/trending";

        RestTemplate restTemplate = new RestTemplate();


        try{

            HttpHeaders headers = new HttpHeaders();

            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);

            ResponseEntity<String> response=restTemplate.exchange(url, HttpMethod.GET,entity,String.class);

            return response.getBody();

        }

        catch (HttpClientErrorException | HttpServerErrorException e){

            throw new Exception(e.getMessage());


        }

    }
}


