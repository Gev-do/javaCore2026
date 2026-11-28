package Homework.employee1.exception;

    public class InvalidSalaryException extends RuntimeException {

        public InvalidSalaryException(String message) {
            super(message);
        }
    }