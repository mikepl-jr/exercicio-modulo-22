import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Principal {
   public static void main(String[] args) {
       LocalDateTime dataEHora = LocalDateTime.now();
       Evento evento = new Evento("Mike",dataEHora,DiaDaSemana.QUINTA);
       evento.exibirEvento();

       LocalDateTime plus5 = dataEHora.plusDays(5);
       DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
       System.out.println("Daqui a 5 dias: " + plus5.format(formatter));

       ZonedDateTime origem = dataEHora.atZone(ZoneId.systemDefault());
       ZonedDateTime saoPaulo = origem.withZoneSameInstant(ZoneId.of("America/Sao_Paulo"));
       System.out.println("(BRT): " + saoPaulo.format(formatter));

       ZonedDateTime gmt = origem.withZoneSameInstant(ZoneId.of("GMT"));
       System.out.println("(GMT): " + gmt.format(formatter));
    }
}
