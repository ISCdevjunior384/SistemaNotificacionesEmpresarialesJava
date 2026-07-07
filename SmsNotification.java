public record SmsNotification(String telefono, String mensaje)//creacion de la clase smsnotification en donde se implementan los atributos telefono y mensaje
        implements Notification { //implementacion de la interfaz Notification

    public SmsNotification {//creacion del metodo smsnotification, agregando validacion de datos con una longitud de 10 caracteres y lanzando una excepcion con throw del telefono invalido

        if (telefono == null || !telefono.matches("\\d{10}")) {
            throw new IllegalArgumentException("Número telefónico inválido");
        }

    }

}
