package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.model.UltronParser;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v0 extends com.alibaba.global.payment.sdk.front.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public static final b f11849t = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final a f11850u = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final List<RadioItem> f11851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final Boolean f11852s;

    public static final class a implements UltronParser.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.alibaba.global.payment.sdk.floorcontainer.UltronParser.b
        @Nullable
        public final hk.a b(@NotNull IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "476636329")) {
                return (hk.a) iSurgeon.surgeon$dispatch("476636329", new Object[]{this, iDMComponent});
            }
            kotlin.jvm.internal.i.f(iDMComponent, "component");
            if (com.alibaba.global.payment.sdk.util.t.c(iDMComponent, "native$inlineRecommendMethodList")) {
                return new v0(iDMComponent);
            }
            return null;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UltronParser.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1555146012") ? (UltronParser.b) iSurgeon.surgeon$dispatch("-1555146012", new Object[]{this}) : v0.f11850u;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(@NotNull IDMComponent iDMComponent) {
        Object obj;
        super(iDMComponent, "native$inlineRecommendMethodList");
        kotlin.jvm.internal.i.f(iDMComponent, "componet");
        JSONObject fields = c1().getFields();
        if (fields != null) {
            fields.getString("selectedId");
        }
        try {
            JSONObject fields2 = c1().getFields();
            obj = Result.constructor-impl(JSON.parseArray(fields2 != null ? fields2.getString("radioItemList") : null, RadioItem.class));
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        this.f11851r = (List) (Result.isFailure-impl(obj) ? null : obj);
        JSONObject fields3 = c1().getFields();
        this.f11852s = fields3 != null ? fields3.getBoolean("showMoreMethods") : null;
    }

    @Nullable
    public final List<RadioItem> u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "257699986") ? (List) iSurgeon.surgeon$dispatch("257699986", new Object[]{this}) : this.f11851r;
    }

    @Nullable
    public final Boolean v1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-836495138") ? (Boolean) iSurgeon.surgeon$dispatch("-836495138", new Object[]{this}) : this.f11852s;
    }
}
