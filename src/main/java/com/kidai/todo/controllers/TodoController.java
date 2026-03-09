package com.kidai.todo.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class TodoController {

    // Khai báo các biến tương ứng với fx:id bên file giao diện FXML
    @FXML private TextField txtNewTask;
    @FXML private ListView<String> listTasks;

    // Hàm chạy khi bấm nút "Thêm"
    @FXML
    protected void handleAddTask() {
        String task = txtNewTask.getText();
        if (!task.isEmpty()) {
            listTasks.getItems().add(task); // Nhét vào danh sách hiển thị
            txtNewTask.clear(); // Xóa trắng ô nhập
            System.out.println("Đã thêm việc: " + task);
        }
    }

    // Hàm chạy khi bấm nút "Xóa"
    @FXML
    protected void handleDeleteTask() {
        // Xem thằng nào đang được bôi đen (chọn)
        int selectedIndex = listTasks.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            System.out.println("Đã xóa việc: " + listTasks.getItems().get(selectedIndex));
            listTasks.getItems().remove(selectedIndex); // Xóa nó khỏi danh sách
        }
    }
}