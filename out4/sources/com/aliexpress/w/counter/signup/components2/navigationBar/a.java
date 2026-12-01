package com.aliexpress.w.counter.signup.components2.navigationBar;

import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;
import zd1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends zd1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public NavToolbarData d;

    /* JADX INFO: renamed from: com.aliexpress.w.counter.signup.components2.navigationBar.a$a, reason: collision with other inner class name */
    public static final class C0011a extends b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zd1.b
        public final zd1.a c(IDMComponent iDMComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1289653297")) {
                return (a) iSurgeon.surgeon$dispatch("1289653297", new Object[]{this, iDMComponent});
            }
            i.f(iDMComponent, "component");
            try {
                obj = Result.constructor-impl((NavToolbarData) JSON.parseObject(iDMComponent.getFields().toString(), NavToolbarData.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            a aVar = new a(iDMComponent);
            aVar.d = (NavToolbarData) obj;
            return aVar;
        }
    }

    @Nullable
    public final NavToolbarData T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1146133981") ? (NavToolbarData) iSurgeon.surgeon$dispatch("-1146133981", new Object[]{this}) : this.d;
    }
}
