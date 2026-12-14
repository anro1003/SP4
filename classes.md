### Classes 32: 

SceneManager:   viser forskellige ting i vores programm. Den søger for at skifte den scene, vi seer

Controller:    (abstrakt superclasse for alle controllere) tager alle bruger input og behandler dem (f.eks når man klikker på en knap, får Controller det til at vide.
Den definerer den fælles type, som SceneManager arbejder med.

DeckEditerController:  den håndterer alle knapperne og interraktioner i Interfacer/ deck editor FXML filer, UI- vi bygger.(styrer skærmen til at redigere et deck).

DeckStatisticsController : styrer skærmen med statistik for et deck.

DeckController :styrer visning af et enkelt deck.

CardDBController : styrrer kort databasen/ kort oversigten.

LoginController : styrrer login skærmen.

MyDecksController : styrrer oversigten over brugerens egne decks.

GameController: styrrer spill skærm.)

LoginModel: logik til login. Bruger SessionManager.

MyDecksModel: henter brugerens decks. Bruger SessionManager

GameModel: logik til spillskærmen, Bruger SessionManager.

DeckModel: Data og logik for et deck. Bruger TCGDatabaseManager.

DeckEditorModel: logik til at tilføre og fjerne kort i et deck. Bruger TCGDatabaseManager.

DeckStatisticsModel: Udregner statistik for et deck. Bruger TCGDatabaseManager.

CardDBModel: henter og filtrerer kort. Bruger TCGDatabaseManager.

TCGdatabaseManager: static singleton, er det centrale data adgangs punkt i programmet. 
Den holder API, Card, Deck og Turnamont og bruger FileIO til at gemme og læse.

SessionManager: holder styr på det aktuelle session/ login 

FileIO: læser. skriver og gemmer filer.

User: et bruger af systemet, som har decks

Deck: et sæt kort, som tilhører brugeren og indgår i turnæringer.

Tournament: en turnering, der består af decks.

Card: (abstrakt) fælles for alle kort er name, cardImage og cardType.

YuGiOhCard: YU-GI-OH kort med b.a cardEffeck, attributte, attack, deffence og pendulumScale.
Den har en komposition til YugiohCardType.

PokemonCard Pokemon kort med b.a hp, Attack, AttackDamage, Abbility, Weekness, Ressistance 
og RetreatCoast.

CardType: enum, POKEMON eller YIGIOH. Bruges til både Card OG API.

YugiohCardType: enum, typen af Yu-Gi-Oh kort, som EFFECT MONSTER, SPELL, TRAMP, LINK MONSTER.

Api: abstrakt, fælles for alle API. Den har en cardType, der siger hvilken kortspil den henter data for.

YGOProDeckApi: henter Yu-Gi-Oh kort data og realiserer CardDataApi-

LimitlessApi: henter turnerings data og realiserer TournamentDataApi.

CardDataAPI: interface, kontrakt for at hente kortdata.

TurnamentApi: interface, kontrakt for at hente turnerings data















