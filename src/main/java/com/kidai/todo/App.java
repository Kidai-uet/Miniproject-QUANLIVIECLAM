package com.kidai.todo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        // Đọc file giao diện fxml (Nhớ đường dẫn phải khớp cấu trúc thư mục)
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/com/kidai/todo/todo-view.fxml"));

        // Tạo cái khung cửa sổ kích thước 400x500
        Scene scene = new Scene(fxmlLoader.load(), 400, 500);

        stage.setTitle("App Quản Lý Việc Làm - Kidai");
        stage.setScene(scene);
        stage.show(); // Hiện lên!
    }

    public static void main(String[] args) {
        launch();
    }
}