# User Stories – Svømmeklubben Delfinen

Product backlog i GitHubs viste prioriteringsrækkefølge. Beskrivelser og acceptkriterier er fra Claude-materialet; nummerering og lukkede issues er fra GitHub. Afkrydsning angiver lukket issue, ikke uafhængigt verificeret funktionalitet.

> **Afklaring:** Casen siger rabat for medlemmer over 60 år, mens Claude angiver 60 år og derover. Sidstnævnte er bevaret nedenfor; grænsen bør afklares. Taskbeskrivelser for US6 og US11 er forslag fra Claude, da GitHub kun viser tasknumre. For US5 er de synlige GitHub-titler brugt, hvor koblingen til Claude er usikker.

## Overblik

| Prioritet | User Story | Krav | Issue | Tasks |
|---:|---|---|---|---:|
| 1 | US2: Konkurrencesvømmer og discipliner | F2 | #4 | 5 |
| 2 | US1: Opret medlem | F1, F3 | #1 | 7 |
| 3 | US3: Se medlemsliste | F4 | #5 | 3 |
| 4 | US4: Beregn kontingent | F5 | #9 | 5 |
| 5 | US5: Registrer betaling | F7 | #6 | 4 |
| 6 | US6: Se restance | F8 | #7 | 3 |
| 7 | US7: Registrer træningstid | F10 | #8 | 5 |
| 8 | US8: Gem/Indlæs | F14 | #10 | 5 |
| 9 | US9: Se samlet indtægt | F6 | #11 | 4 |
| 10 | US10: Registrer stævneresultat | F11 | #12 | 7 |
| 11 | US11: Vis Junior- & Seniorhold | F9 | #13 | 5 |
| 12 | US12: Se en svømmers resultater | F12 | #14 | 5 |
| 13 | US13: Top 5 | F13 | #15 | 5 |

## US2 – Konkurrencesvømmer og discipliner (F2)

**GitHub Issue:** #4 · **Status:** Lukket

**Som** formand **vil jeg** vælge en eller flere discipliner, når jeg opretter en konkurrencesvømmer, **så** træneren ved, hvad svømmeren stiller op i.

**Acceptkriterier**

- Når jeg vælger "konkurrencesvømmer", bliver jeg bedt om at vælge discipliner blandt de fire.
- Jeg kan ikke afslutte oprettelsen uden mindst én disciplin.

**Sub-issues**

- [x] Task 1 (#23): Opret en enum `Discipline` (BUTTERFLY, CRAWL, BACKSTROKE, BREASTSTROKE)
- [x] Task 2 (#24): Opret `CompetitiveSwimmer` (subklasse af `Member` eller komposition, som I beslutter i gruppen)
- [x] Task 3 (#25): UI: lad brugeren vælge flere discipliner fra en menu
- [x] Task 4 (#26): Validering: afvis oprettelse med 0 discipliner
- [x] Task 5 (#27): Unit test: en konkurrencesvømmer uden disciplin kan ikke oprettes

## US1 – Opret medlem (F1, F3)

**GitHub Issue:** #1 · **Status:** Lukket

**Som** formand **vil jeg** kunne oprette et nyt medlem med navn, fødselsdato og aktivitetsform, **så** klubben har styr på, hvem der er medlem.

**Acceptkriterier**

- Jeg kan vælge "Opret medlem" i menuen og indtaste navn og fødselsdato.
- Jeg kan vælge mellem aktiv og passiv, og ved aktiv mellem motionist og konkurrencesvømmer.
- Medlemmet får automatisk et unikt medlemsnummer, som bliver vist efter oprettelsen.
- En ugyldig dato (fx "31-02-2010" eller "abc") giver en fejlbesked og ikke et nedbrud.

**Sub-issues**

- [x] Task 1 (#20): Opret klassen `Member` i `domain` (navn, fødselsdato, medlemsnummer)
- [x] Task 2 (#21): Opret en enum `ActivityType` (PASSIVE, EXERCISER, COMPETITIVE)
- [x] Task 3 (#22): Tilføj nødvendige getters/setters, herunder `getAge()` på `Member` (Information Expert)
- [x] Task 4 (#33): Opret klassen `Club`/`MemberRegistry`, som holder listen og tildeler næste medlemsnummer
- [x] Task 5 (#35): Lav menupunktet "Opret medlem" i `ui`
- [x] Task 6 (#38): Lav en hjælpemetode i UI til sikker indlæsning af dato og tal (genbruges i hele programmet)
- [x] Task 7 (#39): JUnit-test: to nye medlemmer får forskellige numre

## US3 – Se medlemsliste (F4)

**GitHub Issue:** #5 · **Status:** Lukket

**Som** formand **vil jeg** se en liste over alle medlemmer, **så** jeg har overblik over klubben.

**Acceptkriterier**

- Listen viser medlemsnummer, navn, alder, junior/senior og aktivitetsform.
- Med en tom klub vises en besked frem for en tom skærm.

**Sub-issues**

- [x] Task 1 (#34): Tilføj `isJunior()` på `Member` (under 18)
- [x] Task 2 (#36): Lav `toString()` eller en formateringsmetode i UI til én række
- [x] Task 3 (#37): Lav menupunktet "Vis medlemmer"

## US4 – Beregn kontingent (F5)

**GitHub Issue:** #9 · **Status:** Lukket

**Som** kasserer **vil jeg** se hvert medlems årlige kontingent, **så** jeg ved, hvad hver enkelt skal betale.

**Acceptkriterier**

- Under 18 år, aktiv: 1000 kr.
- 18 til 59 år, aktiv: 1600 kr.
- 60 år og derover, aktiv: 1200 kr. (25 % rabat)
- Passiv: 500 kr. uanset alder
- Grænserne er korrekte: 17 → 1000, 18 → 1600, 59 → 1600, 60 → 1200

**Sub-issues**

- [x] Task 1 (#28): Placer `calculateFee()` hos den klasse, der har data (fx `Member` eller en `FeeCalculator`), og diskutér valget ud fra GRASP
- [x] Task 2 (#29): Brug konstanter til taksterne i stedet for "magiske tal"
- [x] Task 3 (#30): JUnit-tests for alle fire takster
- [x] Task 4 (#31): JUnit-tests for grænserne ved 18 og 60 år
- [x] Task 5 (#32): UI: menupunkt med en liste over medlemmer og deres kontingent

> **Tip:** Overvej `calculateFee(LocalDate referenceDate)`, så testen selv bestemmer datoen.

## US5 – Registrer betaling (F7)

**GitHub Issue:** #6 · **Status:** Lukket

**Som** kasserer **vil jeg** registrere, at et medlem har betalt, **så** systemet ved, hvem der mangler.

**Acceptkriterier**

- Jeg indtaster et medlemsnummer og markerer betaling.
- Et medlemsnummer, der ikke findes, giver en fejlbesked.

**Sub-issues**

- [x] Task 1 (#47): Beslut, hvordan betaling modelleres: et felt `hasPaid` eller en `Payment`-klasse med år
- [x] Task 2 (#48): `findMemberByNumber(int)` i `Club`, som returnerer null eller Optional
- [x] Task 3 (#49): Find medlemmer i områder (GitHub-titel; nærmere betydning ikke angivet).
- [x] Task 4 (#51): UI: menupunkter til registrering af betaling

## US6 – Se restance (F8)

**GitHub Issue:** #7 · **Status:** Lukket

**Som** kasserer **vil jeg** se en liste over medlemmer i restance med det skyldige beløb, **så** jeg kan rykke dem.

**Acceptkriterier**

- Restancelisten viser kun dem, der ikke har betalt, med nummer, navn og beløb.

**Sub-issues**

- [x] Task 1 (#50): Metoden `getMembersInArrears()`
- [x] Task 2 (#52): Gem betalinger i en fil (afhænger af US8)
- [x] Task 3 (#54): JUnit-test af restancelisten

*Taskindhold og rækkefølge er forslag fra Claude-materialet; den præcise kobling til issue-numrene er ikke verificeret.*

## US7 – Registrer træningstid (F10)

**GitHub Issue:** #8 · **Status:** Lukket

**Som** træner **vil jeg** registrere en træningstid i en disciplin, **så** jeg kan følge svømmerens udvikling.

**Acceptkriterier**

- Jeg vælger svømmer, disciplin, tid og dato.
- Er tiden bedre end den nuværende bedste, bliver den gemt som ny bedste.
- Er den dårligere, beholdes den gamle, og jeg får en besked om det.
- Svømmeren skal være aktiv i disciplinen.

**Sub-issues**

- [x] Task 1 (#66): Opret klassen `TrainingResult` (disciplin, tid, dato)
- [x] Task 2 (#69): Beslut et tidsformat (fx sekunder som `double` eller `Duration`) og en indlæsning i UI ("1:05.32")
- [x] Task 3 (#70): `CompetitiveSwimmer.registerTrainingTime(...)` returnerer, om tiden blev ny bedste
- [x] Task 4 (#71): UI: vis "Ny bedste tid!" eller "Tiden var ikke bedre end X"
- [x] Task 5 (#72): JUnit-test: bedre tid erstatter, dårligere tid gør ikke

## US8 – Gem/Indlæs (F14)

**GitHub Issue:** #10 · **Status:** Lukket

**Som** bruger af systemet **vil jeg** have, at alle data er der, når jeg starter programmet igen, **så** intet går tabt.

**Acceptkriterier**

- Medlemmer, betalinger og resultater gemmes i CSV-filer.
- Når programmet genstartes, er alle data indlæst.
- Mangler filen, starter programmet med en tom klub uden fejl.

**Sub-issues**

- [x] Task 1 (#53): Opret `FileHandler`-klassen(e) i package `data`
- [x] Task 2 (#55): Fastlæg CSV-format for medlemmer, træningsresultater og stævneresultater
- [x] Task 3 (#56): Indlæsning ved opstart og håndtering af manglende fil
- [x] Task 4 (#57): Gem efter hver ændring (eller ved afslutning, som I beslutter)
- [x] Task 5 (#58): Lav eksempeldata med mindst 10 medlemmer af alle typer, inklusive tider

## US9 – Se samlet indtægt (F6)

**GitHub Issue:** #11 · **Status:** Lukket

**Som** kasserer **vil jeg** se den samlede forventede kontingentindtægt, **så** jeg ved, hvor mange penge klubben kan regne med i år.

**Acceptkriterier**

- Menupunktet viser én samlet sum i kr.
- Summen svarer til summen af alle medlemmers kontingent fra US4 (aktive og passive).
- Med en tom klub vises 0 kr.

**Sub-issues**

- [x] Task 1 (#62): Metoden `calculateExpectedIncome()` i `Club`, som lægger `calculateFee()` sammen for alle medlemmer (genbrug, ingen kopieret beregning)
- [x] Task 2 (#63): UI: menupunktet "Forventet indtægt"
- [x] Task 3 (#65): JUnit-test: kendt sæt medlemmer giver en kendt sum (fx 1 junior, 1 senior, 1 over 60, 1 passiv = 1000 + 1600 + 1200 + 500 = 4300 kr.)
- [x] Task 4 (#68): JUnit-test: tom klub giver 0

## US10 – Registrer stævneresultat (F11)

**GitHub Issue:** #12 · **Status:** Lukket

**Som** træner **vil jeg** registrere et stævneresultat for en konkurrencesvømmer, **så** jeg har styr på, hvordan svømmerne klarer sig til konkurrencer.

**Acceptkriterier**

- Jeg vælger en svømmer (via medlemsnummer) og indtaster stævnets navn, dato, disciplin, placering og tid.
- En svømmer kan have flere stævneresultater, også i samme disciplin.
- Ugyldigt input (placering som bogstaver, ugyldig dato, ukendt medlemsnummer, et medlem der ikke er konkurrencesvømmer) giver en fejlbesked og ikke et nedbrud.
- Resultatet ændrer ikke svømmerens bedste træningstid.

**Sub-issues**

- [x] Task 1 (#40): Opret klassen `CompetitionResult` (stævnenavn, dato, disciplin, placering, tid)
- [x] Task 2 (#41): Liste over stævneresultater på `CompetitiveSwimmer` og metoden `addCompetitionResult(...)`
- [x] Task 3 (#42): Genbrug tidsformat og indlæsning af tid fra US7
- [x] Task 4 (#43): UI: menupunktet "Registrer stævneresultat"
- [x] Task 5 (#44): Validering: placering skal være et positivt heltal
- [x] Task 6 (#45): Gem stævneresultater i en fil (afhænger af US8)
- [x] Task 7 (#46): JUnit-test: et tilføjet resultat kan findes igen på svømmeren

## US11 – Vis Junior- & Seniorhold (F9)

**GitHub Issue:** #13 · **Status:** Lukket

**Som** træner **vil jeg** se juniorholdet og seniorholdet hver for sig, **så** jeg ved, hvilke svømmere jeg har på hvert hold, og hvilke discipliner de svømmer.

**Acceptkriterier**

- Jeg kan vælge at se juniorholdet eller seniorholdet (eller begge under hver sin overskrift).
- Kun konkurrencesvømmere er med. Motionister og passive vises ikke.
- Hver svømmer vises med navn, medlemsnummer og sine discipliner.
- Holdet afgøres af alder: under 18 år er junior, 18 år og derover er senior.

**Sub-issues**

- [x] Task 1 (#78): Metoden `getCompetitiveSwimmers()` i `Club`
- [x] Task 2 (#79): Metoden `getTeam(boolean junior)` eller to metoder `getJuniorTeam()` og `getSeniorTeam()`, som genbruger `isJunior()` fra US3
- [x] Task 3 (#80): Beslut, om `Team` skal være sin egen klasse med en tilknyttet træner (casen nævner det) eller blot en filtreret liste
- [x] Task 4 (#81): UI: menupunktet "Vis hold" med visning af discipliner
- [x] Task 5 (#82): JUnit-test: en 17-årig er på juniorholdet, en 18-årig på seniorholdet, og en motionist er ikke på nogen af dem

*Taskindhold og rækkefølge er forslag fra Claude-materialet; den præcise kobling til issue-numrene er ikke verificeret.*

## US12 – Se en svømmers resultater (F12)

**GitHub Issue:** #14 · **Status:** Lukket

**Som** træner **vil jeg** se alle resultater for én konkurrencesvømmer, **så** jeg kan vurdere svømmerens niveau, før jeg udtager til stævner.

**Acceptkriterier**

- Jeg indtaster et medlemsnummer og ser:
  - bedste træningstid med dato i hver disciplin, svømmeren er aktiv i
  - alle stævneresultater (navn, dato, disciplin, placering, tid)
- Har svømmeren ingen tid i en disciplin, står der fx "Ingen tid endnu".
- Har svømmeren ingen stævneresultater, står der det.
- Et ukendt medlemsnummer eller et medlem, der ikke er konkurrencesvømmer, giver en fejlbesked.

**Sub-issues**

- [x] Task 1 (#73): Metoden `getBestTrainingResult(Discipline)` på `CompetitiveSwimmer`
- [x] Task 2 (#74): Metoden `getCompetitionResults()`, eventuelt sorteret efter dato
- [x] Task 3 (#75): UI: menupunktet "Vis svømmers resultater" med pæn formatering af tider
- [x] Task 4 (#76): Håndtering af tomme tilfælde (ingen tid, ingen stævner)
- [x] Task 5 (#77): JUnit-test: korrekt bedste tid returneres efter flere registreringer

## US13 – Top 5 (F13)

**GitHub Issue:** #15 · **Status:** Lukket

**Som** træner **vil jeg** se top 5 for juniorer og seniorer i en valgt disciplin, **så** jeg kan udtage svømmere til stævner.

**Acceptkriterier**

- Jeg vælger en disciplin og får to lister: junior og senior.
- Hver liste viser højst 5 svømmere sorteret efter hurtigste tid, med navn, tid og dato.
- Svømmere uden tid i disciplinen kommer ikke med.

**Sub-issues**

- [x] Task 1 (#59): Metoden `getTop5(Discipline, boolean junior)` i domænet
- [x] Task 2 (#60): Sortering med `Comparator` på tid
- [x] Task 3 (#61): Filtrér svømmere uden tid fra
- [x] Task 4 (#64): UI: valg af disciplin og visning af de to lister
- [x] Task 5 (#67): JUnit-test med færre end 5 svømmere og med flere end 5
