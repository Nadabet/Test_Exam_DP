package com.neuralnetwork.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

/**
 * AOP Aspect pour la sécurisation
 * Valide et protège les accès aux méthodes sensibles
 */
@Aspect
public class SecurityAspect {

    /**
     * Pointcut pour les méthodes de prédiction
     */
    @Pointcut("execution(* com.neuralnetwork.network.NeuralNetwork.predict(..))")
    public void predictMethods() {}

    /**
     * Pointcut pour les méthodes d'entraînement
     */
    @Pointcut("execution(* com.neuralnetwork.network.NeuralNetwork.train(..))")
    public void trainMethods() {}

    /**
     * Pointcut pour les méthodes de modification d'état
     */
    @Pointcut("execution(* com.neuralnetwork.network.NeuralNetwork.setState(..))")
    public void setStateMethods() {}

    @Before("predictMethods()")
    public void securePredict(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        // Validation des données d'entrée
        if (args.length > 0 && args[0] instanceof double[]) {
            double[] input = (double[]) args[0];

            // Vérifier que les valeurs sont finies
            for (double value : input) {
                if (!Double.isFinite(value)) {
                    throw new SecurityException("Entrée invalide détectée: " + value);
                }
            }

            System.out.println("[SECURITY] Validation de prédiction réussie");
        }
    }

    @Before("trainMethods()")
    public void secureTrain(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        // Validation des données d'entraînement
        if (args.length >= 2) {
            if (args[0] instanceof double[][]) {
                double[][] inputs = (double[][]) args[0];
                double[][] targets = (double[][]) args[1];

                // Vérifier les dimensions
                if (inputs.length != targets.length) {
                    throw new SecurityException("Mismatch entre entrées et cibles");
                }

                // Vérifier que les valeurs sont finies
                for (double[] input : inputs) {
                    for (double value : input) {
                        if (!Double.isFinite(value)) {
                            throw new SecurityException("Données d'entraînement invalides");
                        }
                    }
                }

                System.out.println("[SECURITY] Validation d'entraînement réussie");
            }
        }
    }

    @Before("setStateMethods()")
    public void secureStateChange(JoinPoint joinPoint) {
        System.out.println("[SECURITY] Contrôle de changement d'état");
    }
}

