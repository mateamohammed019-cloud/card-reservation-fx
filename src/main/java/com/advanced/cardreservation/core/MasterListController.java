package com.advanced.cardreservation.core;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;

import java.util.List;

/**
 * === Master Form لفورمات العرض ===
 * فورم واحد موحّد لكل شاشات العرض: جدول، ألوان صفوف متناوبة،
 * ضغطة مزدوجة على الصف ترجع السجل لفورم الإدخال، وزر رجوع.
 * كل فورم عرض يرث منه ويوفّر الأعمدة والبيانات فقط.
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public abstract class MasterListController extends MasterController {

    @FXML protected Label titleLabel;
    @FXML protected TableView table;
    @FXML protected Button backButton;
    @FXML protected Label statusLabel;

    private MasterController entryForm;
    private Object selectedItem;

    @Override
    protected final void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof MasterController) {
            entryForm = (MasterController) params[0];
        }
    }

    @Override
    protected final void refresh() {
        table.getColumns().clear();
        for (String definition : columns()) {
            String[] parts = definition.split("\\|");
            addColumn(table, parts[0], parts[1], Integer.parseInt(parts[2]));
        }
        table.setItems(FXCollections.observableArrayList(fetchRows()));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        /* ألوان مختلفة للصفوف لتسهيل التمييز */
        table.setRowFactory(view -> new TableRow() {
            @Override
            protected void updateItem(Object item, boolean empty) {
                super.updateItem(item, empty);
                setStyle(item == null || empty ? "" : rowStyle(item, getIndex()));
            }
        });

        /* الضغط مرتين على أي صف يُرجع بياناته إلى فورم الإدخال */
        table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                selectedItem = table.getSelectionModel().getSelectedItem();
                if (selectedItem != null && entryForm != null) {
                    entryForm.receiveSelection(selectedItem);
                    entryForm.navigateBack();
                }
            }
        });

        setStatus(titleLabel, getTitle());
        setStatus(statusLabel, "عدد السجلات: " + table.getItems().size()
                + "  |  انقر مرتين على أي صف لإرجاع بياناته إلى الفورم");
    }

    /** تعريفات الأعمدة بالشكل: "العنوان|الخاصية|العرض". */
    protected abstract String[] columns();

    protected abstract List<?> fetchRows();

    /** يمكن للفورم المشتق تغيير اللون حسب حالة السجل. */
    protected String rowStyle(Object item, int index) {
        return index % 2 == 0
                ? "-fx-background-color: #ffffff;"
                : "-fx-background-color: #eaf3ff;";
    }

    @FXML
    public final void goBack() {
        if (entryForm != null) {
            if (selectedItem != null) {
                entryForm.receiveSelection(selectedItem);
            }
            entryForm.navigateBack();
        }
    }

    /* فورم العرض لا يستخدم أزرار الإدخال */
    @Override
    protected final void clearFields() {
    }

    @Override
    protected final boolean validateForm() {
        return true;
    }

    @Override
    protected final void collectForm() {
    }

    @Override
    protected final void persist() {
    }

    @Override
    protected final void remove() {
    }

    @Override
    protected final boolean hasRecord() {
        return false;
    }

    @Override
    protected final void loadSelected(Object item) {
    }

    @Override
    protected final String printContent() {
        return "";
    }

    @Override
    protected final String entryFxml() {
        return "";
    }

    @Override
    protected final Class<? extends MasterController> entryControllerType() {
        return null;
    }

    @Override
    protected final String displayFxml() {
        return "";
    }

    @Override
    protected final Class<? extends MasterListController> displayControllerType() {
        return null;
    }
}
