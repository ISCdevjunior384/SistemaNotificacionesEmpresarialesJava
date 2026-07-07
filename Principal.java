
public class Principal {

    public static void main(String[] args) {

        Notification[] notifications = {
            //Informacion del cliente uno
                new EmailNotification(
                        "usuario1@empresa.com",
                        "Promoción",
                        "Descuento del 20%"),

                new SmsNotification(
                        "1233216767",
                        "Su código es 1234"),

                new PushNotification(
                        "abc123pass0",
                        "Tiene una nueva actualización"),
            //Informacion del cliente dos
                new EmailNotification(
                        "cliente@empresa.com",
                        "Factura",
                        "Su factura ya está disponible"),

                new SmsNotification(
                        "5587654321",
                        "Pago recibido"),

                new PushNotification(
                        "token456",
                        "Nuevo mensaje"),

                new PushNotification(
                        "token789",
                        "Bienvenido")
        };

        int correos = 0;
        int sms = 0;
        int push = 0;

        for (Notification n : notifications) {

            switch (n) {

                case EmailNotification e -> correos++;

                case SmsNotification s -> sms++;

                case PushNotification p -> push++;

            }

        }

        System.out.println("----------- INFORMACION GENERAL ---------");
        System.out.println("Correos enviados: " + correos);
        System.out.println("SMS enviados: " + sms);
        System.out.println("Push enviados: " + push);
        System.out.println("Total: " + notifications.length);

    }

}
