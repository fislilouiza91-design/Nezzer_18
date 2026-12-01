# البحث بالصورة في Nezzer

يستخدم مسار البحث بالصورة خوادم AliExpress نفسها، ولا يعتمد على Google Lens أو خدمة صور خارجية.

## آلية التنفيذ

1. يختار المستخدم صورة من المعرض أو الكاميرا أو يشارك صورة إلى Nezzer.
2. يقرأ Nezzer الصورة محليًا، ويتحقق من أن أقصر ضلع لا يقل عن 200 بكسل.
3. يصغّر الصورة إلى حد أقصى 640 بكسل للضلع الأطول، ويضغطها بصيغة JPEG، ثم يحولها إلى Base64 دون أسطر جديدة.
4. يجهز Nezzer طلب Mtop إلى:
   `mtop.relationrecommend.aliexpressrecommend.recommend`, الإصدار `1.0`، مع `appId=19587`.
5. يتضمن الطلب `image_base64` و`image_encoding=base64` و`image_format=jpg` و`type=base64-jpg`، مع `uploadType=scanphoto` للمعرض أو `takephoto` للكاميرا، إلى جانب معاملات البحث بالصورة.
6. عند استلام مفتاح الصورة `tfsKey`، يرسل Nezzer طلب النتائج مع `tfskey=tfsKey` ومعلمات البحث التي يعيدها الخادم إن وجدت. يستخدم محرك AliExpress قيمة `image=fileId` في طلبات الصفحات التالية.
7. يحوّل Nezzer المنتجات المستلمة إلى نموذج المنتجات الحالي ويعرضها داخل نافذة النتائج.

خوارزمية المقارنة البصرية وترتيب التشابه تعمل على خوادم AliExpress؛ Nezzer لا ينفّذ نموذج تعرّف بصري محليًا، بل يجهّز الصورة ويرسلها ويعرض نتائج الخادم.

## ما كشفه تحليل تطبيق AliExpress

- `ImageSearchServiceImpl` و`IrpActivity` و`IrpPresenter` تشكل مسار البحث المرئي الأصلي.
- `Leg1/c` يقرأ الصورة المحلية ويجهز نسخة Base64 بصيغة JPG أو WebP. إعدادات `ImageRule` التي فُحصت تشير إلى حد أقصى 640 بكسل وحد أدنى 200 بكسل، كما أن الترميز يستخدم Base64 دون فواصل أسطر.
- `Lbr0/e$a` يبني طلب `mtop.relationrecommend.aliexpressrecommend.recommend` مع `image_base64` و`image_url` و`image_encoding` و`image_format` ومعاملات البحث بالصورة.
- استجابة الرفع تحتوي على `tfsKey` و`url`. يمرر التطبيق `tfsKey` إلى واجهة `ImageSearch.result.setSearchParams`، ثم يستخدمه محرك النتائج.
- `ImageSearchV3Presenter` و`ImageSearchDataSourceV3` يستخدمان معلمات مثل `searchBizScene=imageSearch` و`style=gallery` و`clientType=android` و`isAENSearch` و`supportNJ` و`appId=19587`، ويحدّثان حالة الصفحات من `searchParams` و`result.pageInfo.fileId`.
- طلبات التطبيق الأصلي تمر عبر `GdmOceanNetScene`. أما Nezzer فيعيد استخدام توقيع Mtop H5 الموجود في محركه الحالي، مع نفس endpoint و`appId`، لإرسال طلب Base64 ثم طلب النتائج.

## حدود التنفيذ الحالية

- لم نعد نعتمد على صفحة `uploading.html` أو على اختيار ملف داخل صفحة الويب لتنفيذ البحث؛ الصورة تُجهز محليًا وتُرسل في طلب Mtop.
- لم ننسخ مكتبات AliExpress الخاصة بـSecurityGuard أو GDM إلى Nezzer. توقيع Nezzer المستخدم هنا هو توقيع Mtop H5 الموجود أصلًا في المشروع. يجب التحقق على جهاز فعلي من أن الخادم يقبل هذا التوقيع لطلب `image_base64`؛ فقد يفرض الخادم في هذا المسار ترويسات GDM/الأمان الخاصة بالتطبيق الأصلي.
- لم يتم بناء APK أو إجراء اختبار شبكة حي من هذه البيئة. لذلك لا نعلن أن البحث مكتمل قبل التأكد من استلام `tfsKey` ثم المنتجات على هاتف Android.
- إذا رفض الخادم توقيع H5 في مرحلة `image_base64`، فستكون العقبة المتبقية هي تكامل GDM/SecurityGuard الأصلي، وليس خوارزمية تشابه الصور.

## الحفاظ على المشروع

- محرك البحث الحالي برابط المنتج لم يتغير في مساره العادي.
- لم تتغير إعدادات التوقيع الحالية أو ملفات GitHub Actions أو ملفات الترخيص.
- لا يتم بناء APK ضمن هذا العمل؛ المشروع يبقى مصدرًا ليُبنى في GitHub Actions.
