package br.edu.ifba.saj.fwads.util;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import jakarta.validation.Validation;

/**
 * Utilitário para validação de entidades usando Jakarta Validation
 */
public class ValidationUtil {
    
    private static final ValidatorFactory validatorFactory = 
        Validation.buildDefaultValidatorFactory();
    private static final Validator validator = validatorFactory.getValidator();
    
    static {
        // Ensure Runtime reflects all module opens
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (validatorFactory != null) {
                validatorFactory.close();
            }
        }));
    }
    
    /**
     * Valida uma entidade e retorna lista com mensagens de erro
     * @param entity A entidade a validar
     * @return Lista com mensagens de erro (vazia se válida)
     */
    public static <T> List<String> validate(T entity) {
        Set<ConstraintViolation<T>> violations = validator.validate(entity);
        return violations.stream()
            .map(v -> v.getPropertyPath() + ": " + v.getMessage())
            .collect(Collectors.toList());
    }
    
    /**
     * Verifica se uma entidade é válida
     * @param entity A entidade a validar
     * @return true se válida, false caso contrário
     */
    public static <T> boolean isValid(T entity) {
        return validator.validate(entity).isEmpty();
    }
    
    /**
     * Retorna uma string formatada com todos os erros
     * @param entity A entidade a validar
     * @return String com erros separados por quebra de linha
     */
    public static <T> String getErrorMessage(T entity) {
        List<String> erros = validate(entity);
        if (erros.isEmpty()) {
            return "";
        }
        return String.join("\n", erros);
    }
}
