package com.aliexpress.android.order.repo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/order/repo/a;", "result", "Lkotlin/l;", "invoke", "(Lcom/aliexpress/android/order/repo/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class OrderRepositoryImpl$fetchNextPage$2$callback$1 extends Lambda implements kv1.l<a, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ kotlinx.coroutines.i<x70.i<? extends JSONObject>> $cont;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OrderRepositoryImpl$fetchNextPage$2$callback$1(kotlinx.coroutines.i<? super x70.i<? extends JSONObject>> iVar) {
        super(1);
        this.$cont = iVar;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return kotlin.l.a;
    }

    public final void invoke(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163294120")) {
            iSurgeon.surgeon$dispatch("-163294120", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "result");
        if (this.$cont.isActive()) {
            if (aVar.b() && (aVar.a() instanceof JSONObject)) {
                Object objA = aVar.a();
                kotlin.jvm.internal.i.d(objA, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                this.$cont.resumeWith(Result.constructor-impl(new x70.i.b((JSONObject) objA)));
            } else {
                kotlinx.coroutines.i<x70.i<? extends JSONObject>> iVar = this.$cont;
                Object objA2 = aVar.a();
                Exception exc = objA2 instanceof Exception ? (Exception) objA2 : null;
                if (exc == null) {
                    exc = new Exception(InitSecurityBridge.BLANK_STRING);
                }
                iVar.resumeWith(Result.constructor-impl(new x70.i.a(exc)));
            }
        }
    }
}
