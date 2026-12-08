# Projekt delfinen - Afsluttende projekt
## Gruppemedlemmer
| Name                 | GitHub username  |
| -------------------- | ---------------- |
| Jonas Al Sharefi     |  Jonas874        |
| Lasse Biede          |  Lasse2002-bie   |
| Loke Kjærgaard Hinke |  LokeKjeargaard  |
| Nikolaj Vedel Thage  |  SirHrVedel      |


## Sådan bruges programmet

Når programmet starter, vises en menu. Vælg en funktion ved at skrive tallet og trykke Enter.

Rolle	Funktioner
Formand	Opret medlem, vælg discipliner til konkurrencesvømmere, se medlemsoversigt
Kasserer	Se kontingent pr. medlem, se forventet samlet indtægt, registrer betaling, se restanceliste
Træner	Se junior- og seniorhold, registrer træningstid, registrer stævneresultat, se en svømmers resultater, se top 5 pr. disciplin

Datoer skrives som dd-MM-yyyy, f.eks. 24-03-2008.

### Data

Alle medlemmer, betalinger og resultater gemmes i tekstfiler i mappen data/ og indlæses automatisk, når programmet starter. Lukker du programmet og starter det igen, er intet gået tabt.

Hvis datafilerne mangler, starter programmet med en tom klub uden at gå ned.
Projektet indeholder eksempeldata med mindst 10 medlemmer, så alle funktioner kan prøves med det samme.
Ret ikke i filerne i hånden, mens programmet kører.
Kør testene

Testene er skrevet med JUnit 5 og ligger i mappen test.

I IntelliJ: Højreklik på mappen test og vælg Run 'All Tests'.

Testene dækker blandt andet kontingentberegning (grænserne ved 18 og 60 år), registrering af betaling, bedste træningstid og top 5.
