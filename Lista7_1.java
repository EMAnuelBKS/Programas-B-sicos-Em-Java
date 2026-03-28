/*Em um sistema de loja, há 3 tipos de usuário: gerente, funcionário e cliente. Todo
usuário tem nome e senha. O cliente possui, além do nome e senha, outros dados cadastrais.
O funcionário possui métodos relacionados a venda de produtos. O gerente pode fazer tudo
que o funcionário pode e também fechamento do caixa. Como é a hierarquia de herança desse
sistema no que se refere a controle de usuários? */

/**
 * A classe Usuario é a classe base para todos os tipos de usuários do sistema.
 * Contém os atributos comuns a todos: nome e senha.
 */
class Usuario {
    protected String nome;
    protected String senha;

    public Usuario(String nome, String senha) {
        this.nome = nome;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }
}

/**
 * A classe Cliente herda de Usuario e adiciona outros dados cadastrais.
 */
class Cliente extends Usuario {
    private String endereco;
    private String telefone;
    private String email;

    public Cliente(String nome, String senha, String endereco, String telefone, String email) {
        // Chama o construtor da classe mãe (Usuario)
        super(nome, senha);
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    // Métodos para acessar os dados cadastrais (getters)
    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }
}

/**
 * A classe Funcionario herda de Usuario e possui métodos relacionados a vendas.
 */
class Funcionario extends Usuario {

    public Funcionario(String nome, String senha) {
        // Chama o construtor da classe mãe (Usuario)
        super(nome, senha);
    }

    public void realizarVenda(String produto) {
        System.out.println("O funcionário " + this.nome + " realizou a venda do produto: " + produto);
    }

    public void consultarEstoque(String produto) {
        System.out.println("O funcionário " + this.nome + " está consultando o estoque do produto: " + produto);
    }
}

/**
 * A classe Gerente herda de Funcionario. Isso significa que o Gerente
 * pode fazer tudo que um Funcionario pode, além de suas próprias tarefas específicas.
 */
class Gerente extends Funcionario {

    public Gerente(String nome, String senha) {
        // Chama o construtor da classe mãe (Funcionario)
        super(nome, senha);
    }

    // Método específico do Gerente
    public void fecharCaixa() {
        System.out.println("O gerente " + this.nome + " está realizando o fechamento do caixa.");
    }
}