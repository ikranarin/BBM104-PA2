/**
 * Custom exception for when there is not enough food
 */
class NotEnoughFoodException extends Exception {
    public NotEnoughFoodException(String message) {
        super(message);
    }
}

/**
 * Custom exception for when a person is not found
 */
class PersonNotFoundException extends Exception {
    public PersonNotFoundException(String message) {
        super(message);
    }
}

/**
 * Custom exception for when an animal is not found
 */
class AnimalNotFoundException extends Exception {
    public AnimalNotFoundException(String message) {
        super(message);
    }
}

/**
 * Custom exception for when an operation is not authorized
 */
class UnauthorizedOperationException extends Exception {
    public UnauthorizedOperationException(String message) {
        super(message);
    }
}