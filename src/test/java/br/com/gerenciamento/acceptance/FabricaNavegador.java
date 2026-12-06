package br.com.gerenciamento.acceptance;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

final class FabricaNavegador {

    private static final List<String> CAMINHOS_BRAVE = List.of(
            "/usr/bin/brave-browser",
            "/usr/bin/brave-browser-stable",
            "/usr/bin/brave",
            "/opt/brave.com/brave/brave-browser",
            "/opt/brave.com/brave/brave",
            "/snap/bin/brave");

    private FabricaNavegador() {
    }

    static WebDriver abrir() {
        ChromeOptions opcoes = new ChromeOptions();
        for (String caminho : CAMINHOS_BRAVE) {
            if (Files.isExecutable(Paths.get(caminho))) {
                opcoes.setBinary(caminho);
                break;
            }
        }
        return new ChromeDriver(opcoes);
    }
}
