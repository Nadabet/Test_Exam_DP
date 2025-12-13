# Réseau de Neurones Artificiels avec Design Patterns

Un projet complet implémentant un réseau de neurones artificiel en Java avec l'application systématique des design patterns.

## 📋 Sommaire du projet

### Structure du code

```
neural-network-project/
├── src/main/java/com/neuralnetwork/
│   ├── network/
│   │   ├── NeuralNetwork.java      # Réseau principal
│   │   ├── Layer.java               # Couches de neurones
│   │   ├── Neuron.java              # Neurones individuels
│   │   └── Connection.java          # Connexions avec poids
│   ├── activation/
│   │   ├── ActivationFunction.java  # Interface (Strategy)
│   │   ├── SigmoidActivation.java
│   │   ├── ReluActivation.java
│   │   ├── IdentityActivation.java
│   │   ├── SoftmaxActivation.java
│   │   └── adapter/
│   │       ├── LegacyActivationFunction.java
│   │       ├── LegacyTanhActivation.java
│   │       └── LegacyActivationAdapter.java
│   ├── state/
│   │   ├── NetworkState.java        # Interface (State)
│   │   ├── ConstructionState.java
│   │   ├── TrainingState.java
│   │   └── TrainedState.java
│   ├── observer/
│   │   ├── NetworkObserver.java     # Interface (Observer)
│   │   ├── NetworkStateChangeEvent.java
│   │   ├── TrainingProgressEvent.java
│   │   ├── DashboardObserver.java
│   │   └── LoggerObserver.java
│   ├── aop/
│   │   ├── LoggingAspect.java       # AOP Logging
│   │   └── SecurityAspect.java      # AOP Security
│   └── demo/
│       └── NeuralNetworkDemo.java   # Démonstration
├── src/test/java/
│   └── com/neuralnetwork/
│       ├── network/
│       ├── activation/
│       └── state/
└── pom.xml
```

## Design Patterns Implémentés

### 1. **Strategy Pattern** 
**Localisation:** `activation/ActivationFunction.java`

Les fonctions d'activation sont interchangeables via l'interface `ActivationFunction`:
- `SigmoidActivation`
- `ReluActivation`
- `IdentityActivation`
- `SoftmaxActivation`

```java
ActivationFunction sigmoid = new SigmoidActivation();
ActivationFunction relu = new ReluActivation();
// Les deux peuvent être utilisées de manière interchangeable
```

### 2. **Adapter Pattern** 
**Localisation:** `activation/adapter/`

Permet d'utiliser une ancienne interface `LegacyActivationFunction` avec la nouvelle:

```java
LegacyActivationFunction legacyTanh = new LegacyTanhActivation();
ActivationFunction adapted = new LegacyActivationAdapter(legacyTanh, "Tanh");
// Maintenant compatible avec le reste du système
```

### 3. **State Pattern** 
**Localisation:** `state/`

Le réseau passe par 3 états:
- **CONSTRUCTION**: Phase de construction du réseau
- **TRAINING**: Phase d'entraînement
- **TRAINED**: Réseau entraîné, prêt pour les prédictions

```java
NetworkState state = network.getState();
if (state.canTrain()) {
    network.train(data, targets, epochs);
}
if (state.canPredict()) {
    double[] result = network.predict(input);
}
```

### 4. **Observer Pattern** 
**Localisation:** `observer/`

Les observateurs sont notifiés des changements d'état et de la progression:
- `DashboardObserver`: Affiche les métriques
- `LoggerObserver`: Journalise les événements

```java
network.addObserver(new DashboardObserver());
network.addObserver(new LoggerObserver());
```

### 5. **AOP Logging** 
**Localisation:** `aop/LoggingAspect.java`

Trace automatiquement:
- Appels de méthodes (@Before)
- Retours de méthodes (@After)
- Temps d'exécution (@Around)
- Exceptions (@AfterThrowing)

### 6. **AOP Security** 
**Localisation:** `aop/SecurityAspect.java`

Valide et sécurise:
- Les données d'entrée pour la prédiction
- Les données d'entraînement
- Les transitions d'état

## 🚀 Utilisation

### Compilation et exécution

```bash
# Compiler le projet
mvn clean compile

# Exécuter les tests
mvn test

# Exécuter la démonstration
mvn exec:java -Dexec.mainClass="com.neuralnetwork.demo.NeuralNetworkDemo"
```

### Exemple simple

```java
// Créer le réseau
NeuralNetwork network = new NeuralNetwork(0.5); // 0.5 = taux d'apprentissage

// Ajouter les observateurs
network.addObserver(new DashboardObserver());

// Construire les couches
Layer input = new Layer(2, LayerType.INPUT, new SigmoidActivation());
Layer hidden = new Layer(4, LayerType.HIDDEN, new ReluActivation());
Layer output = new Layer(1, LayerType.OUTPUT, new SigmoidActivation());

network.addLayer(input);
network.addLayer(hidden);
network.addLayer(output);

// Données d'entraînement XOR
double[][] inputs = {{0,0}, {0,1}, {1,0}, {1,1}};
double[][] targets = {{0}, {1}, {1}, {0}};

// Entraîner
network.train(inputs, targets, 100);

// Prédire
double[] prediction = network.predict(new double[]{1, 0});
System.out.println("Prédiction: " + prediction[0]);
```

## 📊 Architecture du Réseau

### Composants principaux

**Neuron:**
- Reçoit des données via des connexions
- Calcule: Y = activation(Σ(Xi * Wi) + bias)
- Supporte la backpropagation

**Connection:**
- Poids (0 à 1)
- Supportage des mises à jour de poids
- Gestion des gradients

**Layer:**
- Groupe de neurones
- Trois types: INPUT, HIDDEN, OUTPUT
- Traitement en parallèle des données

**NeuralNetwork:**
- Gère les couches
- Forward pass (prédiction)
- Backward pass (backpropagation)
- Transitions d'état

## Cycle d'entraînement

1. **Forward Pass**: Les données passent à travers le réseau
2. **Calcul d'erreur**: Comparaison avec les cibles
3. **Backward Pass**: Calcul des gradients via backpropagation
4. **Mise à jour**: Ajustement des poids et biais
5. **Notification**: Les observateurs sont informés de la progression

## 🧪 Tests

Les tests vérifient:
- ✅ Création du réseau
- ✅ Ajout de couches
- ✅ Ajout d'observateurs
- ✅ Transitions d'état
- ✅ Fonctions d'activation
- ✅ Adapter Pattern
- ✅ Traitement des couches
- ✅ Gestion des erreurs

Exécution:
```bash
mvn test
```

## 🛡 Sécurité (AOP)

L'aspect `SecurityAspect` valide:
- Les données ne contiennent pas de NaN ou Infinity
- Les dimensions correspondent
- Les transitions d'état sont contrôlées

## 📈 Améliorations proposées

### 1. **Factory Pattern**
Créer une `NetworkFactory` pour construire des réseaux pré-configurés:

```java
NeuralNetwork network = NetworkFactory.createXORNetwork();
NeuralNetwork network = NetworkFactory.createClassifier(inputSize, outputSize);
```

### 2. **Builder Pattern**
Simplifier la construction:

```java
NeuralNetwork network = new NeuralNetworkBuilder()
    .withLearningRate(0.5)
    .addInputLayer(2)
    .addHiddenLayer(4, new ReluActivation())
    .addOutputLayer(1, new SigmoidActivation())
    .addObserver(new DashboardObserver())
    .build();
```

### 3. **Decorator Pattern**
Ajouter des fonctionnalités sans modifier les classes:

```java
ActivationFunction decorated = new RegularizationDecorator(new SigmoidActivation());
ActivationFunction monitored = new MonitoringDecorator(decorated);
```

### 4. **Template Method Pattern**
Généraliser les algorithmes d'entraînement:

```java
class SGDTrainer extends NetworkTrainer {
    protected void updateWeights() { /* SGD */ }
}
class AdamTrainer extends NetworkTrainer {
    protected void updateWeights() { /* Adam */ }
}
```

### 5. **Singleton Pattern**
Pour les ressources partagées:

```java
public class MetricsCollector {
    private static MetricsCollector instance;
    public static MetricsCollector getInstance() { ... }
}
```

### 6. **Memento Pattern**
Pour sauvegarder/restaurer les états du réseau:

```java
NetworkMemento memento = network.createMemento();
// Modifier le réseau
network.restore(memento); // Restaurer
```

## 📝 Explications des choix de design

### Strategy vs State
- **Strategy** est utilisé pour les fonctions d'activation (interchangeables)
- **State** est utilisé pour les états du réseau (transitions contrôlées)

### Observer pour la notification
- Permet une notification découplée de la progression
- Les observateurs peuvent être ajoutés/retirés dynamiquement

### AOP pour le logging et la sécurité
- Sépare les préoccupations métier de la sécurité/logging
- Applicable sans modification du code métier

## 🔧 Technologies utilisées

- **Java 11+**
- **Maven** pour la gestion des dépendances
- **AspectJ** pour l'AOP
- **JUnit 4** pour les tests
- **SLF4J + Logback** pour le logging

## 📦 Dépendances principales

```xml
<dependency>
    <groupId>org.aspectj</groupId>
    <artifactId>aspectjweaver</artifactId>
    <version>1.9.21</version>
</dependency>

<dependency>
    <groupId>junit</groupId>
    <artifactId>junit</artifactId>
    <version>4.13.2</version>
</dependency>
```

## 🎓 Conclusion

Ce projet démontre:
- La conception orientée objet avancée
- L'application systématique des design patterns
- L'utilisation de l'AOP pour les préoccupations transversales
- Un système de réseau de neurones fonctionnel

Les design patterns rendent le code:
- **Maintenable**: Facile à modifier et étendre
- **Réutilisable**: Les composants peuvent être combinés
- **Testable**: Chaque pattern peut être testé indépendamment
- **Flexible**: Les fonctionnalités peuvent être ajoutées sans modifier le code existant

