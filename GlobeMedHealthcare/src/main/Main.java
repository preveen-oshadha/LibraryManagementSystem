package main;

// Adapter imports
import adapter.*;
import claims.ApprovalHandler;
import claims.ClaimHandler;
import claims.InsuranceHandler;
import claims.PaymentHandler;
import claims.ValidationHandler;

// Command imports
import command.*;

// Model imports
import models.*;
import reports.FinancialReportVisitor;
import roles.AdminRole;
import roles.DoctorRole;
import roles.NurseRole;
import roles.User;
import security.AppSecurityManager;
import security.BasicDataSource;
import security.DataSource;
import security.EncryptionDecorator;
import security.LoggingDecorator;
import gui.LoginFrame;

public class Main {

    public static void main(String[] args) {

        // Launch GUI
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });

        System.out.println("GUI Launched. Console session ended.");
    }
}