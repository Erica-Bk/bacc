Location voiture

- Date 
    - Liste reservation (filtre croissante [Asc])
        - Avy eo ny heure reservation [ex: H1] atao + 30min (ilay TA)
            - 1- Raha ilay heure réservation manaraka tsy entre ilay H1 sy H1+TA => tsy miandry zany fa tonga dia mijery voiture :
                - NbrPlace >= nbrPersonne
                - Minimum trajet
                - Choix carburant => Gasoil
                - nbrPlace mifanakaiky @nbrPersonne
                - Random
            - 2- Raha ilay heure réservation manaraka entre ilay H1 sy H1+TA ’ndray => calculéna ny total an’ilay Passager rehetra t@ireo reservation ‘reo :
                - nbrPlace >= nbrPassager
                    - => si oui => atao meme voiture ‘zareo [izay akaiky an’ilay TNR no aterina voalohany logiquement]
                    - Sinon, exemple : RES1 : 4 p, RES2 : 11 p, RES3 : 2 p =>  izay reservation be passager ‘ndrindra no alaina voalohany dia comparé ohatran’ilay t@voalohany (raha misy nbrPlace atononan’zareo). raha misy dia zay vao jerena ilay voiture raha hononan’ilay sasany. [manarakan’ilay condition teo aloha foana]



Explication
- filtre date (input date)
- Liste des reservations du date donnee en ordre croissant (asc) => donc les reservations seront lister la.
- apres, prendre les time du reservation et faire + du temps d'attente. 
- Exemple : j'ai ca dans reservation
  - INSERT INTO reservation (nom, prenom, nbr_personnes, date_heure_arrivee, id_hotel) VALUES
  ('Rakoto', 'Feno', 2, '2026-01-01 07:00:00', 2),
  ('Rasoa', 'Tiana', 2, '2026-01-01 08:10:00', 3),
  ('Rabe', 'Koto', 4, '2026-01-01 08:20:00', 4),
  ('Razafy', 'Davida', 1, '2026-01-01 09:00:00', 2),
  ('Randria', 'Lova', 1, '2026-01-01 09:35:00', 2),
  ('Rafeno', 'Solo', 2, '2026-01-01 09:10:00', 5);
  => Donc ici la date c'est le 01/01/2026, et je prends les time ici et l'additionner par le temps d'attente (ex: 30 min). et apres que j'ai additionner, mettre en groupe ceux qui sont le meme intervale. Ici : res1 si + temps d'attente=> son groupe est : rien car 07:00:00 + 30min il n'y a pas de reservation entre 07:00:00 et 07:30:00. apres res2 + TA => 08:10:00 + 30 => il y en a : 08:10:00 et 08:20:00 car c'est interval du 08:10:00 et 08:40:00. et apres res4 + TA (car res3 est deja dans groupe du res2) 09:00:00 + 30min=> il y en a: 09:00:00 et 09:10:00 (res6) car c'est dans 09:00:00 et 09:30:00. Apres res5 + TA => 09:35:00 + 30 min => il y en a plus.
    (ceux qui on de groupe on ne le fait plus de + par TA)

- Maintenant condition pour chercher le vehicule qui convient: 
  - si pas de groupe (c'est a dire le reservation va seule) :
    - on regarde d'abord nbPlace du vehicule >= nbrPersonne (du reservation)
    - apres, on verifie le vehicule qui a fait de Minimum trajet s'il y a beaucoup de vehicule qui est : nbPlace du vehicule >= nbrPersonne
    - apres, s'il y en a plusieurs, on verifie son carburant et on prends celle qui est du gasoil (si pas de gasoil on prends l'essence)
    - si vehicule encore plusieurs pour ces conditions, on verifie le nbrPlace qui est proche du nbrPersonne
    - s'il y en a encore plusieurs => on fera le random

  - s'il y a du groupe => donc plusieurs reservation en meme temps (qui a ete avec le TA)
    - on calcul d'abord le total des passagers de ces reservations du meme groupe
    - apres, on regarde si nbPlace du vehicule >= nbrTotalPassager
      - si oui, on les mets dans la meme vehicule (dont on rends toujours compte les conditions principales d'avant concernant le vehicule), et c'est celle qui est lus proche du TNR qu'on ramene en premier et apres comme ca...
      - sinon, si pas de voiture compatible au total, on prends le reservation qui a le plus de passager et on verifie la voiture s'il y en a, et apres si encore de la place, on verifie si c'est compatible de l'autre reservation et on le mets dedans, sinon, on attent ou prend un autre vehicule compatible (les conditions comptent toujours)