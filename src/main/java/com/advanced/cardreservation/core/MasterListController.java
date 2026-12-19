package com.advanced.cardreservation.core;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;

import java.util.List;

/**
 * === Master Form لفورمات العرض ===
 * فورم واحد موحّد لكل شاشات العرض: جدول، ألوان صفوف متناوبة،
 * تحديد الصف يتيح للشاشة المشتقة عرض تفاصيله، والضغط المزدوج يرجعه لفورم الإدخال.
 * كل فورم عرض يرث منه ويوفّر الأعمدة والبيانات فقط.
 * <p>
 * يطبّق نمط القالب (Template Method) لعرض القوائم: يجهّز الجدول وربط الأحداث
 * ودورة التحديد/العودة، بينما يوفّر الصنف المشتق تعريف الأعمدة ومصدر البيانات
 * وأي سلوك إضافي عند اختيار صف.
 * </p>
 */
@SuppressWarnings({"rawtypes", "unchecked"})
public abstract class MasterListController extends MasterController {

    /**
     * منشئ افتراضي محمي لفورمات العرض المشتقة.
     * يهيّئ البنية الأساسية ويترك تحميل البيانات لمرحلة {@code attach/refresh}.
     */
    protected MasterListController() {
    }

    /** عنوان الشاشة. */
    @FXML protected Label titleLabel;
    /** جدول عرض السجلات. */
    @FXML protected TableView table;
    /** زر العودة إلى شاشة الإدخال. */
    @FXML protected Button backButton;
    /** تسمية حالة العرض وعدد السجلات. */
    @FXML protected Label statusLabel;
    /** حاوية تفاصيل الحجز الإضافية. */
    @FXML protected HBox reservationDetailsPane;
    /** قيمة سعر الشراء المعروضة. */
    @FXML protected Label buyPriceValue;
    /** قيمة سعر البيع المعروضة. */
    @FXML protected Label sellPriceValue;
    /** قيمة تكلفة الشحن المعروضة. */
    @FXML protected Label shippingCostValue;
    /** قيمة المبلغ المحجوز بالدولار المعروضة. */
    @FXML protected Label reservedUsdValue;

    private MasterController entryForm;
    private Object selectedItem;

    /**
     * يستقبل معاملات التهيئة الخاصة بفورم العرض.
     * إذا كان المعامل الأول هو فورم إدخال، يتم حفظه للرجوع إليه عند اختيار سجل.
     *
     * @param params معاملات إضافية؛ قد يحتوي أولها على فورم الإدخال المصدر
     */
    @Override
    protected final void onAttach(Object... params) {
        if (params.length > 0 && params[0] instanceof MasterController) {
            entryForm = (MasterController) params[0];
        }
    }

    /**
     * يعيد بناء جدول العرض وتحميل البيانات من المصدر ثم يربط أحداث التحديد والنقر المزدوج.
     * كما يحدّث العنوان وحالة عدد السجلات ورسالة الإرشاد الخاصة بالشاشة.
     */
    @Override
    protected final void refresh() {
        selectedItem = null;
        if (reservationDetailsPane != null) {
            reservationDetailsPane.setVisible(false);
            reservationDetailsPane.setManaged(false);
        }
        table.getColumns().clear();
        for (String definition : columns()) {
            String[] parts = definition.split("\\|");
            addColumn(table, parts[0], parts[1], Integer.parseInt(parts[2]));
        }
        table.setItems(FXCollections.observableArrayList(fetchRows()));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        /* تغيير التحديد بنقرة واحدة يتيح للشاشة المشتقة إظهار تفاصيل السجل. */
        table.getSelectionModel().selectedItemProperty().addListener((observable, oldItem, newItem) -> {
            selectedItem = newItem;
            onRowSelected(newItem);
        });

        /* ألوان مختلفة للصفوف لتسهيل التمييز */
        table.setRowFactory(view -> new TableRow() {
            /**
             * يطبّق نمط الصف المناسب بناءً على حالة الصف وموقعه في الجدول.
             *
             * @param item  عنصر الصف الحالي
             * @param empty يدل على ما إذا كان الصف فارغاً
             */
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
                + "  |  " + selectionHint());
    }

    /**
     * يحدّد تعريفات أعمدة الجدول التي سيبنيها فورم العرض.
     * كل تعريف يُكتب بالشكل: {@code "العنوان|الخاصية|العرض"}.
     *
     * @return مصفوفة تعريفات الأعمدة الخاصة بالفورم المشتق
     */
    protected abstract String[] columns();

    /**
     * يجلب صفوف البيانات التي ستُعرض في جدول الفورم.
     *
     * @return قائمة السجلات المطلوب عرضها في الجدول
     */
    protected abstract List<?> fetchRows();

    /**
     * Called when the selected row changes, usually after one click.
     * يُستدعى عند تغيّر الصف المحدد في الجدول، ويمكن للفورم المشتق عرض تفاصيل إضافية.
     *
     * @param item السجل المحدد حالياً، أو {@code null} عند إلغاء التحديد
     */
    protected void onRowSelected(Object item) {
    }

    /**
     * يعيد نص الإرشاد الظاهر للمستخدم حول طريقة اختيار السجل من الجدول.
     *
     * @return نص إرشاد الاختيار المناسب لفورم العرض
     */
    protected String selectionHint() {
        return "انقر مرتين على أي صف لإرجاع بياناته إلى الفورم";
    }

    /**
     * يحدّد نمط/لون صف الجدول بحسب السجل وموقعه لتسهيل التمييز البصري.
     * يمكن للفورم المشتق إعادة تعريفه لتلوين الصفوف حسب الحالة.
     *
     * @param item  سجل الصف الحالي
     * @param index رقم الصف داخل الجدول (يبدأ من الصفر)
     * @return سلسلة نمط JavaFX CSS تُطبَّق على الصف
     */
    protected String rowStyle(Object item, int index) {
        return index % 2 == 0
                ? "-fx-background-color: #ffffff;"
                : "-fx-background-color: #eaf3ff;";
    }

    /**
     * يعيد المستخدم إلى فورم الإدخال المرتبط بهذا العرض.
     * إذا كان هناك صف محدد، يتم تمريره أولاً إلى فورم الإدخال قبل العودة.
     */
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

    /**
     * يعطّل تفريغ الحقول لأن فورم العرض لا يحتوي حقول إدخال قابلة للتحرير.
     */
    @Override
    protected final void clearFields() {
    }

    /**
     * يعيد دائماً أن التحقق ناجح لأن فورم العرض لا ينفّذ عملية حفظ.
     *
     * @return {@code true} دائماً
     */
    @Override
    protected final boolean validateForm() {
        return true;
    }

    /**
     * لا يجمع بيانات لأن فورم العرض للقراءة/الاختيار فقط.
     */
    @Override
    protected final void collectForm() {
    }

    /**
     * لا ينفّذ حفظاً لأن فورم العرض لا يكتب في مخزن البيانات.
     */
    @Override
    protected final void persist() {
    }

    /**
     * لا ينفّذ حذفاً لأن فورم العرض لا يدير تعديل السجلات مباشرة.
     */
    @Override
    protected final void remove() {
    }

    /**
     * يوضح أن فورم العرض لا يحتفظ بسجل إدخال نشط مثل فورمات الإدخال.
     *
     * @return {@code false} دائماً
     */
    @Override
    protected final boolean hasRecord() {
        return false;
    }

    /**
     * لا يحمّل بيانات في حقول إدخال لأن هذا الفورم مخصص للعرض الجدولي.
     *
     * @param item السجل المحدد (غير مستخدم في فورم العرض)
     */
    @Override
    protected final void loadSelected(Object item) {
    }

    /**
     * يعيد محتوى طباعة فارغاً لأن فورم العرض لا يقدّم طباعة سجل إدخال.
     *
     * @return سلسلة فارغة دائماً
     */
    @Override
    protected final String printContent() {
        return "";
    }

    /**
     * لا يحدّد فورم إدخال افتراضياً من مستوى العرض المجرد.
     *
     * @return سلسلة فارغة دائماً
     */
    @Override
    protected final String entryFxml() {
        return "";
    }

    /**
     * لا يحدّد نوع متحكم إدخال افتراضياً من مستوى العرض المجرد.
     *
     * @return {@code null} دائماً
     */
    @Override
    protected final Class<? extends MasterController> entryControllerType() {
        return null;
    }

    /**
     * لا يحدّد فورم عرض آخر افتراضياً من هذا المتحكم.
     *
     * @return سلسلة فارغة دائماً
     */
    @Override
    protected final String displayFxml() {
        return "";
    }

    /**
     * لا يحدّد نوع متحكم عرض آخر افتراضياً من هذا المتحكم.
     *
     * @return {@code null} دائماً
     */
    @Override
    protected final Class<? extends MasterListController> displayControllerType() {
        return null;
    }
}
