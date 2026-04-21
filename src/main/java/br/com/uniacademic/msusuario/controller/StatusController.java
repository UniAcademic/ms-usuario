package br.com.uniacademic.msusuario.controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.lang.management.ManagementFactory;
import java.net.InetAddress;
import java.time.LocalDateTime;

@Hidden
@Controller
public class StatusController {

    @Value("${spring.application.name:UniAcademic}")
    private String appName;

    @Value("${spring.application.version}")
    private String version;

    private final Environment environment;

    public StatusController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/status")
    public String status(Model model) throws Exception {

        String activeProfiles = String.join(",", environment.getActiveProfiles());
        if (activeProfiles.isBlank()) {
            activeProfiles = "default";
        }

        String host = InetAddress.getLocalHost().getHostName();

        long uptimeMillis = ManagementFactory.getRuntimeMXBean().getUptime();
        String uptime = formatUptime(uptimeMillis);

        model.addAttribute("environment", activeProfiles.toUpperCase());
        model.addAttribute("version", version);
        model.addAttribute("appName", appName);
        model.addAttribute("host", host);
        model.addAttribute("uptime", uptime);
        model.addAttribute("timestamp", LocalDateTime.now());

        return "status";
    }

    private String formatUptime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;

        return hours + "h " + (minutes % 60) + "m " + (seconds % 60) + "s";
    }
}