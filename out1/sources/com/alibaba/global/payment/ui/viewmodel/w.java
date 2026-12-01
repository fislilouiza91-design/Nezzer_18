package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.CreditCardUserInputData;
import com.alibaba.global.payment.ui.pojo.VerifyCardFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nPaymentIntelligentRepayCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentIntelligentRepayCardViewModel.kt\ncom/alibaba/global/payment/ui/viewmodel/PaymentIntelligentRepayCardViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class w extends PaymentVerifyCardViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final IDMComponent f11853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Map<String, Object> f11854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final String f11855l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull IDMComponent iDMComponent) {
        super(iDMComponent, "native$intelligentRepayCard");
        kotlin.jvm.internal.i.f(iDMComponent, "component");
        this.f11853j = iDMComponent;
        JSONObject fields = getData().getFields();
        String string = fields != null ? fields.getString("intelligentRetryCacheKey") : null;
        this.f11855l = string;
        VerifyCardFieldData verifyCardFieldDataG1 = g1();
        if (verifyCardFieldDataG1 != null) {
            verifyCardFieldDataG1.isAgh = true;
        }
        Map<String, Object> mapA = string != null ? com.alibaba.global.payment.sdk.util.o.f11170a.a(string) : null;
        this.f11854k = mapA;
        if (mapA == null) {
            i1();
        }
    }

    @Override // com.alibaba.global.payment.ui.viewmodel.PaymentVerifyCardViewModel
    @NotNull
    public final Map<String, Object> c1(@NotNull CreditCardUserInputData creditCardUserInputData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142971174")) {
            return (Map) iSurgeon.surgeon$dispatch("-1142971174", new Object[]{this, creditCardUserInputData});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = this.f11854k;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str = creditCardUserInputData.expiryMonth;
        if (str != null) {
            linkedHashMap.put("expiryMonth", str);
        }
        String str2 = creditCardUserInputData.expiryYear;
        if (str2 != null) {
            linkedHashMap.put("expiryYear", str2);
        }
        String str3 = creditCardUserInputData.cvv2;
        if (str3 != null) {
            linkedHashMap.put("securityCode", str3);
        }
        String str4 = creditCardUserInputData.cpf;
        if (str4 != null) {
            String jSONString = JSON.toJSONString(kotlin.collections.h0.b(new Pair("cardTIN", str4)));
            kotlin.jvm.internal.i.e(jSONString, "toJSONString(mapOf(\"cardTIN\" to this))");
            linkedHashMap.put("paymentMethodDetailMetadata", jSONString);
        }
        String str5 = this.f11855l;
        if (str5 != null) {
            com.alibaba.global.payment.sdk.util.o.f11170a.b(str5, linkedHashMap);
        }
        return linkedHashMap;
    }
}
