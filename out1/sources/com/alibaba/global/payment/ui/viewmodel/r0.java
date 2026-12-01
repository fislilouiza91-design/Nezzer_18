package com.alibaba.global.payment.ui.viewmodel;

import aa0.z0;
import android.text.TextUtils;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.ui.viewholder2.PaymentTextInputViewHolder;
import com.alibaba.global.payment.ui.widgets.TextInputWithPrefixSelectLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentTextInputViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentTextInputViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentTextInputViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,170:1\n1#2:171\n1855#3,2:172\n288#3,2:174\n*S KotlinDebug\n*F\n+ 1 PaymentTextInputViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentTextInputViewModel\n*L\n148#1:172,2\n158#1:174,2\n*E\n"})
public final class r0 extends hk.c implements hk.i, com.alibaba.global.payment.sdk.viewmodel.n, com.alibaba.global.payment.sdk.viewmodel.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final TextInputFieldData f11816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<String> f11817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<String> f11818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<a> f11819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public PaymentTextInputViewHolder f11820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C0250e0<com.alibaba.arch.lifecycle.b<String>> f11822j;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f11823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f11824b;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1623631617") ? (String) iSurgeon.surgeon$dispatch("-1623631617", new Object[]{this}) : this.f11824b;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1144590612") ? (String) iSurgeon.surgeon$dispatch("1144590612", new Object[]{this}) : this.f11823a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2092216928")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2092216928", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.f11823a, aVar.f11823a) && kotlin.jvm.internal.i.a(this.f11824b, aVar.f11824b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "174489943")) {
                return ((Integer) iSurgeon.surgeon$dispatch("174489943", new Object[]{this})).intValue();
            }
            String str = this.f11823a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f11824b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "677460877")) {
                return (String) iSurgeon.surgeon$dispatch("677460877", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("CacheData(selectPrefixId=");
            sb2.append(this.f11823a);
            sb2.append(", inputData=");
            return z0.b(sb2, this.f11824b, ')');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$txtInput");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11815c = iDMComponent;
        try {
            obj = Result.constructor-impl((TextInputFieldData) JSON.parseObject(iDMComponent.getFields().toString(), TextInputFieldData.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11816d = (TextInputFieldData) (Result.isFailure-impl(obj) ? null : obj);
        this.f11817e = new com.alibaba.global.payment.sdk.model.a<>("selectPrefixId", this);
        this.f11818f = new com.alibaba.global.payment.sdk.model.a<>("inputData", this);
        this.f11819g = new com.alibaba.global.payment.sdk.model.a<>("textInputLocalCachedData", this);
        this.f11821i = new C0250e0<>();
        this.f11822j = new C0250e0<>();
    }

    @Override // hk.i
    @NotNull
    public final String D() {
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951313807")) {
            return (String) iSurgeon.surgeon$dispatch("1951313807", new Object[]{this});
        }
        PaymentTextInputViewHolder paymentTextInputViewHolder = this.f11820h;
        String inputTextDisplayString = null;
        String selectedPrefixValue = (paymentTextInputViewHolder == null || (textInputWithPrefixSelectLayoutX2 = paymentTextInputViewHolder.X()) == null) ? null : textInputWithPrefixSelectLayoutX2.getSelectedPrefixValue();
        PaymentTextInputViewHolder paymentTextInputViewHolder2 = this.f11820h;
        if (paymentTextInputViewHolder2 != null && (textInputWithPrefixSelectLayoutX = paymentTextInputViewHolder2.X()) != null) {
            inputTextDisplayString = textInputWithPrefixSelectLayoutX.getInputTextDisplayString();
        }
        if (selectedPrefixValue != null) {
            return selectedPrefixValue;
        }
        String strC = android.taobao.windvane.embed.a.c(CodeInputView.EMPTY_TEXT, inputTextDisplayString);
        return strC == null ? CodeInputView.EMPTY_TEXT : strC;
    }

    @Override // hk.c
    public final boolean T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-786867276")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-786867276", new Object[]{this})).booleanValue();
        }
        if (TextUtils.isEmpty(this.f11818f.d())) {
            return super.T0();
        }
        return true;
    }

    @Override // hk.c
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX;
        boolean zCheckValid = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330373110")) {
            iSurgeon.surgeon$dispatch("1330373110", new Object[]{this, pVar});
            return;
        }
        PaymentTextInputViewHolder paymentTextInputViewHolder = this.f11820h;
        if ((paymentTextInputViewHolder != null ? paymentTextInputViewHolder.X() : null) != null) {
            PaymentTextInputViewHolder paymentTextInputViewHolder2 = this.f11820h;
            zCheckValid = (paymentTextInputViewHolder2 == null || (textInputWithPrefixSelectLayoutX = paymentTextInputViewHolder2.X()) == null) ? false : textInputWithPrefixSelectLayoutX.checkValid();
        }
        pVar.invoke(Boolean.valueOf(zCheckValid), (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0130  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    @Override // hk.c
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        char c10;
        char c11;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX2;
        TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayoutX3;
        String strA1;
        String strD;
        String str;
        String strA2;
        String str2;
        String strD2;
        ISurgeon iSurgeon;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2133927604")) {
            iSurgeon2.surgeon$dispatch("2133927604", new Object[]{this, pVar});
            return;
        }
        IDMComponent iDMComponent = this.f11815c;
        iDMComponent.record();
        com.alibaba.global.payment.sdk.model.a<String> aVar = this.f11817e;
        if (!TextUtils.isEmpty(aVar.d())) {
            iDMComponent.writeFields("selectPrefixId", aVar.d());
        }
        com.alibaba.global.payment.sdk.model.a<String> aVar2 = this.f11818f;
        String strD3 = aVar2.d();
        String str3 = CodeInputView.EMPTY_TEXT;
        if (strD3 == null) {
            strD3 = CodeInputView.EMPTY_TEXT;
        }
        iDMComponent.writeFields("value", strD3);
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "295965790");
        TextInputFieldData textInputFieldData = this.f11816d;
        if (!zSupport) {
            PaymentTextInputViewHolder paymentTextInputViewHolder = this.f11820h;
            String inputTextString = (paymentTextInputViewHolder == null || (textInputWithPrefixSelectLayoutX3 = paymentTextInputViewHolder.X()) == null) ? null : textInputWithPrefixSelectLayoutX3.getInputTextString();
            if (inputTextString == null) {
                inputTextString = CodeInputView.EMPTY_TEXT;
            }
            PaymentTextInputViewHolder paymentTextInputViewHolder2 = this.f11820h;
            String inputTextDisplayString = (paymentTextInputViewHolder2 == null || (textInputWithPrefixSelectLayoutX2 = paymentTextInputViewHolder2.X()) == null) ? null : textInputWithPrefixSelectLayoutX2.getInputTextDisplayString();
            if (inputTextDisplayString == null) {
                inputTextDisplayString = CodeInputView.EMPTY_TEXT;
            }
            PaymentTextInputViewHolder paymentTextInputViewHolder3 = this.f11820h;
            int inputTextInputType = (paymentTextInputViewHolder3 == null || (textInputWithPrefixSelectLayoutX = paymentTextInputViewHolder3.X()) == null) ? 0 : textInputWithPrefixSelectLayoutX.getInputTextInputType();
            c10 = 2;
            if (textInputFieldData != null) {
                c11 = 0;
                if (TextInputWithPrefixSelectLayout.NUM_KEY_INPUT_TYPE.equals(textInputFieldData.keyboardType) && !TextUtils.isEmpty(inputTextString) && !TextUtils.isDigitsOnly(inputTextString)) {
                    HashMap mapA = android.taobao.windvane.jsbridge.c.a("inputString", inputTextString, "displayString", inputTextDisplayString);
                    mapA.put("inputType", String.valueOf(inputTextInputType));
                    String jSONString = JSON.toJSONString(textInputFieldData);
                    kotlin.jvm.internal.i.e(jSONString, "toJSONString(textInputFieldData)");
                    mapA.put("fieldData", jSONString);
                    mapA.put("class", "AePayTextInputViewHolder");
                    com.alibaba.global.payment.sdk.util.p.e("AePayEditTextNumTypeError", mapA);
                }
            }
            Boolean bool = Boolean.TRUE;
            Pair pair = new Pair("showEdit", bool);
            strA1 = a1();
            if (strA1 == null) {
                strA1 = CodeInputView.EMPTY_TEXT;
            }
            strD = aVar2.d();
            if (strD == null) {
                strD = CodeInputView.EMPTY_TEXT;
            }
            Pair pair2 = new Pair("foldTitle", strA1.concat(strD));
            Pair pair3 = new Pair("selectPrefixId", aVar.d());
            if (textInputFieldData != null) {
                str = textInputFieldData.prefixCommitKey;
            } else {
                str = null;
            }
            if (str == null) {
                str = "selectPrefixValue";
            }
            strA2 = a1();
            if (strA2 == null) {
                strA2 = CodeInputView.EMPTY_TEXT;
            }
            Pair pair4 = new Pair(str, strA2);
            if (textInputFieldData != null) {
                str2 = textInputFieldData.commitKey;
            } else {
                str2 = null;
            }
            String str4 = str2 != null ? str2 : "value";
            strD2 = aVar2.d();
            if (strD2 != null) {
                str3 = strD2;
            }
            Pair pair5 = new Pair(str4, str3);
            Pair[] pairArr = new Pair[3];
            pairArr[c11] = pair3;
            pairArr[1] = pair4;
            pairArr[c10] = pair5;
            Pair pair6 = new Pair("collectParams", kotlin.collections.i0.i(pairArr));
            Pair[] pairArr2 = new Pair[3];
            pairArr2[c11] = pair;
            pairArr2[1] = pair2;
            pairArr2[c10] = pair6;
            Map mapI = kotlin.collections.i0.i(pairArr2);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1669838153")) {
                Object[] objArr = new Object[1];
                objArr[c11] = this;
                iSurgeon.surgeon$dispatch("-1669838153", objArr);
            } else {
                String strD4 = aVar.d();
                String strD5 = aVar2.d();
                a aVar3 = new a();
                aVar3.f11823a = strD4;
                aVar3.f11824b = strD5;
                this.f11819g.m(aVar3);
            }
            pVar.invoke(bool, mapI);
        }
        iSurgeon3.surgeon$dispatch("295965790", new Object[]{this});
        c10 = 2;
        c11 = 0;
        Boolean bool2 = Boolean.TRUE;
        Pair pair7 = new Pair("showEdit", bool2);
        strA1 = a1();
        if (strA1 == null) {
            strA1 = CodeInputView.EMPTY_TEXT;
        }
        strD = aVar2.d();
        if (strD == null) {
            strD = CodeInputView.EMPTY_TEXT;
        }
        Pair pair8 = new Pair("foldTitle", strA1.concat(strD));
        Pair pair9 = new Pair("selectPrefixId", aVar.d());
        if (textInputFieldData != null) {
            str = textInputFieldData.prefixCommitKey;
        } else {
            str = null;
        }
        if (str == null) {
            str = "selectPrefixValue";
        }
        strA2 = a1();
        if (strA2 == null) {
            strA2 = CodeInputView.EMPTY_TEXT;
        }
        Pair pair10 = new Pair(str, strA2);
        if (textInputFieldData != null) {
            str2 = textInputFieldData.commitKey;
        } else {
            str2 = null;
        }
        if (str2 != null) {
        }
        strD2 = aVar2.d();
        if (strD2 != null) {
            str3 = strD2;
        }
        Pair pair11 = new Pair(str4, str3);
        Pair[] pairArr3 = new Pair[3];
        pairArr3[c11] = pair9;
        pairArr3[1] = pair10;
        pairArr3[c10] = pair11;
        Pair pair12 = new Pair("collectParams", kotlin.collections.i0.i(pairArr3));
        Pair[] pairArr4 = new Pair[3];
        pairArr4[c11] = pair7;
        pairArr4[1] = pair8;
        pairArr4[c10] = pair12;
        Map mapI2 = kotlin.collections.i0.i(pairArr4);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669838153")) {
            Object[] objArr2 = new Object[1];
            objArr2[c11] = this;
            iSurgeon.surgeon$dispatch("-1669838153", objArr2);
        } else {
            String strD6 = aVar.d();
            String strD7 = aVar2.d();
            a aVar4 = new a();
            aVar4.f11823a = strD6;
            aVar4.f11824b = strD7;
            this.f11819g.m(aVar4);
        }
        pVar.invoke(bool2, mapI2);
    }

    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797475366")) {
            iSurgeon.surgeon$dispatch("-797475366", new Object[]{this});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "-6560764") ? (C0250e0) iSurgeon2.surgeon$dispatch("-6560764", new Object[]{this}) : this.f11822j).j(new com.alibaba.arch.lifecycle.b<>("collapse"));
        }
    }

    @NotNull
    public final com.alibaba.global.payment.sdk.model.a<String> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1435940381") ? (com.alibaba.global.payment.sdk.model.a) iSurgeon.surgeon$dispatch("1435940381", new Object[]{this}) : this.f11818f;
    }

    @Override // hk.i
    @Nullable
    public final Map<String, Object> Z() {
        String str;
        com.alibaba.global.payment.sdk.model.d dVarA;
        Map<String, String> mapB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628472166")) {
            return (Map) iSurgeon.surgeon$dispatch("-628472166", new Object[]{this});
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
    public final com.alibaba.global.payment.sdk.model.a<String> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1322965592") ? (com.alibaba.global.payment.sdk.model.a) iSurgeon.surgeon$dispatch("1322965592", new Object[]{this}) : this.f11817e;
    }

    public final String a1() {
        List<TextInputFieldData.PrefixItemData> list;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-953558010")) {
            return (String) iSurgeon.surgeon$dispatch("-953558010", new Object[]{this});
        }
        TextInputFieldData textInputFieldData = this.f11816d;
        if (textInputFieldData == null || (list = textInputFieldData.prefixList) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.i.a(this.f11817e.d(), ((TextInputFieldData.PrefixItemData) next).id));
        TextInputFieldData.PrefixItemData prefixItemData = (TextInputFieldData.PrefixItemData) next;
        if (prefixItemData != null) {
            return prefixItemData.value;
        }
        return null;
    }

    @Nullable
    public final TextInputFieldData b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1010360534") ? (TextInputFieldData) iSurgeon.surgeon$dispatch("1010360534", new Object[]{this}) : this.f11816d;
    }

    public final void c1(@NotNull PaymentTextInputViewHolder paymentTextInputViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531983861")) {
            iSurgeon.surgeon$dispatch("1531983861", new Object[]{this, paymentTextInputViewHolder});
        } else {
            this.f11820h = paymentTextInputViewHolder;
        }
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.n
    public final C0250e0 m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1803448112") ? (C0250e0) iSurgeon.surgeon$dispatch("1803448112", new Object[]{this}) : this.f11821i;
    }

    @Override // hk.i
    public final void o() {
        String strD;
        List<TextInputFieldData.PrefixItemData> list;
        a aVarD;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276855203")) {
            iSurgeon.surgeon$dispatch("-1276855203", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.sdk.model.a<String> aVar = this.f11817e;
        String strD2 = aVar.d();
        com.alibaba.global.payment.sdk.model.a<String> aVar2 = this.f11818f;
        if (strD2 == null && aVar2.d() == null && (aVarD = this.f11819g.d()) != null) {
            String strB = aVarD.b();
            if (strB != null) {
                aVar.m(strB);
            }
            String strA = aVarD.a();
            if (strA != null) {
                aVar2.m(strA);
            }
        }
        boolean zIsEmpty = TextUtils.isEmpty(aVar.d());
        TextInputFieldData textInputFieldData = this.f11816d;
        if (!zIsEmpty) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "801587076")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("801587076", new Object[]{this})).booleanValue();
            } else {
                String strD3 = aVar.d();
                if (strD3 != null && (!kotlin.text.w.E(strD3)) && textInputFieldData != null && (list = textInputFieldData.prefixList) != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.i.a(aVar.d(), ((TextInputFieldData.PrefixItemData) it.next()).id)) {
                            zBooleanValue = true;
                            break;
                        }
                    }
                }
            }
            if (zBooleanValue && textInputFieldData != null) {
                textInputFieldData.selectPrefixId = aVar.d();
            }
        }
        if (TextUtils.isEmpty(aVar2.d()) || (strD = aVar2.d()) == null || textInputFieldData == null) {
            return;
        }
        textInputFieldData.value = strD;
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.d
    public final LiveData r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-6560764") ? (C0250e0) iSurgeon.surgeon$dispatch("-6560764", new Object[]{this}) : this.f11822j;
    }

    @Override // hk.i
    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-133798453")) {
            iSurgeon.surgeon$dispatch("-133798453", new Object[]{this});
        } else {
            this.f11817e.j(null);
            this.f11818f.j(null);
        }
    }
}
