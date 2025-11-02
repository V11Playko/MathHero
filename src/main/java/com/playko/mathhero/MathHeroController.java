package com.playko.mathhero;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MathHeroController {

    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("¡Bienvenido a MathHero! Pronto podrás poner a prueba tus habilidades matemáticas.");
    }
}
