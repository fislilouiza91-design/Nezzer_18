package com.aliexpress.w.counter.signup.components2.purchaseModeSelector;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.counter.signup.components.purchaseModeSelector.DTO4PurchaseSelector;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zd1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final DTO4PurchaseSelector d;

    /* JADX INFO: renamed from: com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a$a, reason: collision with other inner class name */
    public static final class C0012a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0012a() {
            super("purchase_mode_selector");
        }

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1260656689")) {
                return (a) iSurgeon.surgeon$dispatch("-1260656689", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((DTO4PurchaseSelector) JSON.toJavaObject(iDMComponent.getFields(), DTO4PurchaseSelector.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            return new a(iDMComponent, (DTO4PurchaseSelector) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent, @Nullable DTO4PurchaseSelector dTO4PurchaseSelector) {
        super(iDMComponent);
        i.f(iDMComponent, "component");
        this.d = dTO4PurchaseSelector;
    }

    @Nullable
    public final DTO4PurchaseSelector T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "964599642") ? (DTO4PurchaseSelector) iSurgeon.surgeon$dispatch("964599642", new Object[]{this}) : this.d;
    }
}
