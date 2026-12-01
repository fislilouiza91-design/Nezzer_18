package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.alibaba.global.payment.sdk.pojo.SimpleInputFieldViewData;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.ui.pojo.KlarnaLocalData;
import com.alibaba.global.payment.ui.pojo.KlarnaPayFieldData;
import com.alibaba.global.payment.ui.pojo.KlarnaRegexModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B#\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0019J\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u0019J\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u0019J\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/KlarnaView;", "Landroid/widget/FrameLayout;", "Lcom/alibaba/global/payment/ui/widgets/m0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/KlarnaPayFieldData;", "klarnaPayFieldData", "Lcom/alibaba/global/payment/ui/pojo/KlarnaLocalData;", "cacheKlarnaData", "Lcom/alibaba/global/payment/ui/pojo/KlarnaRegexModel;", "regexModel", "Lkotlin/l;", "bindData", "(Lcom/alibaba/global/payment/ui/pojo/KlarnaPayFieldData;Lcom/alibaba/global/payment/ui/pojo/KlarnaLocalData;Lcom/alibaba/global/payment/ui/pojo/KlarnaRegexModel;)V", "Lcom/alibaba/global/payment/ui/widgets/KlarnaView$a;", "klarnaViewListener", "setKlarnaViewListener", "(Lcom/alibaba/global/payment/ui/widgets/KlarnaView$a;)V", "checkFirstNameValidate", "()V", "checkLastNameValidate", "checkBirthDayValidate", "checkGenderValidate", "checkPhoneNumberValidate", "checkSecurityNumberValidate", "checkEmailValidate", "onTopMaskViewClicked", "getUserInputKlarnaData", "()Lcom/alibaba/global/payment/ui/pojo/KlarnaLocalData;", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKlarnaView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KlarnaView.kt\ncom/alibaba/global/payment/ui/widgets/KlarnaView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,388:1\n1#2:389\n*E\n"})
public final class KlarnaView extends FrameLayout implements m0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final KlarnaMaskCustomView f12061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AppCompatCheckBox f12062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f12063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final TextView f12064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SimpleTextInputLayout f12065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final SimpleTextInputLayout f12066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final GenderTextInputLayout f12067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final BirthdayTextInputLayout f12068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final TextInputWithPrefixSelectLayout f12069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SimpleTextInputLayout f12070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SimpleTextInputLayout f12071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public a f12072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12074n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12075o;

    public interface a {
        void b(int i10);

        void c();

        void g(@NotNull KlarnaLocalData klarnaLocalData);

        void w(boolean z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KlarnaView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(attributeSet, "attrs");
    }

    public static void a(KlarnaView klarnaView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181718166")) {
            iSurgeon.surgeon$dispatch("-181718166", new Object[]{klarnaView});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    public static void b(KlarnaView klarnaView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256291337")) {
            iSurgeon.surgeon$dispatch("256291337", new Object[]{klarnaView});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    public static void c(KlarnaView klarnaView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043627918")) {
            iSurgeon.surgeon$dispatch("-1043627918", new Object[]{klarnaView, str});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    public static void d(KlarnaView klarnaView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988504533")) {
            iSurgeon.surgeon$dispatch("988504533", new Object[]{klarnaView, str});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    public static void e(KlarnaView klarnaView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1142306129")) {
            iSurgeon.surgeon$dispatch("1142306129", new Object[]{klarnaView, str});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    public static void f(KlarnaView klarnaView, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90622744")) {
            iSurgeon.surgeon$dispatch("90622744", new Object[]{klarnaView, textView});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.c();
        }
    }

    public static void g(KlarnaView klarnaView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1197429514")) {
            iSurgeon.surgeon$dispatch("-1197429514", new Object[]{klarnaView, str});
            return;
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KlarnaLocalData getUserInputKlarnaData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1893690460")) {
            return (KlarnaLocalData) iSurgeon.surgeon$dispatch("1893690460", new Object[]{this});
        }
        KlarnaLocalData klarnaLocalData = new KlarnaLocalData();
        klarnaLocalData.isUserTermsChecked = this.f12075o;
        klarnaLocalData.firstName = this.f12065e.getInputContentStr();
        klarnaLocalData.lastName = this.f12066f.getInputContentStr();
        klarnaLocalData.gender = this.f12067g.getInputContentStr();
        klarnaLocalData.birthday = this.f12068h.getInputContentStr();
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12069i;
        klarnaLocalData.phoneNumber = textInputWithPrefixSelectLayout.getInputTextString();
        klarnaLocalData.selectPrefixId = textInputWithPrefixSelectLayout.getSelectedPrefixId();
        klarnaLocalData.phoneCountryCode = textInputWithPrefixSelectLayout.getSelectedPrefixValue();
        if (this.f12073m) {
            klarnaLocalData.socialSecurityNumber = this.f12070j.getInputContentStr();
        }
        klarnaLocalData.email = this.f12071k.getInputContentStr();
        return klarnaLocalData;
    }

    public static void h(KlarnaView klarnaView, CompoundButton compoundButton, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315688640")) {
            iSurgeon.surgeon$dispatch("-1315688640", new Object[]{klarnaView, compoundButton, Boolean.valueOf(z10)});
            return;
        }
        klarnaView.f12075o = z10;
        KlarnaMaskCustomView klarnaMaskCustomView = klarnaView.f12061a;
        if (z10) {
            klarnaMaskCustomView.setClickable(true);
            klarnaMaskCustomView.setEnabled(true);
            klarnaView.j(klarnaMaskCustomView, true);
        } else {
            klarnaMaskCustomView.setClickable(true);
            klarnaMaskCustomView.setEnabled(false);
            klarnaView.j(klarnaMaskCustomView, false);
        }
        a aVar = klarnaView.f12072l;
        if (aVar != null) {
            aVar.g(klarnaView.getUserInputKlarnaData());
        }
        a aVar2 = klarnaView.f12072l;
        if (aVar2 != null) {
            aVar2.w(klarnaView.f12075o);
        }
    }

    public final void bindData(@NotNull KlarnaPayFieldData klarnaPayFieldData, @Nullable KlarnaLocalData cacheKlarnaData, @NotNull KlarnaRegexModel regexModel) {
        char c10;
        dp0.g gVar;
        String strA;
        char c11;
        a aVar;
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2100678619")) {
            iSurgeon.surgeon$dispatch("-2100678619", new Object[]{this, klarnaPayFieldData, cacheKlarnaData, regexModel});
            return;
        }
        kotlin.jvm.internal.i.f(klarnaPayFieldData, "klarnaPayFieldData");
        kotlin.jvm.internal.i.f(regexModel, "regexModel");
        this.f12075o = klarnaPayFieldData.agreeTerm;
        this.f12074n = klarnaPayFieldData.agreeVisible;
        this.f12073m = klarnaPayFieldData.ssNumVisible;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-119166109");
        SimpleTextInputLayout simpleTextInputLayout = this.f12071k;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = this.f12069i;
        BirthdayTextInputLayout birthdayTextInputLayout = this.f12068h;
        GenderTextInputLayout genderTextInputLayout = this.f12067g;
        SimpleTextInputLayout simpleTextInputLayout2 = this.f12066f;
        SimpleTextInputLayout simpleTextInputLayout3 = this.f12065e;
        SimpleTextInputLayout simpleTextInputLayout4 = this.f12070j;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-119166109", new Object[]{this});
        } else {
            simpleTextInputLayout3.setSimpleTextChangeListener(new com.alibaba.global.payment.paypal.c(this));
            simpleTextInputLayout2.setSimpleTextChangeListener(new n0(this));
            genderTextInputLayout.setGenderTextChangeListener(new com.alibaba.aliexpresshd.home.ui.i(this));
            birthdayTextInputLayout.setBirthdayTextChangeListener(new o0(this));
            textInputWithPrefixSelectLayout.setOnTextInputWithPrefixListener(new q0(this));
            simpleTextInputLayout4.setSimpleTextChangeListener(new b8.c(this, i10));
            simpleTextInputLayout.setSimpleTextChangeListener(new com.alibaba.global.payment.sdk.front.a(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon3, "-1844280647");
        AppCompatCheckBox appCompatCheckBox = this.f12062b;
        if (zSupport2) {
            iSurgeon3.surgeon$dispatch("-1844280647", new Object[]{this, klarnaPayFieldData});
            c10 = 2;
        } else {
            if (this.f12074n) {
                appCompatCheckBox.setVisibility(0);
            } else {
                appCompatCheckBox.setVisibility(8);
            }
            Spanned spannedFromHtml = Html.fromHtml(klarnaPayFieldData.termUrl);
            TextView textView = this.f12063c;
            textView.setText(spannedFromHtml);
            com.alibaba.global.payment.ui.utils.e.f(textView);
            boolean z10 = this.f12074n;
            KlarnaMaskCustomView klarnaMaskCustomView = this.f12061a;
            if (z10) {
                klarnaMaskCustomView.setCallback(this);
                try {
                    c10 = 2;
                    try {
                        textView.setTextColor(getContext().getResources().getColor(2131100245));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        th = th2;
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c10 = 2;
                }
                appCompatCheckBox.setChecked(this.f12075o);
                if (this.f12075o) {
                    klarnaMaskCustomView.setClickable(true);
                    klarnaMaskCustomView.setEnabled(true);
                    j(klarnaMaskCustomView, true);
                } else {
                    klarnaMaskCustomView.setClickable(true);
                    klarnaMaskCustomView.setEnabled(false);
                    j(klarnaMaskCustomView, false);
                }
                appCompatCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.global.payment.ui.widgets.p0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                        KlarnaView.h(this.f12430a, compoundButton, z11);
                    }
                });
            } else {
                c10 = 2;
                try {
                    textView.setTextColor(getContext().getResources().getColor(2131100255));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th4) {
                    Result.constructor-impl(kotlin.g.a(th4));
                }
                klarnaMaskCustomView.setClickable(true);
                j(klarnaMaskCustomView, true);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "481275973")) {
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[1] = klarnaPayFieldData;
            objArr[c10] = regexModel;
            iSurgeon4.surgeon$dispatch("481275973", objArr);
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(klarnaPayFieldData.title);
            TextView textView2 = this.f12064d;
            if (zIsEmpty) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(klarnaPayFieldData.title);
            }
            SimpleInputFieldViewData simpleInputFieldViewData = new SimpleInputFieldViewData();
            simpleInputFieldViewData.initValue = klarnaPayFieldData.firstName;
            simpleInputFieldViewData.regexItemDataList = regexModel.getRegexItemListForFirstName();
            i(klarnaPayFieldData, simpleInputFieldViewData, "firstName");
            simpleTextInputLayout3.setInputFieldViewData(simpleInputFieldViewData);
            SimpleInputFieldViewData simpleInputFieldViewData2 = new SimpleInputFieldViewData();
            simpleInputFieldViewData2.initValue = klarnaPayFieldData.lastName;
            simpleInputFieldViewData2.regexItemDataList = regexModel.getRegexItemListForLastName();
            i(klarnaPayFieldData, simpleInputFieldViewData2, "lastName");
            simpleTextInputLayout2.setInputFieldViewData(simpleInputFieldViewData2);
            SimpleInputFieldViewData simpleInputFieldViewData3 = new SimpleInputFieldViewData();
            simpleInputFieldViewData3.initValue = klarnaPayFieldData.birthDay;
            simpleInputFieldViewData3.regexItemDataList = regexModel.getRegexItemListForBirtyDay();
            i(klarnaPayFieldData, simpleInputFieldViewData3, "birthDay");
            birthdayTextInputLayout.setInputFieldViewData(simpleInputFieldViewData3);
            SimpleInputFieldViewData simpleInputFieldViewData4 = new SimpleInputFieldViewData();
            simpleInputFieldViewData4.initValue = klarnaPayFieldData.gender;
            simpleInputFieldViewData4.regexItemDataList = regexModel.getRegexItemListForGender();
            i(klarnaPayFieldData, simpleInputFieldViewData4, "gender");
            genderTextInputLayout.setInputFieldViewData(simpleInputFieldViewData4);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-229750754")) {
                Object[] objArr2 = new Object[3];
                objArr2[0] = this;
                objArr2[1] = klarnaPayFieldData;
                objArr2[c10] = regexModel;
                iSurgeon5.surgeon$dispatch("-229750754", objArr2);
            } else {
                TextInputFieldData textInputFieldData = new TextInputFieldData();
                textInputFieldData.prefixList = klarnaPayFieldData.prefixList;
                textInputFieldData.selectPrefixId = klarnaPayFieldData.selectPrefixId;
                textInputFieldData.keyboardType = TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE;
                Map<String, String> map = klarnaPayFieldData.inputHint;
                if (map != null && map.containsKey("phoneNum")) {
                    textInputFieldData.hint = klarnaPayFieldData.inputHint.get("phoneNum");
                }
                Map<String, String> map2 = klarnaPayFieldData.inputFormat;
                if (map2 != null && map2.containsKey("phoneNum")) {
                    textInputFieldData.format = klarnaPayFieldData.inputFormat.get("phoneNum");
                }
                textInputFieldData.regexItemList = regexModel.getRegexItemListForPhoneNum();
                textInputFieldData.value = klarnaPayFieldData.phoneNum;
                textInputWithPrefixSelectLayout.setTextInputFieldData(textInputFieldData);
            }
            SimpleInputFieldViewData simpleInputFieldViewData5 = new SimpleInputFieldViewData();
            simpleInputFieldViewData5.initValue = klarnaPayFieldData.ssNum;
            simpleInputFieldViewData5.regexItemDataList = regexModel.getRegexItemListForSecurityNum();
            i(klarnaPayFieldData, simpleInputFieldViewData5, "ssNum");
            simpleTextInputLayout4.setInputFieldViewData(simpleInputFieldViewData5);
            SimpleInputFieldViewData simpleInputFieldViewData6 = new SimpleInputFieldViewData();
            try {
                if (TextUtils.isEmpty(klarnaPayFieldData.email) && (gVar = yj.a.f17350d) != null && gVar.b()) {
                    dp0.g gVar2 = yj.a.f17350d;
                    if (gVar2 == null || (strA = gVar2.a()) == null) {
                        strA = CodeInputView.EMPTY_TEXT;
                    }
                    klarnaPayFieldData.email = strA;
                }
            } catch (Exception unused) {
            }
            simpleInputFieldViewData6.initValue = klarnaPayFieldData.email;
            simpleInputFieldViewData6.regexItemDataList = regexModel.getRegexItemListForEmail();
            i(klarnaPayFieldData, simpleInputFieldViewData6, "email");
            simpleTextInputLayout.setInputFieldViewData(simpleInputFieldViewData6);
        }
        if (this.f12073m) {
            c11 = 0;
            simpleTextInputLayout4.setVisibility(0);
        } else {
            c11 = 0;
            simpleTextInputLayout4.setVisibility(8);
        }
        if (cacheKlarnaData != null) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1380141238")) {
                Object[] objArr3 = new Object[2];
                objArr3[c11] = this;
                objArr3[1] = cacheKlarnaData;
                iSurgeon6.surgeon$dispatch("-1380141238", objArr3);
            } else {
                if (this.f12074n) {
                    appCompatCheckBox.setChecked(cacheKlarnaData.isUserTermsChecked);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.firstName)) {
                    simpleTextInputLayout3.setInputText(cacheKlarnaData.firstName);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.lastName)) {
                    simpleTextInputLayout2.setInputText(cacheKlarnaData.lastName);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.gender)) {
                    genderTextInputLayout.setInputText(cacheKlarnaData.gender);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.birthday)) {
                    birthdayTextInputLayout.setInputText(cacheKlarnaData.birthday);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.phoneNumber)) {
                    textInputWithPrefixSelectLayout.setInputTextString(cacheKlarnaData.phoneNumber);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.selectPrefixId)) {
                    textInputWithPrefixSelectLayout.setSelectPrefixIdWithCheck(cacheKlarnaData.selectPrefixId);
                }
                if (this.f12073m && !TextUtils.isEmpty(cacheKlarnaData.socialSecurityNumber)) {
                    simpleTextInputLayout4.setInputText(cacheKlarnaData.socialSecurityNumber);
                }
                if (!TextUtils.isEmpty(cacheKlarnaData.email)) {
                    simpleTextInputLayout.setInputText(cacheKlarnaData.email);
                }
            }
        }
        if (!this.f12074n || (aVar = this.f12072l) == null) {
            return;
        }
        aVar.w(this.f12075o);
    }

    public final void checkBirthDayValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570586266")) {
            iSurgeon.surgeon$dispatch("570586266", new Object[]{this});
        } else {
            this.f12068h.checkValid();
        }
    }

    public final void checkEmailValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753904587")) {
            iSurgeon.surgeon$dispatch("753904587", new Object[]{this});
        } else {
            this.f12071k.checkValid();
        }
    }

    public final void checkFirstNameValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625204396")) {
            iSurgeon.surgeon$dispatch("625204396", new Object[]{this});
        } else {
            this.f12065e.checkValid();
        }
    }

    public final void checkGenderValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-589280330")) {
            iSurgeon.surgeon$dispatch("-589280330", new Object[]{this});
        } else {
            this.f12067g.checkValid();
        }
    }

    public final void checkLastNameValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625260598")) {
            iSurgeon.surgeon$dispatch("1625260598", new Object[]{this});
        } else {
            this.f12066f.checkValid();
        }
    }

    public final void checkPhoneNumberValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898699824")) {
            iSurgeon.surgeon$dispatch("1898699824", new Object[]{this});
        } else {
            this.f12069i.checkValid();
        }
    }

    public final void checkSecurityNumberValidate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569420082")) {
            iSurgeon.surgeon$dispatch("-569420082", new Object[]{this});
        } else if (this.f12073m) {
            this.f12070j.checkValid();
        }
    }

    public final void i(KlarnaPayFieldData klarnaPayFieldData, SimpleInputFieldViewData simpleInputFieldViewData, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246475411")) {
            iSurgeon.surgeon$dispatch("-246475411", new Object[]{this, klarnaPayFieldData, simpleInputFieldViewData, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, String> map = klarnaPayFieldData.inputHint;
        if (map != null && map.containsKey(str)) {
            simpleInputFieldViewData.inputHint = klarnaPayFieldData.inputHint.get(str);
        }
        Map<String, String> map2 = klarnaPayFieldData.inputFormat;
        if (map2 == null || !map2.containsKey(str)) {
            return;
        }
        simpleInputFieldViewData.inputFormat = klarnaPayFieldData.inputFormat.get(str);
    }

    public final void j(ViewGroup viewGroup, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "468140201")) {
            iSurgeon.surgeon$dispatch("468140201", new Object[]{this, viewGroup, Boolean.valueOf(z10)});
            return;
        }
        if (viewGroup != null) {
            try {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt instanceof ViewGroup) {
                        if (childAt instanceof EditText) {
                            childAt.setEnabled(z10);
                            childAt.setClickable(z10);
                        } else if (childAt instanceof Button) {
                            childAt.setClickable(z10);
                            childAt.setEnabled(z10);
                        } else {
                            j((ViewGroup) childAt, z10);
                        }
                    } else if (childAt instanceof EditText) {
                        childAt.setEnabled(z10);
                        childAt.setClickable(z10);
                    } else if (childAt instanceof Button) {
                        childAt.setEnabled(z10);
                        childAt.setClickable(z10);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.alibaba.global.payment.ui.widgets.m0
    public void onTopMaskViewClicked() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064278869")) {
            iSurgeon.surgeon$dispatch("1064278869", new Object[]{this});
        } else {
            com.alibaba.global.payment.ui.utils.h.a(getContext(), getContext().getResources().getString(2131888871));
        }
    }

    public final void setKlarnaViewListener(@NotNull a klarnaViewListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95065477")) {
            iSurgeon.surgeon$dispatch("-95065477", new Object[]{this, klarnaViewListener});
        } else {
            kotlin.jvm.internal.i.f(klarnaViewListener, "klarnaViewListener");
            this.f12072l = klarnaViewListener;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public KlarnaView(@NotNull Context context, @NotNull AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(attributeSet, "attrs");
        LayoutInflater.from(context).inflate(2131560372, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131368380);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.view_k…rna_mask_input_container)");
        this.f12061a = (KlarnaMaskCustomView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131362683);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.cb_klarna_user_terms_checkbox)");
        this.f12062b = (AppCompatCheckBox) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131367523);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.tv_klarna_user_terms)");
        this.f12063c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367132);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.tv_buyer_personal_info_title)");
        this.f12064d = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131366552);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.sti_klarna_first_name)");
        SimpleTextInputLayout simpleTextInputLayout = (SimpleTextInputLayout) viewFindViewById5;
        this.f12065e = simpleTextInputLayout;
        View viewFindViewById6 = findViewById(2131366554);
        kotlin.jvm.internal.i.e(viewFindViewById6, "findViewById(R.id.sti_klarna_last_name)");
        SimpleTextInputLayout simpleTextInputLayout2 = (SimpleTextInputLayout) viewFindViewById6;
        this.f12066f = simpleTextInputLayout2;
        View viewFindViewById7 = findViewById(2131366553);
        kotlin.jvm.internal.i.e(viewFindViewById7, "findViewById(R.id.sti_klarna_gender)");
        this.f12067g = (GenderTextInputLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(2131366550);
        kotlin.jvm.internal.i.e(viewFindViewById8, "findViewById(R.id.sti_klarna_birthday)");
        this.f12068h = (BirthdayTextInputLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(2131366555);
        kotlin.jvm.internal.i.e(viewFindViewById9, "findViewById(R.id.sti_klarna_phone_number)");
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout = (TextInputWithPrefixSelectLayout) viewFindViewById9;
        this.f12069i = textInputWithPrefixSelectLayout;
        View viewFindViewById10 = findViewById(2131366556);
        kotlin.jvm.internal.i.e(viewFindViewById10, "findViewById(R.id.sti_klarna_security_num)");
        SimpleTextInputLayout simpleTextInputLayout3 = (SimpleTextInputLayout) viewFindViewById10;
        this.f12070j = simpleTextInputLayout3;
        View viewFindViewById11 = findViewById(2131366551);
        kotlin.jvm.internal.i.e(viewFindViewById11, "findViewById(R.id.sti_klarna_email)");
        SimpleTextInputLayout simpleTextInputLayout4 = (SimpleTextInputLayout) viewFindViewById11;
        this.f12071k = simpleTextInputLayout4;
        simpleTextInputLayout4.setIsLastInput(true);
        mk.a aVar = new mk.a();
        aVar.a(new cd0.g(this, 1));
        simpleTextInputLayout4.setDoneClickEventListener(aVar);
        simpleTextInputLayout.setSimpleTextLayoutBackground(2131232053);
        simpleTextInputLayout2.setSimpleTextLayoutBackground(2131232053);
        textInputWithPrefixSelectLayout.setPrefixLayoutBackground(2131232053);
        textInputWithPrefixSelectLayout.setInputLayoutBackground(2131232053);
        simpleTextInputLayout3.setSimpleTextLayoutBackground(2131232053);
        simpleTextInputLayout4.setSimpleTextLayoutBackground(2131232053);
    }

    public /* synthetic */ KlarnaView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
