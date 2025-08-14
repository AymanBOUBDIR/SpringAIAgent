# SpringAIAgent

**SpringAIAgent** est une application full-stack combinant Spring Boot pour le backend et Angular pour le frontend. Elle permet d’intégrer des fonctionnalités d’intelligence artificielle pour lire des PDF, créer des embeddings, stocker et rechercher dans un vector store, et interagir via un chat web.

## Architecture

- **Backend** : Spring Boot + Spring AI
    - Lecture et traitement de documents PDF
    - Découpage de texte et création d’embeddings avec Ollama
    - Stockage dans `SimpleVectorStore`
    - Endpoints REST pour exposer les capacités d’IA et la recherche de documents

- **Frontend** : Angular
    - Composant de chat interactif
    - Envoi des messages à l’API Spring Boot
    - Affichage des réponses de l’IA en temps réel

## Fonctionnalités

- Lecture de documents PDF
- Vector Store pour recherche sémantique
- Chat interactif via Angular
- Support de mémoire et advisors pour améliorer les réponses
- REST API exposée par Spring Boot pour le frontend

## Technologies

- **Backend** :
    - Java 21, Spring Boot 3.5
    - Spring AI 1.0.1
    - Ollama AI
    - Maven

- **Frontend** :
    - Angular 16+
    - TypeScript
    - HttpClient pour appels REST
    - Bootstrap

## Démarrage

### Backend

1. Cloner le dépôt :
```bash
git clone https://AymanBOUBDIR/SpringAIAgent.git
cd SpringAIAgent
```

# SpringAIAgent Frontend

**SpringAIAgent Frontend** est une application Angular qui fournit une interface de chat pour interagir avec le backend SpringAIAgent.

## Fonctionnalités

- Composant de chat interactif
- Envoi des messages à l’API backend
- Affichage des réponses de l’IA en temps réel
- Historique des messages
- Support pour la communication avec le vector store du backend

## Technologies

- Angular 16+
- TypeScript
- RxJS pour la gestion des flux de données
- HttpClient pour les appels REST
- Bootstrap / Tailwind pour le style (optionnel)

## Installation

1. Cloner le dépôt :
```bash
git clone https://github.com/ton-utilisateur/SpringAIAgentFrontEnd.git
cd SpringAIAgentFrontEnd
```
![img_1.png](img_1.png)



👨‍💻 Auteur
Développé par Ayman BOUBDIR