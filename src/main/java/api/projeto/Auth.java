package api.projeto;

public class Auth {

    public boolean login(String usuario, String senha){

        if(usuario.isEmpty() || senha.isEmpty()){
            return false;
        }

        return usuario.equals("admin") && senha.equals("123");
    }

    public boolean emailValido(String email){
        return email.contains("@");
    }
}