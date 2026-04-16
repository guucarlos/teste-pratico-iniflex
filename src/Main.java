import model.Funcionario;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // Formatadores
    private static final DateTimeFormatter DATA_FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final NumberFormat SALARIO_FORMATO = NumberFormat.getInstance(new Locale("pt", "BR"));


    public static void main(String[] args) {

        // 3.1 - Inserir todos os funcionarios
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloisa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        // 3.2 - Remover funcionario "João"
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        // 3.3 - Imprimir todos os funcionarios
        System.out.println("===============================================");
        System.out.println("============= Lista de Funcionários ===========");
        System.out.println("===============================================");

        for (Funcionario f : funcionarios) {
            System.out.printf("Nome: %-10s | Nascimento: %-10s | Salário: %-10s | Função: %s%n",
                    f.getNome(),
                    f.getDataNascimento().format(DATA_FORMATO),
                    SALARIO_FORMATO.format(f.getSalario()),
                    f.getFuncao());
        }

        // 3.4 - Aumento do salário de 10%
        funcionarios.forEach(f -> f.setSalario(f.getSalario().multiply(new BigDecimal("1.10"))));

        // 3.5 - Agrupar funcionários por função (MAP)
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // 3.6 – Imprimir agrupados por função
        System.out.println("===============================================");
        System.out.println("============= Agrupados por função ===========");
        System.out.println("===============================================");
        porFuncao.forEach((funcao, lista) -> {
            System.out.println("------------------------------------------");
            System.out.println(funcao);
            lista.forEach(f ->
                    System.out.printf("%-10s | %s | %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(DATA_FORMATO),
                            SALARIO_FORMATO.format(f.getSalario())));
        });

        // 3.8 – Aniversariantes dos meses 10 e 12
        System.out.println("===============================================");
        System.out.println("==== Aniversariantes em Outubro e Dezembro ====");
        System.out.println("===============================================");

        funcionarios.stream()
                .filter(f -> {
                    Month mes = f.getDataNascimento().getMonth();
                    return mes == Month.OCTOBER || mes == Month.DECEMBER;
                })
                .forEach(f ->
                        System.out.printf("%-10s | %s%n",
                                f.getNome(),
                                f.getDataNascimento().format(DATA_FORMATO)));

        // 3.9 – Funcionário mais velho
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElseThrow();

        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();

        System.out.println("===============================================");
        System.out.println("============ Funcionário mais velho ===========");
        System.out.println("===============================================");
        System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);

        // 3.10 – Lista por ordem alfabética
        System.out.println("===============================================");
        System.out.println("======= Funcionário em ordem alfabética =======");
        System.out.println("===============================================");

        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(f ->
                        System.out.printf("%-10s | %s | R$ %s%n",
                                f.getNome(),
                                f.getDataNascimento().format(DATA_FORMATO),
                                SALARIO_FORMATO.format(f.getSalario())));

        // 3.11 – Total dos salários
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("===============================================");
        System.out.println("============== Total dos salários =============");
        System.out.println("===============================================");
        System.out.printf("Total: R$ %s%n", SALARIO_FORMATO.format(totalSalarios));

        // 3.12 – Salários mínimos por funcionário
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("===============================================");
        System.out.println("======== Salário mínimo por funcionário =======");
        System.out.println("===============================================");
        funcionarios.forEach(f -> {
            BigDecimal quantosSalario = f.getSalario()
                    .divide(salarioMinimo, 2, 4);
            System.out.printf("%-10s -> %s salários mínimos%n",
                    f.getNome(),
                    SALARIO_FORMATO.format(quantosSalario));
        });
    }
}