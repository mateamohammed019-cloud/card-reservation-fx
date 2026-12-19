# إدارة حجوزات البطاقات للاغراض الشخصية (JavaFX + SQL Server)

مشروع Java 23 / JavaFX 23 مرتبط بقاعدة بيانات SQL Server.

## المفهوم الأساسي للفورمات

### 1) Master Form — فورم الإدخال
كل كيان له **فورم إدخال واحد** يرث من `MasterController`، وكل الأزرار موروثة منه ولا تُكرَّر في الفورم المشتق:

| الزر | السلوك الموروث |
|---|---|
| جديد | ينظّف كل الحقول ويعطّل تعديل/حذف/طباعة ويفعّل الحفظ |
| حفظ | إضافة سجل جديد، أو تعديل السجل المحدد بعد ضغط «تعديل» |
| تعديل | يفعّل الحفظ على السجل الذي جُلب من فورم العرض |
| حذف | يحذف السجل المحدد بعد تأكيد، ثم ينظّف الفورم |
| طباعة | يطبع محتوى السجل، أو يعرضه إن لم تتوفر طابعة |
| عرض | يفتح فورم العرض الموحّد الذي يعرض كل السجلات |

الفورم المشتق يوفّر فقط الحقول وخطافات الكيان (`validateForm`, `collectForm`, `persist`, `remove`, `loadSelected`, `printContent`).

### 2) Master Form لفورمات العرض
`MasterListController` هو ماستر ثانٍ موحّد لكل شاشات العرض. كل فورم عرض يرث منه ويحدّد الأعمدة والبيانات فقط. يوفّر الماستر:

- جدول (`TableView`) واحد بشكل موحّد لكل الكيانات.
- **ألوان صفوف مختلفة** (بيضاء/زرقاء فاتحة، وأخضر للمنفّذ والمحجوز الكبير، وأحمر للملغي).
- **ضغطة مزدوجة على أي صف** تُرجع بياناته إلى فورم الإدخال وتفعّل تعديل/حذف/طباعة.
- زر رجوع إلى فورم الإدخال.

كل شاشات العرض تستخدم ملف FXML واحداً مشتركاً: `DisplayForm.fxml`.

> **سجل العمليات أُزيل بالكامل:** لا يوجد جدول `ReservationActionLog`، ولا إجراء `sp_ReservationActionLog`، ولا أي كلاس أو شاشة له.

## الكيانات

- **الحجوزات:** رقم البطاقة، حاملها، الحساب المصرفي، نوع الحصة، النوع، الحالة، المحيل، القيم المالية والتواريخ. الزبون والمصرف يُستخرجان من الحساب المرتبط.
- **أنواع الحجز:** كاش / بطاقة / حساب عملة أجنبية.
- **حالات المعاملة:** فتح حساب / في انتظار الحجز / في انتظار التنفيذ / ملغية / تم التنفيذ.
- **المحيلون:** الاسم، رقم الهاتف، ملاحظات.
- **الزبائن:** الاسم، الهاتف الشخصي، والهاتف المرتبط بالمنظومة. يمكن ربط الزبون الواحد بعدة حجوزات.
- **المصارف الليبية:** تعريف المصرف واسمه وملاحظاته. القيم المالية تحفظ مع كل حجز.
- **أنواع الحصص:** السنة، رقم الحصة (الأولى أو الثانية)، والفئة (أغراض شخصية أو أرباب أسر).
- **حسابات الزبائن بالمصارف:** ربط الزبون بالمصرف ورقم الحساب؛ يمكن استخدام رقم الحساب مباشرة في الحجز.

لكل كيان: فورم إدخال + فورم إجراء + إجراء مخزّن مستقل.

## بنية المشروع

```
project advance programming/
├─ pom.xml
├─ lib/
│  └─ ntlmauth.dll                     # مصادقة Windows مع jTDS (Named Pipes)
└─ src/main/
   ├─ java/com/advanced/cardreservation/
   │  ├─ MainApp.java / Launcher.java / CardReservationApp.java
   │  ├─ core/
   │  │   ├─ MasterController.java      # فورم الإدخال + الأزرار الستة
   │  │   ├─ MasterListController.java  # فورم العرض الموحّد + ألوان الصفوف
   │  │   ├─ NavigationManager.java
   │  │   └─ FxmlResources.java
   │  ├─ db/            # Database (الاتصال) + DatabaseHelper + معاملات SQL
   │  ├─ models/        # Reservation, Customer, QuotaType, ReservationType, TransactionStatus,
   │  │                 # Referrer, Bank, DashboardSummary, DashboardRow ...
   │  ├─ repositories/  # مستودع لكل جدول + DashboardRepository
   │  └─ controllers/   # Dashboard + MainShell + Entry/Display لكل كيان
   └─ resources/
      ├─ fxml/  # MainShell, Dashboard, DisplayForm، و5 فورمات إدخال
      └─ css/application.css
```

## خطوات التشغيل

### 1) تجهيز SQL Server

إنشاء قاعدة البيانات في SQL Server:

```sql
IF DB_ID(N'CardReservationsDB') IS NULL
    CREATE DATABASE CardReservationsDB;
GO
```

لا يحتوي المشروع على ملفات SQL؛ كود Java يتصل بقاعدة البيانات الموجودة ويستدعي إجراءاتها المخزنة فقط. أمر SQL أعلاه ينشئ قاعدة البيانات وحدها، أما الجداول والإجراءات فتُدار على SQL Server.

### 2) إعداد الاتصال

عنوان الاتصال ثابت داخل `Database.java` عبر **jTDS + TCP/IP + مصادقة Windows**. لتغييره، عدّل الثابت `CONNECTION_URL` في ذلك الملف. يجب أن تكون خدمة SQL Server متاحة على الخادم والمنفذ المحدد.

### 3) البناء والتشغيل

```powershell
mvn -B clean compile
```

للتشغيل:

```powershell
mvn javafx:run
```

من VS Code شغّل `com.advanced.cardreservation.MainApp`؛ مسار مكتبة المصادقة `lib/ntlmauth.dll` مضبوط في إعداد التشغيل وMaven.

تحذير `Unsupported JavaFX configuration: classes were loaded from 'unnamed module'` طبيعي ويمكن تجاهله.

> **ملاحظة Java 23:** تأكد أن `JAVA_HOME` يشير إلى **مجلد JDK نفسه** وليس إلى `bin`، مثلاً:
> `C:\Users\targe\Downloads\openjdk-23+37_windows-x64_bin\jdk-23`
> وليس `...\jdk-23\bin`. وإلا سيفشل Maven برسالة
> `The JAVA_HOME environment variable is not defined correctly`.

## الشاشات

| القائمة | فورم الإدخال | فورم العرض |
|---|---|---|
| لوحة التحكم | `Dashboard.fxml` | مؤشرات + جداول ملخّصة |
| الحجوزات | `ReservationEntry.fxml` | `DisplayForm.fxml` → `ReservationDisplayController` |
| أنواع الحجز | `ReservationTypeEntry.fxml` | `DisplayForm.fxml` → `ReservationTypeDisplayController` |
| حالات المعاملة | `TransactionStatusEntry.fxml` | `DisplayForm.fxml` → `StatusDisplayController` |
| المحيلون | `ReferrerEntry.fxml` | `DisplayForm.fxml` → `ReferrerDisplayController` |
| المصارف الليبية | `BankEntry.fxml` | `DisplayForm.fxml` → `BankDisplayController` |
| الزبائن | `CustomerEntry.fxml` | `DisplayForm.fxml` → `CustomerDisplayController` |
| أنواع الحصص | `QuotaTypeEntry.fxml` | `DisplayForm.fxml` → `QuotaTypeDisplayController` |
| حسابات الزبائن بالمصارف | `CustomerBankAccountEntry.fxml` | `DisplayForm.fxml` → `CustomerBankAccountDisplayController` |

الطريقة نفسها مطبّقة على الكل: جديد ← تعبئة الحقول ← حفظ، و«عرض» ← جدول ← ضغطة مزدوجة ← رجوع بالبيانات ← تعديل/حذف/طباعة.

## الإجراءات المخزّنة

كل إجراء يستقبل `@Action` من: `ADD`, `EDIT`, `DELETE`, `GET_ALL`, `FILTER`
(ما عدا `sp_Dashboard`: `SUMMARY`, `BY_TYPE`, `BY_STATUS`, `TOP_BANKS`)، ويرجع `@RowsAffected INT = NULL OUTPUT`.

| الإجراء | الجدول |
|---|---|
| `dbo.sp_Reservations` | الحجوزات |
| `dbo.sp_ReservationTypes` | أنواع الحجز |
| `dbo.sp_TransactionStatuses` | حالات المعاملة |
| `dbo.sp_Referrers` | المحيلون |
| `dbo.sp_Banks` | المصارف الليبية |
| `dbo.sp_Customers` | الزبائن |
| `dbo.sp_QuotaTypes` | أنواع الحصص |
| `dbo.sp_CustomerBankAccounts` | حسابات الزبائن بالمصارف |
| `dbo.sp_Dashboard` | مؤشرات لوحة التحكم |

فلاتر الحجوزات: رقم البطاقة، اسم الحامل، النوع، الحالة، المصرف، ونطاق التاريخ.

## طبقة JDBC

`DatabaseHelper` يستدعي الإجراءات عبر `CallableStatement`، ويربط المعاملات حسب ترتيبها في توقيع الإجراء. كل `SqlParameter` تحتوي القيمة فقط، والمساعد يحدد موضعه تلقائياً؛ لا تُدمج القيم في نص SQL.

لا يحتاج اسم الإجراء إلى تسجيل مسبق، ومعاملاته تُربط كقيم JDBC. يُغلق الاتصال والـ statement والـ result set تلقائيًا، ولا تُعاد نتيجة مرتبطة بموارد أُغلقت.

```java
// اقرأ ResultSet المنفصل داخل Repository ثم حوّله إلى Model.
try (ResultSet rows = DatabaseHelper.rows("dbo.GetAllStudents")) {
    while (rows.next()) {
        Student student = new Student();
        student.setStudentId(rows.getInt("StudentId"));
        student.setStudentName(rows.getString("StudentName"));
        // أضف student إلى القائمة التي ستعيدها Repository.
    }
}

// استعلام بمعامل واحد.
SqlParameter[] one = {
    new SqlParameter(12)
};
try (ResultSet selected = DatabaseHelper.rows("dbo.GetStudentById", one)) {
    while (selected.next()) {
        // حوّل الأعمدة المطلوبة إلى Model هنا.
    }
}

// إجراء إضافة بعدة معاملات.
SqlParameter[] add = {
    new SqlParameter("Ahmed"),
    new SqlParameter(22)
};
DatabaseHelper.execute("dbo.AddStudent", add);
```

يمكن استدعاء الإجراء مباشرة باسمه مثل `dbo.sp_Customers`. يجب أن تأتي أسماء الإجراءات من كود موثوق، لا من مدخلات المستخدم. القيم المدعومة تشمل النصوص والأعداد والمنطق والتواريخ. القيمة `null` تمرر كـ SQL NULL بنوع نصي عام ليحوّلها SQL Server إلى نوع معامل الإجراء المناسب.

هذا التصميم يستخدم معاملات `IN` فقط. `execute` ينفذ الإجراء ولا يقرأ قيمة `@RowsAffected OUTPUT`.

تستدعي الـ repositories الدالتين `DatabaseHelper.rows/execute` مباشرةً. يقتصر `Database` على إعداد الاتصال وفتحه، ويُفتح اتصال واحد لكل عملية. ترجع استعلامات `DatabaseHelper` ResultSet منفصلاً بعد إغلاق اتصال قاعدة البيانات؛ ويقرأه كل Repository ويحوّله صراحةً إلى Model، ثم يغلقه باستخدام `try-with-resources`.

### تحقق آمن

`DatabaseHelperSelfTest` يستخدم JDBC وهميًا، ويغطي الاستدعاء بلا معاملات، وربط معامل واحد وعدة معاملات، وعمليات التحديث، وإغلاق الموارد. لا يتصل بقاعدة المشروع ولا يغيّر بياناتها.

## إضافة كيان جديد بنفس النمط

1. أضف جدولاً وإجراءً مخزّناً بنفس الشكل (`@Action` + `@RowsAffected OUTPUT`).
2. أضف نموذجاً ومستودعاً.
3. أنشئ `XEntryController` يرث `MasterController` و`XDisplayController` يرث `MasterListController`.
4. أنشئ `XEntry.fxml` بالأزرار الستة بنفس `fx:id`، واستخدم `DisplayForm.fxml` للعرض.
5. سجّل المسارات في `FxmlResources` وأضف زراً في `MainShell.fxml`.

لا تضع `fx:controller` داخل FXML؛ `NavigationManager` يعيّن الكنترولر برمجياً ليتمكن من تمرير السجل المختار بين الفورمين.

## توثيق Javadoc

تم توليد ملفات HTML توثيقية باستخدام Javadoc وتُنشر تلقائياً على GitHub Pages:

- **الرابط:** https://mateamohammed019-cloud.github.io/card-reservation-fx/
- تحتوي على صفحات لكل الأصناف، والدوال، وفهارس البحث، وشجرة الوراثة، وأداة البحث.
- تُنشأ من خلال `maven-javadoc-plugin` في `pom.xml`، وتُنشر عبر GitHub Actions workflow.

يمكنك فتح الوثائق بعد تشغيل workflow الأول، أو عبر تبويب **Actions** في المستودع وإعادة التشغيل يدوياً.
