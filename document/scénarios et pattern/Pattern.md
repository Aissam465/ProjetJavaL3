1\. État : gérer les différents états des animaux.

2\. Stratégie : gérer les différentes intelligences artificielles des animaux.

3\. Fabrique abstraite : créer les éléments propres à chaque environnement.





##### Etat

Le pattern Etat permet de modifier le comportement d'un objet lorsque son état interne change. L'objet donne l'impression de changer de classe.



\- EtatAffame

\- EtatRassasie

\- EtatAmi

\- EtatJunkie

\- EtatPerche

\- EtatCache



\- Chaque état possède ses propres comportements.

\- On évite de multiplier les conditions dans les classes des animaux.

\- Il est possible d'ajouter de nouveaux états sans modifier toute la logique existante.

\- Principe ouvert/fermer respecté.





##### Stratégie

Le pattern stratégie permet de définir plusieurs algorithmes, de les encapsuler dans des classes différentes et de pouvoir les remplacer indépendamment du code qui les utilise.



Nous définissons une interface StrategieDeplacement contenant une méthode permettant de déterminer le prochain déplacement.



Nous créons ensuite plusieurs stratégies :

\- DeplacementAffameForet

\- DeplacementRassasieForet

\- DeplacementAffameJungle

\- DeplacementRassasieJungle



\- Les comportements de la Forêt et de la Jungle sont séparés.

\- Il est possible d'ajouter de nouvelles stratégies sans modifier les classes existantes.



##### fabrique

Nous définissons une interface FabriqueEnvironnement qui contient les méthodes de création des éléments du jeu.



Nous créons ensuite deux fabriques concrètes :

\- FabriqueForet

\- FabriqueJungle

Chaque fabrique crée les objets correspondant à son environnement.



\- Le code principal ne dépend pas directement des classes concrètes.

\- Le changement de thème est facilité.

\- Il est possible d'ajouter de nouveaux environnements en créant une nouvelle fabrique.

##### 

