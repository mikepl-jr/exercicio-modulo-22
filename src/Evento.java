import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private String nome;
    private LocalDateTime dataHora;
    private DiaDaSemana diaDaSemana;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public Evento(String nome, LocalDateTime dataHora, DiaDaSemana diaDaSemana) {
        this.nome = nome;
        this.dataHora = dataHora;
        this.diaDaSemana = diaDaSemana;
    }
    public void exibirEvento(){
        System.out.println("Nome: " + nome);
        System.out.println("Dia da semana: " + diaDaSemana.getDescricao());
        System.out.println("Data e Hora: " + dataHora.format(formatter));
    }
}
