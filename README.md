### Del A:  
  
***1***  
Det finns mer än en upprepning i tabellen, men jag skulle säga att den besvärligaste just nu  
är Anna Berg i owner_name-kolumnen. Hon förekommer tre gånger med totalt två olika djur.  
Det blir svårt att uppdatera beroende på vad som ska göras:  
* Är det Anna Berg som ska uppdateras, ex. byte av namn? Då är det flera rader som ska uppdateras.  
* Är det ett av hennes djur där en uppdatering som ska ske? Då behöver flera delar matcha mellan kolumner.  
  
Det finns en risk att information missas om inte SQL-frågan ställs på helt rätt sätt.  
  
***2***  
SQL-fråga:  
insert into pet (pet_name, species, owner_id)
value ('Doris', 'Marsvin', 0);  
  
Felmeddelande:  
[23000][1452] Cannot add or update a child row: a foreign key constraint fails (`vetclinic`.`pet`, CONSTRAINT `pet_ibfk_1` FOREIGN KEY (`owner_id`) REFERENCES `owner` (`owner_id`))  
  
SQL-fråga:  
insert into visit (visit_date, pet_id, diagnosis, fee)
value ('2026-10-20', 2, 'Tandkontroll', -500);  
  
Felmeddelande:  
[HY000][3819] Check constraint 'visit_chk_1' is violated.  
  
### Del C:  
  
***9***  
Med en separat species-tabell förhindrar man i första hand insättningsanomali (insertion anomaly). Poängen med det här  
är att användaren inte ska riskera att föra in fel information i databasen. T.ex. skulle det vara möjligt att skriva  
'Hund', 'hund' eller till och med 'Tamhund'. Redan där har det blivit tre olika arter utifrån vad man söker på i databasen.  
  
***10***  
Ett exempel när det kan vara bra att inte normalisera data för långt är historisk spårbarhet.  
Om vi tar veterinärkliniken som exempel (som vi ändå jobbar med) kan en ägare komma in för en behandling för sitt djur,  
varefter priset för behandlingen uppdateras. Det gör inte att ägarens betalning förändras.  
Alltså: Ägaren kommer in med sin hund för vaccinering (500:-). Efter ett tag höjs priset till 600:-.  
Söker man tillbaka på kundens tidigare betalningar ska det fortfarande stå 500:-, den har inte automatiskt betalat mer  
bara för att kostnader har förändrats.