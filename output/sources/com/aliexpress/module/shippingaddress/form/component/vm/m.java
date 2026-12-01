package com.aliexpress.module.shippingaddress.form.component.vm;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m extends AddressBaseUltronFloorVM implements lt.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final String f36043q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final String f36044r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f36045s;

    public static final class a extends f01.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Map<String, Object> f36046d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Map<String, Object> dataContext) {
            super("addr_checkbox", 6);
            kotlin.jvm.internal.i.f(dataContext, "dataContext");
            this.f36046d = dataContext;
        }

        @Override // f01.a
        public final lt.d c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1509756795") ? (m) iSurgeon.surgeon$dispatch("-1509756795", new Object[]{this, iDMComponent}) : new m(iDMComponent, this.f36046d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull IDMComponent iDMComponent, @NotNull Map<String, Object> dataContext) {
        Boolean bool;
        Boolean bool2;
        super(iDMComponent);
        kotlin.jvm.internal.i.f(dataContext, "dataContext");
        this.f36045s = dataContext;
        this.f36043q = "";
        JSONObject fields = iDMComponent.getFields();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = (fields == null || (bool2 = fields.getBoolean("checked")) == null) ? false : bool2.booleanValue();
        Object obj = dataContext.get("user_agree");
        if (((Boolean) (obj instanceof Boolean ? obj : null)) == null) {
            dataContext.put("user_agree", Boolean.valueOf(zBooleanValue2));
        }
        JSONObject fields2 = Z0().getFields();
        if (fields2 != null && (bool = fields2.getBoolean("required")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        dataContext.put("require_user_agree", Boolean.valueOf(zBooleanValue));
        JSONObject fields3 = Z0().getFields();
        String string = fields3 != null ? fields3.getString("toast") : null;
        this.f36043q = string;
        dataContext.put("user_agree_toast", string);
        JSONObject fields4 = Z0().getFields();
        this.f36044r = fields4 != null ? fields4.getString("title") : null;
    }

    @Override // lt.a
    public final void V(@NotNull kv1.p<? super Boolean, Object, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "129757859")) {
            iSurgeon.surgeon$dispatch("129757859", new Object[]{this, pVar});
            return;
        }
        Object obj = this.f36045s.get("user_agree");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        pVar.mo0invoke(Boolean.valueOf(zBooleanValue), null);
        if (zBooleanValue) {
            return;
        }
        LinkedHashSet linkedHashSet = g01.p.f53300a;
        g01.p.f53301b.a(Z0().getFields(), null);
        ToastUtil.b(com.aidc.immortal.a.f8351a, 1, this.f36043q);
    }

    @Override // lt.a
    public final void X(@NotNull kv1.p<? super Boolean, ? super Map<String, ? extends Object>, kotlin.l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202341145")) {
            iSurgeon.surgeon$dispatch("-1202341145", new Object[]{this, pVar});
            return;
        }
        Object obj = this.f36045s.get("user_agree");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        pVar.mo0invoke(Boolean.valueOf(bool != null ? bool.booleanValue() : false), h0.b(new Pair("require_user_agree", "USER_NOT_AGREE")));
    }

    @Override // g01.j
    @NotNull
    public final String getCompAlertKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484176718") ? (String) iSurgeon.surgeon$dispatch("-484176718", new Object[]{this}) : "AEAddressFormV4Compliance";
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1158248082") ? (String) iSurgeon.surgeon$dispatch("-1158248082", new Object[]{this}) : this.f36044r;
    }

    @NotNull
    public final Map<String, Object> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "929150906") ? (Map) iSurgeon.surgeon$dispatch("929150906", new Object[]{this}) : this.f36045s;
    }
}
