package com.advanced.cardreservation.core;

import javafx.fxml.FXML;
import javafx.print.PrinterJob;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.geometry.Pos;

import java.util.List;
import java.util.Optional;

/**
 * === Master Form (فورم الإدخال) ===
 * يحتوي على الأزرار الموحّدة لكل الكيانات:
 * جديد، حفظ، تعديل، حذف، طباعة، عرض.
 * الفورم المشتق لا يكرّر الأزرار؛ يوفّر فقط الحقول وخطافات الكيان.
 */
public abstract class MasterController {

    protected Stage stage;
    protected NavigationManager navigator;

    /* الأزرار الموروثة: تُحقن من ملف FXML عبر fx:id */
    @FXML protected Button newButton;
    @FXML protected Button saveButton;
    @FXML protected Button editButton;
    @FXML protected Button deleteButton;
    @FXML protected Button printButton;
    @FXML protected Button showButton;

    private boolean selected;
    private boolean editMode;
    private Object selectedItem;

    /** يُمرَّر السجل المختار من فورم العرض إلى فورم الإدخال. */
    public static final class Selection {
        private final Object item;

        public Selection(Object item) {
            this.item = item;
        }

        public Object getItem() {
            return item;
        }
    }

    /** تستدعى من NavigationManager بعد تحميل FXML وحقن الحقول. */
    public final void attach(NavigationManager navigator, Object... params) {
        this.navigator = navigator;
        this.stage = navigator.getStage();
        onAttach(params);
        if (params.length > 0 && params[0] instanceof Selection selection
                && selection.getItem() != null) {
            receiveSelection(selection.getItem());
        }
        refresh();
        updateButtons();
    }

    protected void onAttach(Object... params) {
        // اختياري للفورمات التي تحتاج معاملات إضافية.
    }

    protected abstract String getTitle();

    /** تعبئة الحقول من النموذج الحالي. */
    protected abstract void refresh();

    /* ---------------- خطافات الكيان (لها قيم افتراضية) ---------------- */

    protected void clearFields() {
        // لا شيء افتراضياً.
    }

    protected boolean validateForm() {
        return true;
    }

    protected void collectForm() {
        // لا شيء افتراضياً.
    }

    protected void persist() {
        // لا شيء افتراضياً.
    }

    protected void remove() {
        // لا شيء افتراضياً.
    }

    protected boolean hasRecord() {
        return false;
    }

    protected void loadSelected(Object item) {
        // لا شيء افتراضياً.
    }

    protected String printContent() {
        return "";
    }

    protected String entryFxml() {
        return "";
    }

    protected Class<? extends MasterController> entryControllerType() {
        return null;
    }

    protected String displayFxml() {
        return "";
    }

    protected Class<? extends MasterListController> displayControllerType() {
        return null;
    }

    /* ---------------- الأزرار الموروثة ---------------- */

    /** جديد: ينظّف الحقول ويعطّل تعديل/حذف/طباعة. */
    @FXML
    public final void newItem() {
        clearFields();
        selected = false;
        editMode = false;
        selectedItem = null;
        updateButtons();
    }

    /** حفظ: إضافة سجل جديد، أو تعديل السجل المحدد بعد ضغط تعديل. */
    @FXML
    public final void save() {
        if (selected && !editMode) {
            warn("اضغط زر «تعديل» أولاً لتفعيل الحفظ على السجل المحدد.");
            return;
        }
        if (!validateForm()) {
            return;
        }
        collectForm();
        try {
            persist();
            info("تم حفظ البيانات بنجاح.");
            clearFields();
            selected = false;
            editMode = false;
            selectedItem = null;
            updateButtons();
        } catch (Exception exception) {
            handle(exception);
        }
    }

    /** تعديل: يفعّل الحفظ على السجل الذي جُلب من فورم العرض. */
    @FXML
    public final void edit() {
        if (!hasRecord()) {
            warn("اختر سجلاً من زر «عرض» أولاً.");
            return;
        }
        editMode = true;
        updateButtons();
        info("يمكنك الآن تعديل الحقول ثم الضغط على «حفظ».");
    }

    @FXML
    public final void delete() {
        if (!hasRecord()) {
            warn("اختر سجلاً من زر «عرض» أولاً.");
            return;
        }
        if (!confirm("هل تريد حذف السجل المحدد؟")) {
            return;
        }
        try {
            remove();
            info("تم حذف السجل بنجاح.");
            clearFields();
            selected = false;
            editMode = false;
            selectedItem = null;
            updateButtons();
        } catch (Exception exception) {
            handle(exception);
        }
    }

    /** طباعة: تطبع محتوى السجل الحالي، أو تعرضه إن لم تتوفر طابعة. */
    @FXML
    public final void print() {
        if (!hasRecord()) {
            warn("اختر سجلاً من زر «عرض» أولاً.");
            return;
        }
        String content = printContent();
        try {
            PrinterJob job = PrinterJob.createPrinterJob();
            if (job == null || !job.showPrintDialog(stage)) {
                info("لا توجد طابعة متاحة. محتوى السجل:\n\n" + content);
                return;
            }
            TextArea area = new TextArea(content);
            area.setPrefSize(420, 300);
            if (job.printPage(area)) {
                job.endJob();
                info("تمت الطباعة بنجاح.");
            } else {
                job.cancelJob();
                warn("تعذّرت الطباعة.");
            }
        } catch (Exception exception) {
            info("المحتوى الجاهز للطباعة:\n\n" + content + "\n\n" + exception.getMessage());
        }
    }

    /** عرض: يفتح فورم العرض ويمرّر هذا الفورم ليرجع إليه السجل المختار. */
    @FXML
    public final void showAll() {
        goTo(displayFxml(), displayControllerType(), this);
    }

    /** يستدعيه فورم العرض عند الضغط مرتين على صفّ. */
    public final void receiveSelection(Object item) {
        selectedItem = item;
        loadSelected(item);
        selected = true;
        editMode = false;
        updateButtons();
    }

    /** يستدعيه فورم العرض للعودة إلى فورم الإدخال ومعه السجل المختار. */
    public final void navigateBack() {
        goTo(entryFxml(), entryControllerType(), new Selection(selectedItem));
    }

    protected final void updateButtons() {
        setEnabled(newButton, true);
        setEnabled(showButton, true);
        setEnabled(saveButton, !selected || editMode);
        setEnabled(editButton, selected && !editMode);
        setEnabled(deleteButton, selected);
        setEnabled(printButton, selected);
    }

    private static void setEnabled(Button button, boolean enabled) {
        if (button != null) {
            button.setDisable(!enabled);
        }
    }

    /* ---------------- أدوات مشتركة ---------------- */

    protected final void goTo(String fxml, Class<? extends MasterController> type, Object... params) {
        navigator.goTo(fxml, type, params);
    }

    protected final void setupTable(TableView<?> table, String... definitions) {
        for (String definition : definitions) {
            String[] parts = definition.split("\\|");
            addColumn(table, parts[0], parts[1], Integer.parseInt(parts[2]));
        }
    }

    protected final <S> void addColumn(TableView<S> table, String title, String property, int width) {
        TableColumn<S, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setCellFactory(ignored -> new TableCell<>() {
            {
                setAlignment(Pos.CENTER);
            }

            @Override
            protected void updateItem(Object item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.toString());
            }
        });
        column.setPrefWidth(width);
        table.getColumns().add(column);
    }

    protected final <T> void setComboItems(ComboBox<T> combo, List<T> items) {
        combo.setItems(javafx.collections.FXCollections.observableArrayList(items));
    }

    protected final void setStatus(Label label, String text) {
        if (label != null) {
            label.setText(text);
        }
    }

    protected final void info(String message) {
        new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK).showAndWait();
    }

    protected final void warn(String message) {
        new Alert(Alert.AlertType.WARNING, message, ButtonType.OK).showAndWait();
    }

    protected final boolean confirm(String message) {
        Optional<ButtonType> result =
                new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO)
                        .showAndWait();
        return result.isPresent() && result.get() == ButtonType.YES;
    }

    protected final void handle(Exception exception) {
        exception.printStackTrace();
        new Alert(Alert.AlertType.ERROR,
                "تعذّر تنفيذ العملية: " + exception.getMessage(), ButtonType.OK).showAndWait();
    }

    protected static String trimToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
