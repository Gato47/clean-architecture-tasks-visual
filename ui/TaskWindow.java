package ui;

import javax.swing.*;
import java.awt.*;
import domain.entity.Task;
import domain.usecase.*;
import data.InMemoryTaskRepository;

public class TaskWindow extends JFrame {

    private JTextField idField;
    private JTextField descriptionField;
    private JTextArea outputArea;

    private AddTaskUseCase addUseCase;
    private RemoveTaskUseCase removeUseCase;
    private ListTasksUseCase listUseCase;

    public TaskWindow() {
        super("TODO List - Clean Architecture");

        InMemoryTaskRepository repo = new InMemoryTaskRepository();

        addUseCase = new AddTaskUseCase(repo);
        removeUseCase = new RemoveTaskUseCase(repo);
        listUseCase = new ListTasksUseCase(repo);

        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Descripción:"));
        descriptionField = new JTextField();
        inputPanel.add(descriptionField);

        JButton addButton = new JButton("Agregar");
        JButton removeButton = new JButton("Eliminar");

        inputPanel.add(addButton);
        inputPanel.add(removeButton);

        add(inputPanel, BorderLayout.NORTH);

        outputArea = new JTextArea();
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> onAdd());
        removeButton.addActionListener(e -> onRemove());

        refreshList();
    }

    private void onAdd() {
        String id = idField.getText();
        String desc = descriptionField.getText();

        if (id.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete ID y descripción");
            return;
        }

        addUseCase.execute(new Task(id, desc));
        refreshList();
    }

    private void onRemove() {
        String id = idField.getText();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un ID para eliminar");
            return;
        }

        removeUseCase.execute(id);
        refreshList();
    }

    private void refreshList() {
        var tasks = listUseCase.execute();
        outputArea.setText("");

        if (tasks.isEmpty()) {
            outputArea.append("No hay tareas.\n");
            return;
        }

        for (var t : tasks) {
            outputArea.append(t.getId() + ": " + t.getDescription() + "\n");
        }
    }
}
