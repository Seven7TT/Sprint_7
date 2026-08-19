public class CreateCourier {

    private String login;
    private String password;
    private String firstName;

    /* По комментарию
    Можно использовать библиотеку lombok для лаконичности
    Можно улучшить

    При запуске получаю ошибку
java: java.lang.ExceptionInInitializerError
com.sun.tools.javac.code.TypeTag :: UNKNOWN
Попытался выяснить: возникает из-за конфликта версий Lombok и компилятора Java

За рекомендацию благодарю

     */

    public CreateCourier(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
    }

    public CreateCourier() {

    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}
