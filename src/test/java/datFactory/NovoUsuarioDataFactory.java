package datFactory;

import Pojo.ProdutoPojo;
import Pojo.UsuarioPojo;

public class NovoUsuarioDataFactory {

    public static UsuarioPojo criarNovoUsuario (String login) {
        UsuarioPojo usuarioNovo = new UsuarioPojo();
        usuarioNovo.setUsuarioLogin (login);
        usuarioNovo.setUsuarioSenha("123456");
        usuarioNovo.setUsuarioNome("Wellington Silva");

        return (usuarioNovo);
    }
}