package br.seuprojeto.cadastro.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class BackupService {

    @Value("${backup.folder}")
    private String backupFolder;

    @Value("${backup.db.name}")
    private String dbName;

    @Value("${backup.db.user}")
    private String dbUser;

    @Value("${backup.db.password}")
    private String dbPassword;

    @Value("${backup.pg_dump.path}")
    private String pgDumpPath;

    @Scheduled(cron = "0 0 23 * * *")
    public void executarBackup() {

        System.out.println("[BackupService] Iniciando backup...");

        try {
            File pasta = new File(backupFolder);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date());
            String filePath = backupFolder + "/backup_" + timestamp + ".sql";

            String[] cmd = {
                    pgDumpPath,
                    "-h", "localhost",
                    "-p", "5432",
                    "-U", dbUser,
                    "-F", "c",
                    "-f", filePath,
                    dbName
            };

            ProcessBuilder pb = new ProcessBuilder(cmd);
            pb.environment().put("PGPASSWORD", dbPassword);

            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                System.out.println("[BackupService] Backup criado: " + filePath);
            } else {
                System.out.println("[BackupService] Erro ao criar backup. Código: " + exitCode);
            }

        } catch (Exception e) {
            System.out.println("[BackupService] Erro durante o backup:");
            e.printStackTrace();
        }
    }
}
