public class Main {
    public static void main(String[] args) {
        AdministrativeEmployee adm = new AdministrativeEmployee(1, "Анастасия Жерновая", "zhern@yandex.ru");
        ResearchAssociate res = new ResearchAssociate(2, "Павел Арбузов", "pavel@yandex.ru", "Теория автоматов");
        System.out.println(adm);
        System.out.println(res);
    }
}