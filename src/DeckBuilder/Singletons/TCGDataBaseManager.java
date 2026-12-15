package DeckBuilder.Singletons;

import DeckBuilder.Singletons.TCGDataBaseManager;

import DeckBuilder.DTO.Card;
import DeckBuilder.DTO.TournamentData;
import DeckBuilder.api.WarmCachable;
import DeckBuilder.enums.CardType;
import DeckBuilder.exceptions.NoSuchRegisteredAPIException;
import DeckBuilder.api.Api;
import DeckBuilder.api.CardDataAPI;
import DeckBuilder.api.TournamentDataAPI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TCGDataBaseManager {

    public static TCGDataBaseManager singleton = new TCGDataBaseManager();
    private Map<CardType,ArrayList<Api>> registeredApis = new HashMap<>();

    private TCGDataBaseManager()
    {

    }

    public void RegisterAPI(CardType type, Api api)
    {
        if(registeredApis.containsKey(type))
        {
            registeredApis.get(type).add(api);
            return;
        }
        registeredApis.put(type,new ArrayList<Api>());
        registeredApis.get(type).add(api);
        if(api instanceof WarmCachable)
        {
            ((WarmCachable)api).warmUpCache(true);
        }
    }

    public ArrayList<Card> getCards(CardType type)
    {
        if(registeredApis.containsKey(type))
        {
            for(Api api : registeredApis.get(type))
            {
                if(api instanceof CardDataAPI)
                {
                    return ((CardDataAPI)api).getAllCards();
                }
            }
        }
        throw new NoSuchRegisteredAPIException("CardDataAPI for GameType: " + type + " has not been registered - No Cards can be fetched...");
    }

    public ArrayList<TournamentData> getTournamentData(CardType type)
    {
        if(registeredApis.containsKey(type))
        {
            for(Api api : registeredApis.get(type))
            {
                if(api instanceof TournamentDataAPI)
                {
                    return ((TournamentDataAPI)api).getTournamentData();
                }
            }
        }
        throw new NoSuchRegisteredAPIException("TournamentDataAPI for GameType: " + type + " has not been registered - No TournamentData can be fetched...");
    }

}
