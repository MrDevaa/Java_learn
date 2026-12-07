import java.time.DayOfWeek;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

/*
 * =============================================================================
 *  CHAPITRE 10.7 — DATES ET HEURES : java.time (Java 8+)
 * =============================================================================
 *
 *  Oubliez java.util.Date et Calendar (anciens, mutables, piégeux).
 *  Les classes de java.time sont IMMUABLES : chaque opération renvoie un
 *  NOUVEL objet.
 *
 *    LocalDate      : une date          2026-12-07
 *    LocalTime      : une heure         14:30
 *    LocalDateTime  : date + heure      2026-12-07T14:30  (sans fuseau)
 *    ZonedDateTime  : avec fuseau       2026-12-07T14:30+01:00[Europe/Paris]
 *    Instant        : un instant UTC (horodatage machine, logs, base de données)
 *    Period         : durée en années/mois/jours  (âge, abonnement)
 *    Duration       : durée en heures/minutes/secondes (chronomètre)
 *    DateTimeFormatter : formater / parser
 */

public class L07_DatesEtHeures {

    public static void main(String[] args) {

        // Créer
        LocalDate aujourdHui = LocalDate.now();
        LocalDate noel = LocalDate.of(2026, 12, 25);
        LocalTime reunion = LocalTime.of(14, 30);
        LocalDateTime rdv = LocalDateTime.of(noel, reunion);
        System.out.println("Aujourd'hui : " + aujourdHui + " | RDV : " + rdv);

        // Calculer (immuable : on récupère le résultat)
        LocalDate dansUnMois = aujourdHui.plusMonths(1).minusDays(2);
        System.out.println("Dans un mois moins 2 jours : " + dansUnMois);
        System.out.println("Dernier jour du mois : " + aujourdHui.with(TemporalAdjusters.lastDayOfMonth()));
        System.out.println("Lundi prochain : " + aujourdHui.with(TemporalAdjusters.next(DayOfWeek.MONDAY)));

        // Comparer
        System.out.println("Noël est-il passé ? " + noel.isBefore(aujourdHui));
        System.out.println("Jours avant Noël : " + ChronoUnit.DAYS.between(aujourdHui, noel));
        System.out.println("2028 bissextile ? " + LocalDate.of(2028, 1, 1).isLeapYear());

        // Period : calculer un âge
        LocalDate naissance = LocalDate.of(1995, 4, 12);
        Period age = Period.between(naissance, aujourdHui);
        System.out.printf("Âge : %d ans, %d mois, %d jours%n", age.getYears(), age.getMonths(), age.getDays());

        // Duration : mesurer un temps d'exécution
        Instant debut = Instant.now();
        long somme = 0;
        for (int i = 0; i < 5_000_000; i++) {
            somme += i;
        }
        Duration duree = Duration.between(debut, Instant.now());
        System.out.println("Calcul (" + somme + ") en " + duree.toMillis() + " ms");
        System.out.println("Film de 2h15 = " + Duration.ofMinutes(135));

        // Formater et parser
        DateTimeFormatter francais = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy 'à' HH'h'mm", Locale.FRENCH);
        System.out.println(rdv.format(francais));

        DateTimeFormatter saisie = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dateSaisie = LocalDate.parse("14/07/2026", saisie);
        System.out.println("Date lue : " + dateSaisie + " (" + dateSaisie.getDayOfWeek() + ")");

        // Fuseaux horaires
        ZonedDateTime paris = ZonedDateTime.of(rdv, ZoneId.of("Europe/Paris"));
        ZonedDateTime tokyo = paris.withZoneSameInstant(ZoneId.of("Asia/Tokyo"));
        System.out.println("Paris : " + paris.toLocalTime() + " -> Tokyo : " + tokyo.toLocalTime());
    }
}
