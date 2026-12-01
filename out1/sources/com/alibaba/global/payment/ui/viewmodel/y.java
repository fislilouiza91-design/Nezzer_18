package com.alibaba.global.payment.ui.viewmodel;

import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.sdk.util.CardFieldValidationErrorTypeEnum;
import com.alibaba.global.payment.sdk.util.CreditCardValidationUtil;
import com.alibaba.global.payment.ui.pojo.KlarnaLocalData;
import com.alibaba.global.payment.ui.pojo.KlarnaPayFieldData;
import com.alibaba.global.payment.ui.pojo.KlarnaRegexModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentKlarnaViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentKlarnaViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentKlarnaViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1855#2,2:244\n*S KotlinDebug\n*F\n+ 1 PaymentKlarnaViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentKlarnaViewModel\n*L\n173#1:244,2\n*E\n"})
public final class y extends hk.c implements hk.i, com.alibaba.global.payment.sdk.viewmodel.d, com.alibaba.global.payment.sdk.viewmodel.n, com.alibaba.global.payment.sdk.viewmodel.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<Map<String, Object>>> f11861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C0250e0<KlarnaPayFieldData> f11862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<KlarnaLocalData> f11863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11868m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final C0250e0<Boolean> f11870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public KlarnaRegexModel f11871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11872q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11873r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final androidx.p002lifecycle.d0<Triple<KlarnaPayFieldData, KlarnaLocalData, KlarnaRegexModel>> f11874s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public KlarnaLocalData f11875t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$termAndCondition");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11858c = iDMComponent;
        this.f11859d = new C0250e0<>();
        this.f11860e = new C0250e0<>();
        this.f11861f = new C0250e0<>();
        C0250e0<KlarnaPayFieldData> c0250e0 = new C0250e0<>();
        this.f11862g = c0250e0;
        this.f11863h = new com.alibaba.global.payment.sdk.model.a<>("cacheKlarnaLiveData", this);
        this.f11864i = new C0250e0<>();
        this.f11865j = new C0250e0<>();
        this.f11866k = new C0250e0<>();
        this.f11867l = new C0250e0<>();
        this.f11868m = new C0250e0<>();
        this.f11869n = new C0250e0<>();
        this.f11870o = new C0250e0<>();
        this.f11872q = 1;
        this.f11873r = 1;
        final androidx.p002lifecycle.d0<Triple<KlarnaPayFieldData, KlarnaLocalData, KlarnaRegexModel>> d0Var = new androidx.p002lifecycle.d0<>();
        d0Var.n(c0250e0, new androidx.p002lifecycle.f0() { // from class: com.alibaba.global.payment.ui.viewmodel.x
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                y.X0(this.f11856a, d0Var, (KlarnaPayFieldData) obj);
            }
        });
        this.f11874s = d0Var;
    }

    public static void X0(y yVar, androidx.p002lifecycle.d0 d0Var, KlarnaPayFieldData klarnaPayFieldData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348618383")) {
            iSurgeon.surgeon$dispatch("1348618383", new Object[]{yVar, d0Var, klarnaPayFieldData});
            return;
        }
        kotlin.jvm.internal.i.f(yVar, "this$0");
        if (klarnaPayFieldData == null || yVar.f11871p == null) {
            return;
        }
        KlarnaLocalData klarnaLocalDataD = yVar.f11863h.d();
        KlarnaRegexModel klarnaRegexModel = yVar.f11871p;
        kotlin.jvm.internal.i.c(klarnaRegexModel);
        d0Var.m(new Triple(klarnaPayFieldData, klarnaLocalDataD, klarnaRegexModel));
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241953019")) {
            return (String) iSurgeon.surgeon$dispatch("241953019", new Object[]{this});
        }
        KlarnaLocalData klarnaLocalData = this.f11875t;
        String string = klarnaLocalData != null ? klarnaLocalData.firstName : null;
        if (string == null) {
            StringBuilder sb2 = new StringBuilder(" ");
            KlarnaLocalData klarnaLocalData2 = this.f11875t;
            sb2.append(klarnaLocalData2 != null ? klarnaLocalData2.lastName : null);
            string = sb2.toString();
        }
        return string == null ? CodeInputView.EMPTY_TEXT : string;
    }

    @Override // hk.c
    public final boolean T0() {
        KlarnaLocalData klarnaLocalData;
        KlarnaLocalData klarnaLocalData2;
        KlarnaLocalData klarnaLocalData3;
        KlarnaLocalData klarnaLocalData4;
        KlarnaPayFieldData klarnaPayFieldDataD;
        KlarnaLocalData klarnaLocalData5;
        String str;
        KlarnaLocalData klarnaLocalData6;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435522848")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1435522848", new Object[]{this})).booleanValue();
        }
        KlarnaLocalData klarnaLocalData7 = this.f11875t;
        return ((klarnaLocalData7 == null || (str7 = klarnaLocalData7.firstName) == null || !(kotlin.text.w.E(str7) ^ true)) && ((klarnaLocalData = this.f11875t) == null || (str6 = klarnaLocalData.lastName) == null || !(kotlin.text.w.E(str6) ^ true)) && (((klarnaLocalData2 = this.f11875t) == null || (str5 = klarnaLocalData2.birthday) == null || !(kotlin.text.w.E(str5) ^ true)) && (((klarnaLocalData3 = this.f11875t) == null || (str4 = klarnaLocalData3.gender) == null || !(kotlin.text.w.E(str4) ^ true)) && (((klarnaLocalData4 = this.f11875t) == null || (str3 = klarnaLocalData4.phoneNumber) == null || !(kotlin.text.w.E(str3) ^ true)) && (((klarnaPayFieldDataD = this.f11862g.d()) == null || !klarnaPayFieldDataD.ssNumVisible || (klarnaLocalData6 = this.f11875t) == null || (str2 = klarnaLocalData6.socialSecurityNumber) == null || !(kotlin.text.w.E(str2) ^ true)) && ((klarnaLocalData5 = this.f11875t) == null || (str = klarnaLocalData5.email) == null || !(kotlin.text.w.E(str) ^ true))))))) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x020d  */
    /* JADX WARN: Code duplicated, block: B:84:0x014a  */
    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        boolean z10;
        boolean z11;
        boolean zBooleanValue5;
        List<TextInputFieldData.RegexItemData> regexItemListForPhoneNum;
        boolean zBooleanValue6;
        boolean zBooleanValue7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36516598")) {
            iSurgeon.surgeon$dispatch("-36516598", new Object[]{this, pVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1418421962")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1418421962", new Object[]{this})).booleanValue();
        } else {
            KlarnaLocalData klarnaLocalData = this.f11875t;
            String str = klarnaLocalData != null ? klarnaLocalData.firstName : null;
            KlarnaRegexModel klarnaRegexModel = this.f11871p;
            zBooleanValue = com.alibaba.global.payment.sdk.util.t.b(str, klarnaRegexModel != null ? klarnaRegexModel.getRegexItemListForFirstName() : null) == null;
            this.f11864i.m(Boolean.valueOf(!zBooleanValue));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1627251468")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1627251468", new Object[]{this})).booleanValue();
        } else {
            KlarnaLocalData klarnaLocalData2 = this.f11875t;
            String str2 = klarnaLocalData2 != null ? klarnaLocalData2.lastName : null;
            KlarnaRegexModel klarnaRegexModel2 = this.f11871p;
            zBooleanValue2 = com.alibaba.global.payment.sdk.util.t.b(str2, klarnaRegexModel2 != null ? klarnaRegexModel2.getRegexItemListForLastName() : null) == null;
            this.f11865j.m(Boolean.valueOf(!zBooleanValue2));
        }
        boolean z12 = zBooleanValue & zBooleanValue2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1613041496")) {
            zBooleanValue3 = ((Boolean) iSurgeon4.surgeon$dispatch("1613041496", new Object[]{this})).booleanValue();
        } else {
            KlarnaLocalData klarnaLocalData3 = this.f11875t;
            String str3 = klarnaLocalData3 != null ? klarnaLocalData3.birthday : null;
            KlarnaRegexModel klarnaRegexModel3 = this.f11871p;
            zBooleanValue3 = com.alibaba.global.payment.sdk.util.t.b(str3, klarnaRegexModel3 != null ? klarnaRegexModel3.getRegexItemListForBirtyDay() : null) == null;
            this.f11866k.m(Boolean.valueOf(!zBooleanValue3));
        }
        boolean z13 = z12 & zBooleanValue3;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "176049396")) {
            zBooleanValue4 = ((Boolean) iSurgeon5.surgeon$dispatch("176049396", new Object[]{this})).booleanValue();
        } else {
            KlarnaLocalData klarnaLocalData4 = this.f11875t;
            String str4 = klarnaLocalData4 != null ? klarnaLocalData4.gender : null;
            KlarnaRegexModel klarnaRegexModel4 = this.f11871p;
            zBooleanValue4 = com.alibaba.global.payment.sdk.util.t.b(str4, klarnaRegexModel4 != null ? klarnaRegexModel4.getRegexItemListForGender() : null) == null;
            this.f11867l.m(Boolean.valueOf(!zBooleanValue4));
        }
        boolean z14 = z13 & zBooleanValue4;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "773820218")) {
            zBooleanValue5 = ((Boolean) iSurgeon6.surgeon$dispatch("773820218", new Object[]{this})).booleanValue();
        } else {
            int i10 = this.f11873r;
            int i11 = this.f11872q;
            if (i10 != i11) {
                if (i10 != i11) {
                    KlarnaLocalData klarnaLocalData5 = this.f11875t;
                    z10 = TextUtils.isEmpty(klarnaLocalData5 != null ? klarnaLocalData5.selectPrefixId : null) ? false : true;
                }
            }
            KlarnaRegexModel klarnaRegexModel5 = this.f11871p;
            if (klarnaRegexModel5 == null || (regexItemListForPhoneNum = klarnaRegexModel5.getRegexItemListForPhoneNum()) == null) {
                z11 = true;
            } else {
                z11 = true;
                for (TextInputFieldData.RegexItemData regexItemData : regexItemListForPhoneNum) {
                    boolean zIsEmpty = TextUtils.isEmpty(regexItemData.regex);
                    String str5 = CodeInputView.EMPTY_TEXT;
                    if (!zIsEmpty) {
                        try {
                            Pattern patternCompile = Pattern.compile(regexItemData.regex);
                            KlarnaLocalData klarnaLocalData6 = this.f11875t;
                            String str6 = klarnaLocalData6 != null ? klarnaLocalData6.phoneNumber : null;
                            if (str6 != null) {
                                str5 = str6;
                            }
                            if (!patternCompile.matcher(str5).matches()) {
                                z11 = false;
                            }
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                    } else if (!TextUtils.isEmpty(regexItemData.validateMethod) && TextInputFieldData.CPF_VALID_METHOD.equals(regexItemData.validateMethod)) {
                        KlarnaLocalData klarnaLocalData7 = this.f11875t;
                        String str7 = klarnaLocalData7 != null ? klarnaLocalData7.phoneNumber : null;
                        if (str7 != null) {
                            str5 = str7;
                        }
                        if (CardFieldValidationErrorTypeEnum.SUCCESS != CreditCardValidationUtil.a(str5)) {
                            z11 = false;
                        }
                    }
                }
            }
            zBooleanValue5 = z10 & z11;
            this.f11868m.m(Boolean.valueOf(!zBooleanValue5));
        }
        boolean z15 = z14 & zBooleanValue5;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1771929100")) {
            zBooleanValue6 = ((Boolean) iSurgeon7.surgeon$dispatch("1771929100", new Object[]{this})).booleanValue();
        } else {
            KlarnaPayFieldData klarnaPayFieldDataD = this.f11862g.d();
            if (klarnaPayFieldDataD == null || !klarnaPayFieldDataD.ssNumVisible) {
                zBooleanValue6 = true;
            } else {
                KlarnaLocalData klarnaLocalData8 = this.f11875t;
                String str8 = klarnaLocalData8 != null ? klarnaLocalData8.socialSecurityNumber : null;
                KlarnaRegexModel klarnaRegexModel6 = this.f11871p;
                if (com.alibaba.global.payment.sdk.util.t.b(str8, klarnaRegexModel6 != null ? klarnaRegexModel6.getRegexItemListForSecurityNum() : null) == null) {
                    zBooleanValue6 = true;
                } else {
                    zBooleanValue6 = false;
                }
            }
            this.f11869n.m(Boolean.valueOf(!zBooleanValue6));
        }
        boolean z16 = z15 & zBooleanValue6;
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-883975339")) {
            zBooleanValue7 = ((Boolean) iSurgeon8.surgeon$dispatch("-883975339", new Object[]{this})).booleanValue();
        } else {
            KlarnaLocalData klarnaLocalData9 = this.f11875t;
            String str9 = klarnaLocalData9 != null ? klarnaLocalData9.email : null;
            KlarnaRegexModel klarnaRegexModel7 = this.f11871p;
            zBooleanValue7 = com.alibaba.global.payment.sdk.util.t.b(str9, klarnaRegexModel7 != null ? klarnaRegexModel7.getRegexItemListForEmail() : null) == null;
            this.f11870o.m(Boolean.valueOf(true ^ zBooleanValue7));
        }
        pVar.invoke(Boolean.valueOf(zBooleanValue7 & z16), (Object) null);
    }

    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707569952")) {
            iSurgeon.surgeon$dispatch("1707569952", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11858c;
        iDMComponent.record();
        C0250e0<KlarnaPayFieldData> c0250e0 = this.f11862g;
        KlarnaPayFieldData klarnaPayFieldDataD = c0250e0.d();
        if (klarnaPayFieldDataD != null && klarnaPayFieldDataD.agreeVisible) {
            KlarnaLocalData klarnaLocalData = this.f11875t;
            if (klarnaLocalData == null || !klarnaLocalData.isUserTermsChecked) {
                iDMComponent.writeFields("agreeTerm", "false");
            } else {
                iDMComponent.writeFields("agreeTerm", "true");
            }
        }
        KlarnaLocalData klarnaLocalData2 = this.f11875t;
        String str = klarnaLocalData2 != null ? klarnaLocalData2.firstName : null;
        String str2 = CodeInputView.EMPTY_TEXT;
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("firstName", str);
        KlarnaLocalData klarnaLocalData3 = this.f11875t;
        String str3 = klarnaLocalData3 != null ? klarnaLocalData3.lastName : null;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("lastName", str3);
        KlarnaLocalData klarnaLocalData4 = this.f11875t;
        String str4 = klarnaLocalData4 != null ? klarnaLocalData4.birthday : null;
        if (str4 == null) {
            str4 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("birthDay", str4);
        KlarnaLocalData klarnaLocalData5 = this.f11875t;
        String str5 = klarnaLocalData5 != null ? klarnaLocalData5.gender : null;
        if (str5 == null) {
            str5 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("gender", str5);
        KlarnaLocalData klarnaLocalData6 = this.f11875t;
        String str6 = klarnaLocalData6 != null ? klarnaLocalData6.phoneNumber : null;
        if (str6 == null) {
            str6 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("phoneNum", str6);
        KlarnaLocalData klarnaLocalData7 = this.f11875t;
        String str7 = klarnaLocalData7 != null ? klarnaLocalData7.selectPrefixId : null;
        if (str7 == null) {
            str7 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("selectPrefixId", str7);
        KlarnaLocalData klarnaLocalData8 = this.f11875t;
        String str8 = klarnaLocalData8 != null ? klarnaLocalData8.phoneCountryCode : null;
        if (str8 == null) {
            str8 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("phoneCountryCode", str8);
        KlarnaLocalData klarnaLocalData9 = this.f11875t;
        String str9 = klarnaLocalData9 != null ? klarnaLocalData9.email : null;
        if (str9 == null) {
            str9 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("email", str9);
        KlarnaPayFieldData klarnaPayFieldDataD2 = c0250e0.d();
        if (klarnaPayFieldDataD2 != null && klarnaPayFieldDataD2.ssNumVisible) {
            KlarnaLocalData klarnaLocalData10 = this.f11875t;
            String str10 = klarnaLocalData10 != null ? klarnaLocalData10.socialSecurityNumber : null;
            if (str10 != null) {
                str2 = str10;
            }
            iDMComponent.writeFields("ssNum", str2);
        }
        Boolean bool = Boolean.TRUE;
        Pair pair = new Pair("showEdit", bool);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(iDMComponent.getFields().get("firstName"));
        sb2.append(' ');
        sb2.append(iDMComponent.getFields().get("lastName"));
        pVar.invoke(bool, kotlin.collections.i0.i(new Pair[]{pair, new Pair("foldTitle", sb2.toString()), new Pair("collectParams", kotlin.collections.i0.i(new Pair[]{new Pair("agreeTerm", iDMComponent.getFields().get("agreeTerm")), new Pair("firstName", iDMComponent.getFields().get("firstName")), new Pair("lastName", iDMComponent.getFields().get("lastName")), new Pair("birthDay", iDMComponent.getFields().get("birthDay")), new Pair("gender", iDMComponent.getFields().get("gender")), new Pair("phoneNum", iDMComponent.getFields().get("phoneNum")), new Pair("selectPrefixId", iDMComponent.getFields().get("selectPrefixId")), new Pair("phoneCountryCode", iDMComponent.getFields().get("phoneCountryCode")), new Pair("email", iDMComponent.getFields().get("email")), new Pair("ssNum", iDMComponent.getFields().get("ssNum"))}))}));
    }

    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372567790")) {
            iSurgeon.surgeon$dispatch("1372567790", new Object[]{this});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-838531984") ? (C0250e0) iSurgeon2.surgeon$dispatch("-838531984", new Object[]{this}) : this.f11859d).j(new com.alibaba.arch.lifecycle.b<>("collapse"));
        }
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        String str;
        com.alibaba.global.payment.sdk.model.d dVarA;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "196699310")) {
            return (Map) iSurgeon.surgeon$dispatch("196699310", new Object[]{this});
        }
        com.alibaba.global.payment.sdk.model.b bVarN0 = N0();
        if (bVarN0 == null || (mapB = bVarN0.b()) == null || (str = mapB.get("methodCode")) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        com.alibaba.global.payment.sdk.model.b bVarN1 = N0();
        if (bVarN1 == null || (dVarA = bVarN1.a()) == null) {
            return null;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getData().getKey());
        return dVarA.b(sbA.toString());
    }

    @NotNull
    public final C0250e0<Boolean> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "297617112") ? (C0250e0) iSurgeon.surgeon$dispatch("297617112", new Object[]{this}) : this.f11866k;
    }

    @NotNull
    public final C0250e0<Boolean> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "158612561") ? (C0250e0) iSurgeon.surgeon$dispatch("158612561", new Object[]{this}) : this.f11870o;
    }

    @NotNull
    public final C0250e0<Boolean> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "127692338") ? (C0250e0) iSurgeon.surgeon$dispatch("127692338", new Object[]{this}) : this.f11864i;
    }

    @NotNull
    public final C0250e0<Boolean> c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2125063916") ? (C0250e0) iSurgeon.surgeon$dispatch("-2125063916", new Object[]{this}) : this.f11867l;
    }

    @NotNull
    public final androidx.p002lifecycle.d0<Triple<KlarnaPayFieldData, KlarnaLocalData, KlarnaRegexModel>> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-171982346") ? (androidx.p002lifecycle.d0) iSurgeon.surgeon$dispatch("-171982346", new Object[]{this}) : this.f11874s;
    }

    @NotNull
    public final C0250e0<Boolean> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-805740") ? (C0250e0) iSurgeon.surgeon$dispatch("-805740", new Object[]{this}) : this.f11865j;
    }

    @NotNull
    public final C0250e0<Boolean> f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1378708298") ? (C0250e0) iSurgeon.surgeon$dispatch("-1378708298", new Object[]{this}) : this.f11868m;
    }

    @NotNull
    public final C0250e0<Boolean> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "446578732") ? (C0250e0) iSurgeon.surgeon$dispatch("446578732", new Object[]{this}) : this.f11869n;
    }

    public final void h1() {
        Object obj;
        IDMComponent iDMComponent = this.f11858c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386841611")) {
            iSurgeon.surgeon$dispatch("-386841611", new Object[]{this});
            return;
        }
        try {
            obj = Result.constructor-impl((KlarnaPayFieldData) JSON.parseObject(iDMComponent.getFields().toString(), KlarnaPayFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        if (Result.isSuccess-impl(obj)) {
            this.f11871p = new KlarnaRegexModel(com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "firstName"), com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "lastName"), com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "birthDay"), com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "gender"), RegexItemData.convertTo(com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "phoneNum")), com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "ssNum"), com.alibaba.global.payment.sdk.util.t.d(iDMComponent, "email"));
            this.f11862g.j((KlarnaPayFieldData) obj);
        }
    }

    public final void i1(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545593228")) {
            iSurgeon.surgeon$dispatch("545593228", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f11873r = i10;
        }
    }

    public final void j1(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1108833734")) {
            iSurgeon.surgeon$dispatch("1108833734", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        C0250e0<com.alibaba.arch.lifecycle.b<Map<String, Object>>> c0250e0 = InstrumentAPI.support(iSurgeon2, "-774326662") ? (C0250e0) iSurgeon2.surgeon$dispatch("-774326662", new Object[]{this}) : this.f11861f;
        if (c0250e0 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("isKlarnaUserTermsChecked", Boolean.valueOf(z10));
            c0250e0.j(new com.alibaba.arch.lifecycle.b<>(linkedHashMap));
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.n
    public final C0250e0 m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "400931652") ? (C0250e0) iSurgeon.surgeon$dispatch("400931652", new Object[]{this}) : this.f11860e;
    }

    public final void m1(@NotNull KlarnaLocalData klarnaLocalData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743605107")) {
            iSurgeon.surgeon$dispatch("-743605107", new Object[]{this, klarnaLocalData});
        } else {
            kotlin.jvm.internal.i.f(klarnaLocalData, "klarnaLocalData");
            this.f11875t = klarnaLocalData;
        }
    }

    @Override // hk.i
    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945534921")) {
            iSurgeon.surgeon$dispatch("945534921", new Object[]{this});
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339801090")) {
            iSurgeon.surgeon$dispatch("339801090", new Object[]{this});
        } else {
            super/*com.aliexpress.anc.core.container.vm.n*/.onCleared();
            this.f11863h.m(this.f11875t);
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.d
    public final LiveData r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-838531984") ? (C0250e0) iSurgeon.surgeon$dispatch("-838531984", new Object[]{this}) : this.f11859d;
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62108449")) {
            iSurgeon.surgeon$dispatch("-62108449", new Object[]{this});
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.f
    public final LiveData z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-774326662") ? (C0250e0) iSurgeon.surgeon$dispatch("-774326662", new Object[]{this}) : this.f11861f;
    }
}
