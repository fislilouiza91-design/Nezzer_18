package com.alibaba.global.payment.sdk.compat;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004lifecycle.Lifecycle;
import androidx.p004lifecycle.v;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import java.util.ArrayDeque;
import java.util.Iterator;
import wj.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class OnBackPressedDispatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque<b> f13153a = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements v, wj.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f13154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.aliexpress.module.global.payment.b f13155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public wj.a f13156c;

        public LifecycleOnBackPressedCancellable(@NonNull Lifecycle lifecycle, com.aliexpress.module.global.payment.b bVar) {
            this.f13154a = lifecycle;
            this.f13155b = bVar;
            lifecycle.a(this);
        }

        @Override // wj.a
        public final void cancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1146079787")) {
                iSurgeon.surgeon$dispatch("-1146079787", new Object[]{this});
                return;
            }
            this.f13154a.c(this);
            wj.a aVar = this.f13156c;
            if (aVar != null) {
                aVar.cancel();
                this.f13156c = null;
            }
        }

        @Override // androidx.p004lifecycle.v
        public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1731555206")) {
                iSurgeon.surgeon$dispatch("-1731555206", new Object[]{this, xVar, event});
                return;
            }
            if (event == Lifecycle.Event.ON_START) {
                this.f13156c = OnBackPressedDispatcher.this.a(this.f13155b);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                wj.a aVar = this.f13156c;
                if (aVar != null) {
                    aVar.cancel();
                }
            }
        }
    }

    public class a implements wj.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f13158a;

        public a(b bVar) {
            this.f13158a = bVar;
        }

        @Override // wj.a
        public final void cancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-831266571")) {
                iSurgeon.surgeon$dispatch("-831266571", new Object[]{this});
                return;
            }
            synchronized (OnBackPressedDispatcher.this.f13153a) {
                OnBackPressedDispatcher.this.f13153a.remove(this.f13158a);
            }
        }
    }

    @NonNull
    public final wj.a a(@NonNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891732050")) {
            return (wj.a) iSurgeon.surgeon$dispatch("-891732050", new Object[]{this, bVar});
        }
        synchronized (this.f13153a) {
            this.f13153a.add(bVar);
        }
        return new a(bVar);
    }

    @NonNull
    public final void b(@NonNull AEPaymentBaseFragment2 aEPaymentBaseFragment2, @NonNull com.aliexpress.module.global.payment.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416045279")) {
            return;
        }
        Lifecycle lifecycle = aEPaymentBaseFragment2.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        new LifecycleOnBackPressedCancellable(lifecycle, bVar);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211352365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1211352365", new Object[]{this})).booleanValue();
        }
        synchronized (this.f13153a) {
            try {
                Iterator<b> itDescendingIterator = this.f13153a.descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    if (itDescendingIterator.next().a()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
