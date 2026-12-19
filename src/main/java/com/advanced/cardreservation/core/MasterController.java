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
 * <p>
 * يعمل هذا الصنف بنمط القالب (Template Method): يثبّت دورة حياة الشاشة
 * (التهيئة، الاستقبال، التحديث، الحفظ، الحذف، الطباعة، والتنقل) بينما
 * تتركز تفاصيل كل كيان في الخطافات التي يعيد تعريفها الصنف المشتق.
 * </p>
 */
public abstract class MasterController {

    /**
     * منشئ افتراضي محمي للفورمات المشتقة.
     * يمنع الإنشاء المباشر ويترك التهيئة الفعلية لمرحلة {@code attach}.
     */
    protected MasterController() {
    }

    /** نافذة العرض الحالية. */
    protected Stage stage;
    /** مدير التنقل بين الشاشات. */
    protected NavigationManager navigator;

    /* الأزرار الموروثة: تُحقن من ملف FXML عبر fx:id */
    /** زر إنشاء سجل جديد. */
    @FXML protected Button newButton;
    /** زر حفظ البيانات. */
    @FXML protected Button saveButton;
    /** زر تعديل السجل المحدد. */
    @FXML protected Button editButton;
    /** زر حذف السجل المحدد. */
    @FXML protected Button deleteButton;
    /** زر طباعة السجل. */
    @FXML protected Button printButton;
    /** زر عرض جميع السجلات. */
    @FXML protected Button showButton;

    private boolean selected;
    private boolean editMode;
    private Object selectedItem;

    /** يُمرَّر السجل المختار من فورم العرض إلى فورم الإدخال. */
    public static final class Selection {
        private final Object item;

        /**
         * ينشئ غلافاً لسجل مختار يُنقل بين فورم العرض وفورم الإدخال.
         *
         * @param item السجل المختار المراد تمريره
         */
        public Selection(Object item) {
            this.item = item;
        }

        /**
         * يعيد السجل المختار المخزّن داخل الغلاف.
         *
         * @return السجل المختار، أو {@code null} إذا لم يُحدَّد سجل
         */
        public Object getItem() {
            return item;
        }
    }

    /**
     * تستدعى من NavigationManager بعد تحميل FXML وحقن الحقول.
     * تحفظ مراجع التنقل والنافذة، ثم تمرّر المعاملات للفورم المشتق وتستقبل أي سجل مختار.
     *
     * @param navigator مدير التنقل المسؤول عن فتح الشاشات داخل التطبيق
     * @param params    معاملات إضافية اختيارية؛ قد يحتوي أولها على {@link Selection}
     */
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

    /**
     * خطاف تهيئة اختياري يُستدعى أثناء {@link #attach(NavigationManager, Object...)}.
     * يمكن للفورم المشتق استخدامه لمعالجة معاملات إضافية بعد ربط المتحكم.
     *
     * @param params معاملات إضافية مُمرَّرة من مدير التنقل
     */
    protected void onAttach(Object... params) {
        // اختياري للفورمات التي تحتاج معاملات إضافية.
    }

    /**
     * يعيد عنوان الشاشة المعروض في النافذة أو رأس الفورم.
     *
     * @return عنوان الشاشة المناسب للفورم المشتق
     */
    protected abstract String getTitle();

    /**
     * تعبئة الحقول من النموذج الحالي.
     * يحدّث حقول الواجهة بما يتوافق مع الحالة/النموذج الحالي للفورم.
     */
    protected abstract void refresh();

    /* ---------------- خطافات الكيان (لها قيم افتراضية) ---------------- */

    /**
     * يمسح حقول الإدخال ويعيد الفورم إلى الحالة الفارغة.
     * القيمة الافتراضية لا تغيّر شيئاً، ويعيد الصنف المشتق تعريفها عند الحاجة.
     */
    protected void clearFields() {
        // لا شيء افتراضياً.
    }

    /**
     * يتحقق من صحة بيانات النموذج قبل الحفظ.
     *
     * @return {@code true} إذا كانت البيانات صالحة للحفظ، وإلا {@code false}
     */
    protected boolean validateForm() {
        return true;
    }

    /**
     * يجمع القيم من حقول الواجهة ويحدّث نموذج الكيان الحالي قبل عملية الحفظ.
     */
    protected void collectForm() {
        // لا شيء افتراضياً.
    }

    /**
     * ينفّذ عملية حفظ/تحديث السجل الحالي في مخزن البيانات الخاص بالفورم المشتق.
     */
    protected void persist() {
        // لا شيء افتراضياً.
    }

    /**
     * يحذف السجل الحالي من مخزن البيانات الخاص بالفورم المشتق.
     */
    protected void remove() {
        // لا شيء افتراضياً.
    }

    /**
     * يحدّد ما إذا كان هناك سجل حالي محدد يمكن تعديله أو حذفه أو طباعته.
     *
     * @return {@code true} إذا وُجد سجل محدد، وإلا {@code false}
     */
    protected boolean hasRecord() {
        return false;
    }

    /**
     * يحمّل بيانات سجل مختار قادم من فورم العرض إلى حقول هذا الفورم.
     *
     * @param item السجل المختار الذي يجب عرضه في حقول الإدخال
     */
    protected void loadSelected(Object item) {
        // لا شيء افتراضياً.
    }

    /**
     * يجهّز النص الذي سيتم طباعته للسجل الحالي.
     *
     * @return محتوى الطباعة كنص جاهز للعرض أو الإرسال للطابعة
     */
    protected String printContent() {
        return "";
    }

    /**
     * يعيد مسار ملف FXML الخاص بفورم الإدخال المرتبط بهذا المتحكم.
     *
     * @return مسار مورد FXML لفورم الإدخال، أو سلسلة فارغة إذا لم يُحدَّد
     */
    protected String entryFxml() {
        return "";
    }

    /**
     * يعيد نوع متحكم فورم الإدخال المرتبط بهذا الفورم.
     *
     * @return صنف متحكم الإدخال، أو {@code null} إذا لم يُحدَّد
     */
    protected Class<? extends MasterController> entryControllerType() {
        return null;
    }

    /**
     * يعيد مسار ملف FXML الخاص بفورم العرض المرتبط بهذا المتحكم.
     *
     * @return مسار مورد FXML لفورم العرض، أو سلسلة فارغة إذا لم يُحدَّد
     */
    protected String displayFxml() {
        return "";
    }

    /**
     * يعيد نوع متحكم فورم العرض المرتبط بهذا الفورم.
     *
     * @return صنف متحكم العرض، أو {@code null} إذا لم يُحدَّد
     */
    protected Class<? extends MasterListController> displayControllerType() {
        return null;
    }

    /* ---------------- الأزرار الموروثة ---------------- */

    /**
     * جديد: ينظّف الحقول ويعطّل تعديل/حذف/طباعة.
     * يعيد الفورم إلى حالة إدخال سجل جديد ويمسح أي تحديد سابق.
     */
    @FXML
    public final void newItem() {
        clearFields();
        selected = false;
        editMode = false;
        selectedItem = null;
        updateButtons();
    }

    /**
     * حفظ: إضافة سجل جديد، أو تعديل السجل المحدد بعد ضغط تعديل.
     * يتحقق من صحة البيانات ثم يجمعها ويستدعي منطق الحفظ في الصنف المشتق.
     */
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

    /**
     * تعديل: يفعّل الحفظ على السجل الذي جُلب من فورم العرض.
     * لا يسمح بالتعديل إلا عند وجود سجل محدد مسبقاً.
     */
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

    /**
     * يحذف السجل المحدد حالياً بعد تأكيد المستخدم.
     * يتطلب وجود سجل محدد، ويعيد ضبط حالة الفورم بعد الحذف الناجح.
     */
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

    /**
     * طباعة: تطبع محتوى السجل الحالي، أو تعرضه إن لم تتوفر طابعة.
     * يعتمد على {@link #printContent()} التي يوفّرها الصنف المشتق.
     */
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

    /**
     * عرض: يفتح فورم العرض ويمرّر هذا الفورم ليرجع إليه السجل المختار.
     * يستخدم مسار/نوع فورم العرض الذي يحدده الصنف المشتق.
     */
    @FXML
    public final void showAll() {
        goTo(displayFxml(), displayControllerType(), this);
    }

    /**
     * يستدعيه فورم العرض عند الضغط مرتين على صفّ لنقل السجل المختار إلى فورم الإدخال.
     *
     * @param item السجل الذي اختاره المستخدم في فورم العرض
     */
    public final void receiveSelection(Object item) {
        selectedItem = item;
        loadSelected(item);
        selected = true;
        editMode = false;
        updateButtons();
    }

    /**
     * يستدعيه فورم العرض للعودة إلى فورم الإدخال المرتبط مع تمرير السجل المختار.
     */
    public final void navigateBack() {
        goTo(entryFxml(), entryControllerType(), new Selection(selectedItem));
    }

    /**
     * يحدّث حالة تفعيل الأزرار الموحّدة وفق وضع الفورم الحالي (جديد/محدد/وضع تعديل).
     */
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

    /**
     * ينقل المستخدم إلى فورم آخر عبر {@link NavigationManager} مع تمرير معاملات اختيارية.
     *
     * @param fxml   مسار ملف FXML للفورم الهدف
     * @param type   نوع المتحكم المرتبط بالفورم الهدف
     * @param params معاملات إضافية تُمرَّر إلى الفورم الهدف
     */
    protected final void goTo(String fxml, Class<? extends MasterController> type, Object... params) {
        navigator.goTo(fxml, type, params);
    }

    /**
     * يجهّز أعمدة جدول بناءً على تعريفات نصية بالشكل {@code "العنوان|الخاصية|العرض"}.
     *
     * @param table       الجدول المراد تهيئته
     * @param definitions تعريفات الأعمدة المطلوب إنشاؤها وإضافتها للجدول
     */
    protected final void setupTable(TableView<?> table, String... definitions) {
        for (String definition : definitions) {
            String[] parts = definition.split("\\|");
            addColumn(table, parts[0], parts[1], Integer.parseInt(parts[2]));
        }
    }

    /**
     * يضيف عموداً واحداً إلى جدول مع ربطه بخاصية في نموذج الصف وتوسيط محتواه.
     *
     * @param <S>      نوع عناصر الصفوف في الجدول
     * @param table    الجدول الهدف
     * @param title    عنوان العمود الظاهر للمستخدم
     * @param property اسم الخاصية التي سيقرأ منها العمود قيمته
     * @param width    العرض المفضل للعمود بالبكسل
     */
    protected final <S> void addColumn(TableView<S> table, String title, String property, int width) {
        TableColumn<S, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setCellFactory(ignored -> new TableCell<>() {
            {
                setAlignment(Pos.CENTER);
            }

            /**
             * يعرض قيمة الخلية كنص مع توسيط المحتوى، أو يفرّغها عندما يكون الصف فارغاً.
             *
             * @param item  قيمة الخلية الحالية
             * @param empty يدل على ما إذا كانت الخلية فارغة
             */
            @Override
            protected void updateItem(Object item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.toString());
            }
        });
        column.setPrefWidth(width);
        table.getColumns().add(column);
    }

    /**
     * يضبط عناصر قائمة منسدلة بقيم جديدة مع الحفاظ على واجهة JavaFX القائمة.
     *
     * @param <T>   نوع العناصر داخل القائمة
     * @param combo القائمة المنسدلة الهدف
     * @param items العناصر التي سيتم عرضها في القائمة
     */
    protected final <T> void setComboItems(ComboBox<T> combo, List<T> items) {
        combo.setItems(javafx.collections.FXCollections.observableArrayList(items));
    }

    /**
     * يحدّث نص عنصر حالة/عنوان إذا كان موجوداً في واجهة الفورم.
     *
     * @param label عنصر التسمية المراد تحديثه
     * @param text  النص المطلوب عرضه
     */
    protected final void setStatus(Label label, String text) {
        if (label != null) {
            label.setText(text);
        }
    }

    /**
     * يعرض رسالة معلوماتية للمستخدم في مربع حوار قياسي.
     *
     * @param message نص الرسالة المراد عرضها
     */
    protected final void info(String message) {
        new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK).showAndWait();
    }

    /**
     * يعرض رسالة تحذير للمستخدم في مربع حوار قياسي.
     *
     * @param message نص التحذير المراد عرضه
     */
    protected final void warn(String message) {
        new Alert(Alert.AlertType.WARNING, message, ButtonType.OK).showAndWait();
    }

    /**
     * يطلب تأكيداً من المستخدم قبل تنفيذ عملية حساسة مثل الحذف.
     *
     * @param message نص سؤال التأكيد
     * @return {@code true} إذا اختار المستخدم (نعم)، وإلا {@code false}
     */
    protected final boolean confirm(String message) {
        Optional<ButtonType> result =
                new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO)
                        .showAndWait();
        return result.isPresent() && result.get() == ButtonType.YES;
    }

    /**
     * يعالج الاستثناءات غير المتوقعة بطباعة الأثر ثم إظهار رسالة خطأ للمستخدم.
     *
     * @param exception الاستثناء الذي حدث أثناء تنفيذ العملية
     */
    protected final void handle(Exception exception) {
        exception.printStackTrace();
        new Alert(Alert.AlertType.ERROR,
                "تعذّر تنفيذ العملية: " + exception.getMessage(), ButtonType.OK).showAndWait();
    }

    /**
     * يحوّل النص إلى قيمة مقصوصة أو {@code null} إذا كان فارغاً أو يحتوي مسافات فقط.
     *
     * @param value النص الخام القادم من حقل إدخال
     * @return النص بعد القص، أو {@code null} عند غياب قيمة فعلية
     */
    protected static String trimToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
