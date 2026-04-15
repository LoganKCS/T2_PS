package edu.pe.cibertec.saucedemo.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.steps.*;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

public class TestHooks {

    
    private static final AtomicBoolean listenerRegistered = new AtomicBoolean(false);

    @Before
    public void setTheStage(Scenario scenario) {
        if (!listenerRegistered.getAndSet(true)) {
            BaseStepListener listener = new BaseStepListener(new File("target"));
            StepEventBus.getParallelEventBus().registerListener(listener);
            StepEventBus.getEventBus().registerListener(listener);
        }
        OnStage.setTheStage(new OnlineCast());
        System.out.println("Stating Scenarios +" + scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("Finished Scenarios +" + scenario.getName() + " | Status: " + scenario.getStatus());
        try {
            OnStage.drawTheCurtain();
        } catch (Exception ignored) {
        }
    }
}

