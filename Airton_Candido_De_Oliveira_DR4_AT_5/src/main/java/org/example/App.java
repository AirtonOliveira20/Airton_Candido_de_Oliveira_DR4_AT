package org.example;


public class App 
{
    public static void main( String[] args )
    {
        NotificationService service = new NotificationService();

        service.notifyUser(NotificationEnum.EMAIL, "Teste Email");
        service.notifyUser(NotificationEnum.SMS, "Teste SMS");
        service.notifyUser(NotificationEnum.PUSH, "TESTE Push");
    }
}