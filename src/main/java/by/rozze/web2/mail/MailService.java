package by.rozze.web2.mail;

import by.rozze.web2.model.Point;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

public class MailService {
    private static final String MAILSERVER_ADDR = "smtp.mail.ru";
    private static final String MAILSERVER_PORT = "587";
    private static final String MAILSERVER_IDENTITY = "your@email.addr.com";
    private static final String MAILSERVER_LOGIN = "your@email.addr.com";
    private static final String MAILSERVER_PASSWD = "password";
    private static final Logger LOG = Logger.getLogger(String.valueOf(MailService.class));

    public static void sendStatistics(List<Point> points) {
        String subject = "Статистика проверок точек";
        String message = buildStatisticsMessage(points);
        sendMail(subject, message);
    }

    private static void sendMail(String theSubject, String theMessage) {
        Properties props = new Properties();
        props.put("mail.smtp.user", MAILSERVER_IDENTITY);
        props.put("mail.smtp.host", MAILSERVER_ADDR);
        props.put("mail.smtp.port", MAILSERVER_PORT);
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.debug", "true");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.socketFactory.port", MAILSERVER_PORT);
        props.put("mail.smtp.ssl.trust", MAILSERVER_ADDR);

        SMTPAuthenticator auth = new SMTPAuthenticator();
        Session session = Session.getInstance(props, auth);
        session.setDebug(false);

        try {
            MimeMessage msg = new MimeMessage(session);
            msg.setText(theMessage);
            msg.setSubject(theSubject);
            msg.setFrom(new InternetAddress(MAILSERVER_IDENTITY));
            msg.addRecipient(Message.RecipientType.TO, new InternetAddress(MailService.MAILSERVER_LOGIN));

            Transport transport = session.getTransport("smtp");
            transport.connect(MAILSERVER_ADDR, Integer.parseInt(MAILSERVER_PORT),
                    MAILSERVER_LOGIN, MAILSERVER_PASSWD);
            transport.sendMessage(msg, msg.getAllRecipients());
            transport.close();

            LOG.info("Статистика отправлена на почту");

        } catch (MessagingException e) {
            LOG.severe("Ошибка отправки email: " + e.getMessage());
        }
    }

    private static String buildStatisticsMessage(List<Point> points) {
        long total = points.size();
        long hits = points.stream().filter(Point::isHit).count();
        double percentage = total > 0 ? (double) hits / total * 100 : 0;

        StringBuilder sb = new StringBuilder();
        sb.append("    СТАТИСТИКА ПРОВЕРОК    \n\n");

        sb.append("    Общая статистика:    \n");
        sb.append("    Всего проверок: ").append(total).append("\n");
        sb.append("    Попаданий: ").append(hits).append(" \n");
        sb.append("    Промахов: ").append(total - hits).append(" \n");
        sb.append("    Процент попаданий: ").append(String.format("%.1f", percentage)).append("% \n\n");

        sb.append("Последние 10 проверок:\n");
        points.stream().limit(10).forEach(p -> {
            String status = p.isHit() ? "✅ ПОПАДАНИЕ" : "❌ ПРОМАХ";
            String pointInfo = String.format("(%.2f, %.2f, %.2f)", p.getX(), p.getY(), p.getR());
            sb.append(String.format("   %s %s - %s\n",
                    pointInfo, status, p.getTimestamp()));
        });

        return sb.toString();
    }

    static class SMTPAuthenticator extends Authenticator {
        public PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(MAILSERVER_LOGIN, MAILSERVER_PASSWD);
        }
    }
}