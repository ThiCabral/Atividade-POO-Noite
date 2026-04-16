//Por Gabriel Torriani e Thiago Cabral

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GerenciarControlePonto {
    public static void main(String[] args) throws InterruptedException {
Gerente gerente = new Gerente();
gerente.setNome("Pablo");
gerente.setDocumento("123456789");
gerente.setEmail("Pablo.PedoPedroPe@gmail.com");
gerente.setIdFunc(1);

gerente.setLogin("Pablo.gerente");
gerente.setSenha("Pablo123");

    Secretaria secretaria = new  Secretaria();
    secretaria.setNome("Maria");
    secretaria.setDocumento("1010203040");
    secretaria.setEmail("maria.067@gmail.com");
    secretaria.setTelefone("19998387644");
    secretaria.setRamal("6767");

    Operador operador = new Operador();
    operador.setNome("Pedro");
    operador.setDocumento("1456777678");
    operador.setEmail("Pedro.pablo@gmail.com");
    operador.setValorHora(67.50);



    RegistroPonto regGerente = new RegistroPonto();
    regGerente.setFunc(gerente);
    regGerente.setDataRegistro(LocalDate.now());
    regGerente.setHoraEntrada(LocalDateTime.now());
    regGerente.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");

    RegistroPonto regOperador = new RegistroPonto();
    regOperador.setFunc(operador);
    regOperador.setDataRegistro(LocalDate.now());
    regOperador.setHoraEntrada(LocalDateTime.now());
    regOperador.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");

    RegistroPonto regSecretaria = new RegistroPonto();
    regSecretaria.setFunc(secretaria);
    regSecretaria.setDataRegistro(LocalDate.now());
    regSecretaria.setHoraEntrada(LocalDateTime.now());
    regSecretaria.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");

    regGerente.setHoraSaida(LocalDateTime.now());
    regGerente.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");
    regOperador.setHoraSaida(LocalDateTime.now());
    regOperador.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");
    regSecretaria.setHoraSaida(LocalDateTime.now());
    regSecretaria.ApresentarRegistroPonto();
    Thread.sleep(1000);
    System.out.println("=====================================================");


    }


}
