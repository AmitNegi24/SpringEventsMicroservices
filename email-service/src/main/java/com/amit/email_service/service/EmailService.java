package com.amit.email_service.service;

import com.amit.base_domains.dto.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(Order order) {
        System.out.println("Sending email to: " + order.getEmail());

        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom("negi0026@gmail.com");
            helper.setTo(order.getEmail());
            helper.setSubject("Order Confirmation");

            // 👇 HTML content
            String htmlContent =
                    "<html>" +
                            "<body style='font-family: Arial;'>" +
                            "<h2 style='color: green;'>Order Confirmed ✅</h2>" +
                            "<p>Hello " + order.getUserName() + ",</p>" +
                            "<p>Your order has been placed successfully of your product  " +order.getName()+".</p>" +
                            "<p><b>Order ID:</b> " + order.getOrderId() + "</p>" +
                            "<p><b>Amount:</b> ₹" + order.getPrice() + "</p>" +
                            "<br/>" +
                            "<p>Thank you for shopping with us!</p>" +
                            "</body>" +
                            "</html>";

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


