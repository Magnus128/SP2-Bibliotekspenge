# SP2-Bibliotekspenge
Jeg har valgt at lave en Enum til litteraturtyperne kaldet LiteratureType, så man ikke kan oprette en 
bog med en invalid type.

Jeg har defineret NetTitle.getUseFactor() ud fra tabellen nedenfor, som jeg fandt på 
https://slks.dk/bibliotekspenge/beregning/:

#### Udlån udløser point efter følgende skala:

| Antal udlån        | Antal point |
|--------------------|-------------|
| 0-25 udlån         | 0 point     |
| 26-75 udlån        | 50 point    |
| 76-150 udlån       | 100 point   |
| 151-400 udlån      | 150 point   |
| 401-1.000 udlån    | 200 point   |
| 1.001-2.000 udlån  | 250 point   |
| 2.001-5.000 udlån  | 500 point   |
| 5.001-10.000 udlån | 750 point   |
| Over 10.000 udlån  | 1.000 point |