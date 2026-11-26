Uthyrningsnummer datum kunduppgifter filmtitel speltid
101 2026-11-01 Anna Berg, anna@example.com, 070-1111111 Stjärnresan 119 min
102 2026-11-02 Erik Lind, erik@example.com, 070-2222222 Månjakten 99 min
103 2026-11-05 Anna Berg, anna@example.com, 070-1111111 Månjakten 99 min

FRÅGOR;

Varje uthyrning gäller en kund och endast en film.
Samma kund kan hyra flera gånger.
Samma film kan förekomma i flera uthyrningar.
E-postadressen identifierar kunden i ursprungsdatan.
Filmtiteln identifierar filmen i denna övning.

SVAR;

Kunder kan få egna tabeller och då kopplas till kundnummer, där kan
kunduppgifterna ingå, så de inte upprepas. Det är onödigt att ta med telefonnummer, mail
samt fullständigt namn varje gång de hyr en film. En uthyrning gäller en kund samt
en film. Det går att skära ner en hel, enligt mig. Speltiden behöver inte heller
vara med för varje uthyrning, där kan filmnamn vara primärnyckeln så filmer får en
egen tabell, där all info visas.

URSPRUNGLIG LISTA;

| Uthyrningsnummer | Datum      | Kunduppgifter                            | Filmtitel   | Speltid |
|------------------|------------|------------------------------------------|-------------|---------|
| 101              | 2026-11-01 | Anna Berg, anna@example.com, 070-1111111 | Stjärnresan | 119 min |
| 102              | 2026-11-02 | Erik Lind, erik@example.com, 070-2222222 | Månjakten   | 99 min  |
| 103              | 2026-11-05 | Anna Berg, anna@example.com, 070-1111111 | Månjakten   | 99 min  |

NY LISTA;

| Uthyrningsnummer | Datum      | Kundnummer | Artikelnummer |
|------------------|------------|------------|---------------|
| 101              | 2026-11-01 | 1          | 100001        |
| 102              | 2026-11-02 | 2          | 100002        | 
| 103              | 2026-11-05 | 1          | 100002        | 

Här blir kundnumret 1-2, men jag utgår från att ett företag har fler kunder så dessa kan
bli långa. Uppgiften visar endast 2 olika personer som hyr :)

Speltiden blir också undangömd, samt vad filmen heter, detta kan man byta ut till
ett artikelnummer, så att liknande namn inte blandas ihop, dessa hamnar
då i en annan tabell.
Nedan hittar du de teoretiska tabeller som visar kunduppgifter samt filmens information.

| Kundnummer | Namn      | Email            | Telefonnummer |
|------------|-----------|------------------|---------------|
| 1          | Anna Berg | anna@example.com | 070-1111111   |
| 2          | Erik Lind | erik@example.com | 070-2222222   |

| Artikelnummer | Filmtitel   | Regissör | Speltid |
|---------------|-------------|----------|---------|
| 100001        | Stjärnresan | Jacob    | 119 min |
| 100002        | Månjakten   | Håkan    | 99 min  |

FRÅGOR v2.0;

Skriv en kort förklaring till varje förändring:
Hur löser uppdelningen problemet?
Vad kvarstår eventuellt?
Välj lämpliga nycklar och motivera dem.
Du får föreslå automatiskt genererade id:n i databasen.
Visa den färdiga databasstrukturen.
Ta med kolumnnamn och tillhörande exempeldata.

Vilken kolumn eller kombination som är primärnyckel (PK).
Vilken eller vilka kolumner som är främmande nycklar (FK).
Vilken tabell och kolumn varje FK hänvisar till.
Beskriv till sist även relationerna mellan tabellerna (en-till-en, en-till-många osv)

SVAR;
Denna uppdelning löser problemet att man behöver läsa och se onödig information om och om igen.
Efter förändringen så blir det mer kompakt med första listan, det viktigaste kommer med, men den andra
informationen sparas ändå, fast i en annan lista.
Kundnummer samt Artikelnummer blir nycklar för kunden respektive filmen. Detta för att få kompakt ursprungslista
men ändå behålla basvärden i en annan tabell.
Automatiska genererade värden är nog smartast på kundnummer, jag tog 1-2 för tydlighet. Artikelnummer kommer (från min
erfarenhet) från leverantören. Det går annars att generera ett unikt artikelnummer för butiken, men
som visar relation till ursprungliga artikelnumret så masterdata blir bra! :)

Primära nyckeln blir den autogenererade "uthyrningsnummer"
Främmande nycklarna är då kund- samt artikelnummer.
Relationen blir en-till-en, för varje uthyrning så måste det finnas en film samt en kund, även fast en kund
kan hyra flera filmer så sker detta på olika uthyrningsnummer.


