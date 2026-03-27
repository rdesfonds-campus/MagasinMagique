# MagasinMagique

Exercice de test de code java 

## ✅ Checklist du projet Magasin Magique

### Préparation du projet
- [x] Fork du dépôt de base et clonage en local
- [x] Ouverture du projet Java dans l’IDE (IntelliJ, etc.)
- [x] Vérification que les tests se lancent (`gradle test` ou via l’IDE)

### Compréhension et tests unitaires
- [x] Comprendre les règles métiers :
  - [x] Item normal : qualité diminue, double après péremption, jamais négative
  - [x] Comté : qualité augmente, max 50
  - [x] Pass VIP Concert : qualité augmente plus vite en approchant de la date, tombe à 0 après
  - [x] Kryptonite : qualité 80, ne change jamais, pas de péremption
- [x] Créer une classe de tests `MagasinTest`
- [x] Ajouter des tests unitaires pour :
  - [x] Item normal (avant et après péremption)
  - [x] Item normal avec quality = 0 (pas de négatif)
  - [x] Comté qui augmente
  - [x] Comté plafonné à 50
  - [x] Comté après péremption
  - [x] Pass VIP (zones sellIn > 10, entre 10 et 6, entre 5 et 0, après concert)
  - [x] Pass VIP plafonné à 50
  - [x] Kryptonite (quality et sellIn ne changent jamais)
- [x] Lancer tous les tests et corriger jusqu’à 100 % vert

### Golden Master
- [x] Créer une classe de test `GoldenMasterTest`
- [x] Générer une liste d’items variés (normal, Comté, Pass VIP, Kryptonite, etc.)
- [x] Simuler plusieurs jours d’exécution de `updateQuality()` (par ex. 30 jours)
- [x] Sérialiser l’état des items jour par jour dans une chaîne de texte
- [x] Sauvegarder la sortie dans un fichier `golden_master.txt` (1er run)
- [x] Comparer la sortie actuelle avec le fichier `golden_master.txt` (runs suivants)
- [x] Vérifier que le Golden Master reste vert après exécution complète des tests

### Refactorisation de `Magasin`
- [] Ne pas modifier la classe `Item` (règle du kata)
- [] Garder la signature de `updateQuality()` inchangée
- [x] Extraire des méthodes privées par type d’item :
  - [x] `updateNormalItem(Item item)`
  - [x] `updateComte(Item item)`
  - [x] `updatePassVip(Item item)`
  - [x] `updateKryptonite(Item item)`
- [] Remplacer progressivement la grosse logique dans `updateQuality()` par des appels à ces méthodes
- [] Relancer les tests unitaires + Golden Master après chaque petit changement
- [] Nettoyer les conditions et supprimer les `if` devenus inutiles

### Nouvelle fonctionnalité : Pouvoirs magiques
- [ ] Définir le comportement métier des "Pouvoirs magiques" (qualité se dégrade 2× plus vite)
- [ ] Écrire d’abord des tests unitaires TDD pour "Pouvoirs magiques"
- [ ] Implémenter la logique dans `Magasin` (ou une méthode dédiée)
- [ ] Vérifier que tous les tests unitaires passent
- [ ] Vérifier que le Golden Master passe (ou le mettre à jour si le comportement global doit évoluer)

### Intégration continue (CI)
- [ ] Ajouter un workflow GitHub Actions pour lancer les tests à chaque push / PR
- [ ] Vérifier que la CI est verte sur la branche principale
- [ ] (Optionnel) Ajouter un badge de statut de build dans le README

### Qualité du code
- [x] Vérifier la couverture de code (line et branch) sur `Magasin`
- [x] Atteindre une couverture élevée sur `Magasin` (≈100 % lignes, 80–90 % branches)
- [ ] Nettoyer les commentaires inutiles / code mort
- [ ] Organiser les classes de test et nommer les méthodes de manière claire
