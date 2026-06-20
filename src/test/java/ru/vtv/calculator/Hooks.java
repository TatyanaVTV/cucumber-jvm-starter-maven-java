package ru.vtv.calculator;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Hooks {
    @Before
    public void beforeScenario(Scenario scenario) {
        log.info("=== Начинаем сценарий: {} ===", scenario.getName());
        log.info("Теги: {}", scenario.getSourceTagNames());
    }

    @After
    public void afterScenario(Scenario scenario) {
        log.info("=== Сценарий завершён: {} (Статус: {}) ===", scenario.getName(), scenario.getStatus());
    }
}
