package com.aliexpress.module.shippingaddress.form.component.event;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class KycResultEvent extends eg0.a<KycResultEvent> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f35934c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Result f35935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final JSONObject f35936b;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/event/KycResultEvent$Result;", "", "(Ljava/lang/String;I)V", "VERIFIED", "FAILED", "CANCELLED", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
    public enum Result {
        VERIFIED,
        FAILED,
        CANCELLED
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final KycResultEvent a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "401344237") ? (KycResultEvent) iSurgeon.surgeon$dispatch("401344237", new Object[]{this}) : new KycResultEvent(Result.CANCELLED, null);
        }

        @NotNull
        public final KycResultEvent b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1450174153") ? (KycResultEvent) iSurgeon.surgeon$dispatch("-1450174153", new Object[]{this}) : new KycResultEvent(Result.FAILED, null);
        }

        @NotNull
        public final KycResultEvent c(@NotNull JSONObject payload) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1403705204")) {
                return (KycResultEvent) iSurgeon.surgeon$dispatch("-1403705204", new Object[]{this, payload});
            }
            i.f(payload, "payload");
            return new KycResultEvent(Result.VERIFIED, payload);
        }
    }

    public KycResultEvent(Result result, JSONObject jSONObject) {
        super("kycResult");
        this.f35935a = result;
        this.f35936b = jSONObject;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "471306416") ? (JSONObject) iSurgeon.surgeon$dispatch("471306416", new Object[]{this}) : this.f35936b;
    }

    @NotNull
    public final Result b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768718354") ? (Result) iSurgeon.surgeon$dispatch("768718354", new Object[]{this}) : this.f35935a;
    }
}
