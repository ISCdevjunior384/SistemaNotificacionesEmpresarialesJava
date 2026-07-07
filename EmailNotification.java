public record EmailNotification(String correo, String asunto, String mensaje)//creacion de la clase emailnotification en donde se implementan los atributos correo, asunto y mensaje
        implements Notification {//imlementacion de la interfaz Notification

    public EmailNotification {//creacion del metodo emailnotification, agregando validacion de correo y una excepcion con throw del correo invalido

        if (correo == null || !correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Correo inválido");
        }

    }

}
