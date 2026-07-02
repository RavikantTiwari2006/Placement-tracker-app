package rkt.org.placementtrackers.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
       private JavaMailSender javaMailSender;

    public void sendSelectedEmail(String toEmail, String candidateName, String companyName, String jobRole) {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject("Congratulations! You have been selected at " + companyName);
        mail.setText(
                "Dear " + candidateName + ",\n\n" +
                        "Congratulations! We are pleased to inform you that you have been selected for the position of "
                        + jobRole + " at " + companyName + ".\n\n" +
                        "Our team will contact you soon with further details regarding your offer and onboarding process.\n\n" +
                        "We wish you great success in your career.\n\n" +
                        "Best Regards,\n" +
                        companyName + " Recruitment Team");
        javaMailSender.send(mail);
    }
    public void sendRejectedEmail(String toEmail, String name, String companyName) {

        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject("Application Update from " + companyName);
        mail.setText(
                "Dear " + name + ",\n\n" +
                        "Thank you for participating in the interview process at " + companyName + ". " +
                        "After careful consideration, we regret to inform you that you have not been selected for this position.\n\n" +
                        "We appreciate your interest in our organization and wish you all the best in your future endeavors.\n\n" +
                        "Best Regards,\n" +
                        companyName + " Recruitment Team"
        );
        javaMailSender.send(mail);
    }
}
