package com.aliexpress.android.home.base.lawfulpermission.ru;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/ru/LifecycleAdapter;", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/w;", "<init>", "()V", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/l;", "onAny", "(Landroidx/lifecycle/x;Landroidx/lifecycle/Lifecycle$Event;)V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LifecycleAdapter implements x, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final z a = new z(this);

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32166534")) {
            iSurgeon.surgeon$dispatch("-32166534", new Object[]{this});
            return;
        }
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        z zVar = this.a;
        zVar.getClass();
        i.f(state, "state");
        zVar.e("markState");
        zVar.h(state);
    }

    @NotNull
    public final Lifecycle getLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1143023202") ? (Lifecycle) iSurgeon.surgeon$dispatch("-1143023202", new Object[]{this}) : this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public final void onAny(@NotNull x source, @NotNull Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1447292294")) {
            iSurgeon.surgeon$dispatch("1447292294", new Object[]{this, source, event});
            return;
        }
        i.f(source, "source");
        i.f(event, "event");
        this.a.f(event);
    }
}
