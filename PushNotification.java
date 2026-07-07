public record PushNotification(String token, String mensaje)//creacion de la clase pushnotification en donde se implementan los atributos token y mensaje
        implements Notification {//implementacion de la interfaz Notification

    public PushNotification {//creacion del metodo pushnotification, agregando validacion de token y uan excepcion con throw del token invalido

        if (token == null || token.isBlank()) {
            throw new IllegalArgumentException("Token inválido");
        }

    }

}
