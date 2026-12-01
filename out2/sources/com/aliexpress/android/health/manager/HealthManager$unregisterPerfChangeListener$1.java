package com.aliexpress.android.health.manager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ljava/lang/ref/WeakReference;", "Lcom/aliexpress/android/health/manager/HealthManager$a;", "it", InitSecurityBridge.BLANK_STRING, "<anonymous>", "(Ljava/lang/ref/WeakReference;)Z"}, k = 3, mv = {1, 5, 1})
public final class HealthManager$unregisterPerfChangeListener$1 extends Lambda implements l<WeakReference<HealthManager.a>, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ HealthManager.a $listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthManager$unregisterPerfChangeListener$1(HealthManager.a aVar) {
        super(1);
        this.$listener = aVar;
    }

    @NotNull
    public final Boolean invoke(@NotNull WeakReference<HealthManager.a> weakReference) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334432573")) {
            return (Boolean) iSurgeon.surgeon$dispatch("1334432573", new Object[]{this, weakReference});
        }
        i.f(weakReference, "it");
        if (!i.a(weakReference.get(), this.$listener) && weakReference.get() != null) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
