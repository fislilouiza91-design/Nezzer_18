package com.aliexpress.anc.core.container;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/anc/core/container/ANCLifeDelegate;", "Landroidx/lifecycle/x;", "Landroidx/lifecycle/w;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/l;", "onAny", "(Landroidx/lifecycle/x;Landroidx/lifecycle/Lifecycle$Event;)V", "onResume", "()V", "onPause", "onStop", "onDestroy", "a", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ANCLifeDelegate implements x, w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final ViewGroup a;

    @NotNull
    public final z b;

    public interface a {
        void onDestroy();

        void onPause();

        void onResume();

        void onStop();
    }

    public ANCLifeDelegate() {
        this(null);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1403908462")) {
            iSurgeon.surgeon$dispatch("-1403908462", new Object[]{this});
        } else {
            this.b.h(Lifecycle.State.INITIALIZED);
        }
    }

    @NotNull
    public final Lifecycle getLifecycle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5751944") ? (Lifecycle) iSurgeon.surgeon$dispatch("-5751944", new Object[]{this}) : this.b;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public final void onAny(@NotNull x source, @NotNull Lifecycle.Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745677676")) {
            iSurgeon.surgeon$dispatch("1745677676", new Object[]{this, source, event});
            return;
        }
        kotlin.jvm.internal.i.f(source, "source");
        kotlin.jvm.internal.i.f(event, "event");
        this.b.f(event);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, com.aliexpress.anc.core.container.ANCLifeDelegate$a] */
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744519789")) {
            iSurgeon.surgeon$dispatch("1744519789", new Object[]{this});
            return;
        }
        ?? r0 = this.a;
        if (r0 == 0) {
            return;
        }
        r0.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, com.aliexpress.anc.core.container.ANCLifeDelegate$a] */
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345441649")) {
            iSurgeon.surgeon$dispatch("1345441649", new Object[]{this});
            return;
        }
        ?? r0 = this.a;
        if (r0 == 0) {
            return;
        }
        r0.onPause();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, com.aliexpress.anc.core.container.ANCLifeDelegate$a] */
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406804662")) {
            iSurgeon.surgeon$dispatch("406804662", new Object[]{this});
            return;
        }
        ?? r0 = this.a;
        if (r0 == 0) {
            return;
        }
        r0.onResume();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup, com.aliexpress.anc.core.container.ANCLifeDelegate$a] */
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773695423")) {
            iSurgeon.surgeon$dispatch("-773695423", new Object[]{this});
            return;
        }
        ?? r0 = this.a;
        if (r0 == 0) {
            return;
        }
        r0.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ANCLifeDelegate(@Nullable a aVar) {
        this.a = (ViewGroup) aVar;
        this.b = new z(this);
    }
}
