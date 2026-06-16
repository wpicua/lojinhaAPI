package datFactory;

import Pojo.ProdutoPojo;
import Pojo.UsuarioPojo;

public class UsuarioDataFactory {

    public static UsuarioPojo criarUsuarioAdministrador () {
        UsuarioPojo usuario = new UsuarioPojo();
        usuario.setUsuarioLogin ("admin");
        usuario.setUsuarioSenha("admin");
        usuario.setUsuarioNome("admin");

        return (usuario);
    }
}
