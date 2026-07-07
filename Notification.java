public sealed interface Notification //creacion de la clase/interfaz sealed donde se permitira que solo las clases EmailNotification, SmsNotification y PushNotification puedan implementarla
        permits EmailNotification, SmsNotification, PushNotification {
}