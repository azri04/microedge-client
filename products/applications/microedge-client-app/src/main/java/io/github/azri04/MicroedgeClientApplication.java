package io.github.azri04;

import io.micronaut.context.ApplicationContext;
import io.micronaut.runtime.Micronaut;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

//--module-path
//        /home/lzrd/SDK/javafx-sdk-25.0.3/lib
//        --add-modules
//        javafx.controls,javafx.fxml
//        --enable-native-access=javafx.graphics

public class MicroedgeClientApplication extends Application {

    private ApplicationContext applicationContext;

    static void main(String[] args) {
        launch(args);
    }

    @Override
    public void init() {
        applicationContext = Micronaut.run();
    }

    @Override
    public void start(Stage stage) {

        var loader = new FXMLLoader(
                MicroedgeClientApplication.class.getResource("/main.fxml")
        );

        loader.setControllerFactory(applicationContext::getBean);

        try {
            var scene = new javafx.scene.Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle("Microedge Client");
            stage.show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void stop() {
        applicationContext.stop();
    }
}
