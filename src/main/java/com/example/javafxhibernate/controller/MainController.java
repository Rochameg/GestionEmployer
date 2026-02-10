package com.example.javafxhibernate.controller;

import com.example.javafxhibernate.dao.EmployeDAO;
import com.example.javafxhibernate.entity.Employe;
import com.example.javafxhibernate.model.EmployeModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class MainController {
    
    @FXML
    private TextField searchField;
    
    @FXML
    private TableView<EmployeModel> employeTable;
    
    @FXML
    private TableColumn<EmployeModel, Integer> idColumn;
    
    @FXML
    private TableColumn<EmployeModel, String> nameColumn;
    
    @FXML
    private TableColumn<EmployeModel, Integer> niveauColumn;
    
    @FXML
    private TableColumn<EmployeModel, String> libelleColumn;
    
    @FXML
    private Label statusLabel;
    
    private EmployeDAO employeDAO;
    private ObservableList<EmployeModel> employeList;
    
    public MainController() {
        employeDAO = new EmployeDAO();
        employeList = FXCollections.observableArrayList();
    }
    
    @FXML
    public void initialize() {
        // Configurer les colonnes de la table
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        niveauColumn.setCellValueFactory(new PropertyValueFactory<>("niveau"));
        libelleColumn.setCellValueFactory(new PropertyValueFactory<>("niveauLibelle"));
        
        // Style conditionnel pour la colonne libellé
        libelleColumn.setCellFactory(column -> new TableCell<EmployeModel, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    // Appliquer un style selon le niveau
                    switch (item) {
                        case "Junior":
                            setStyle("-fx-text-fill: #3498db; -fx-font-weight: bold;");
                            break;
                        case "Senior":
                            setStyle("-fx-text-fill: #f39c12; -fx-font-weight: bold;");
                            break;
                        case "Expert":
                            setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
                            break;
                        default:
                            setStyle("");
                    }
                }
            }
        });
        
        // Lier la liste observable à la table
        employeTable.setItems(employeList);
        
        // Ajouter un listener pour la recherche en temps réel
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            performSearch(newValue);
        });
        
        // Charger les données initiales
        loadAllEmployes();
    }
    

    private void loadAllEmployes() {
        try {
            List<Employe> employes = employeDAO.findAll();
            employeList.clear();
            
            for (Employe employe : employes) {
                employeList.add(new EmployeModel(employe));
            }
            
            updateStatus("Total : " + employeList.size() + " employé(s)");
        } catch (Exception e) {
            showError("Erreur lors du chargement des données : " + e.getMessage());
            e.printStackTrace();
        }
    }
    

    private void performSearch(String searchText) {
        try {
            List<Employe> employes = employeDAO.search(searchText);
            employeList.clear();
            
            for (Employe employe : employes) {
                employeList.add(new EmployeModel(employe));
            }
            
            if (searchText == null || searchText.trim().isEmpty()) {
                updateStatus("Total : " + employeList.size() + " employé(s)");
            } else {
                updateStatus("Résultats trouvés : " + employeList.size() + " employé(s)");
            }
        } catch (Exception e) {
            showError("Erreur lors de la recherche : " + e.getMessage());
            e.printStackTrace();
        }
    }
    

    @FXML
    private void handleRefresh() {
        searchField.clear();
        loadAllEmployes();
    }
    

    private void updateStatus(String message) {
        if (statusLabel != null) {
            statusLabel.setText(message);
            statusLabel.setStyle("-fx-text-fill: #2ecc71;");
        }
    }
    

    private void showError(String message) {
        if (statusLabel != null) {
            statusLabel.setText(message);
            statusLabel.setStyle("-fx-text-fill: #e74c3c;");
        }
        
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
