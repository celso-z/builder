package builder;

import java.util.Date;

public class PessoaBuilder {

    private Pessoa pessoa;

    public PessoaBuilder() {
        pessoa = new Pessoa();
    }

    public Pessoa build() {
        if (pessoa.getId() == 0) {
            throw new IllegalArgumentException("Id inválido");
        }
        if (pessoa.getNome().equals("")) {
            throw new IllegalArgumentException("Nome inválido");
        }
        return pessoa;
    }

    public PessoaBuilder setId(int id) {
        pessoa.setId(id);
        return this;
    }

    public PessoaBuilder setNome(String nome) {
        pessoa.setNome(nome);
        return this;
    }

    public PessoaBuilder setDataNascimento(Date dataNascimento) {
        pessoa.setDataNascimento(dataNascimento);
        return this;
    }

    public PessoaBuilder setNomeMae(String nomeMae) {
        pessoa.setNomeMae(nomeMae);
        return this;
    }

    public PessoaBuilder setNomePai(String nomePai) {
        pessoa.setNomePai(nomePai);
        return this;
    }

    public PessoaBuilder setCpf(String cpf) {
        pessoa.setCpf(cpf);
        return this;
    }

    public PessoaBuilder setRg(String rg) {
        pessoa.setRg(rg);
        return this;
    }

    public PessoaBuilder setEscolaAnterior(String escolaAnterior) {
        pessoa.setEscolaAnterior(escolaAnterior);
        return this;
    }

    public PessoaBuilder setEnderecoLogradouro(String enderecoLogradouro) {
        pessoa.setEnderecoLogradouro(enderecoLogradouro);
        return this;
    }

    public PessoaBuilder setEnderecoNumero(int enderecoNumero) {
        pessoa.setEnderecoNumero(enderecoNumero);
        return this;
    }

    public PessoaBuilder setEnderecoComplemento(String enderecoComplemento) {
        pessoa.setEnderecoComplemento(enderecoComplemento);
        return this;
    }

    public PessoaBuilder setEnderecoBairro(String enderecoBairro) {
        pessoa.setEnderecoBairro(enderecoBairro);
        return this;
    }

    public PessoaBuilder setEnderecoCidade(String enderecoCidade) {
        pessoa.setEnderecoCidade(enderecoCidade);
        return this;
    }

    public PessoaBuilder setEnderecoUF(String enderecoUF) {
        pessoa.setEnderecoUF(enderecoUF);
        return this;
    }

    public PessoaBuilder setCep(String cep) {
        pessoa.setCep(cep);
        return this;
    }

    public PessoaBuilder setEmail(String email) {
        pessoa.setEmail(email);
        return this;
    }

    public PessoaBuilder setCelular(String celular) {
        pessoa.setCelular(celular);
        return this;
    }

}