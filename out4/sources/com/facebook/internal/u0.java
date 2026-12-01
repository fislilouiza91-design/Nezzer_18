package com.facebook.internal;

import com.facebook.FacebookException;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 {
    public final int a;

    @NotNull
    public final Executor b;

    @NotNull
    public final ReentrantLock c;

    @Nullable
    public b d;

    @Nullable
    public b e;
    public int f;

    public static final class a {
        public static final void a(boolean z) {
            if (!z) {
                throw new FacebookException("Validation failed");
            }
        }
    }

    public final class b {

        @NotNull
        public final Runnable a;

        @Nullable
        public b b;

        @Nullable
        public b c;
        public boolean d;
        public final /* synthetic */ u0 e;

        public b(@NotNull u0 u0Var, Runnable runnable) {
            kotlin.jvm.internal.i.f(u0Var, "this$0");
            this.e = u0Var;
            this.a = runnable;
        }

        @NotNull
        public final b a(@Nullable b bVar, boolean z) {
            a.a(this.b == null);
            a.a(this.c == null);
            if (bVar == null) {
                this.c = this;
                this.b = this;
                bVar = this;
            } else {
                this.b = bVar;
                b bVar2 = bVar.c;
                this.c = bVar2;
                if (bVar2 != null) {
                    bVar2.b = this;
                }
                b bVar3 = this.b;
                if (bVar3 != null) {
                    bVar3.c = bVar2 == null ? null : bVar2.b;
                }
            }
            return z ? this : bVar;
        }

        @Nullable
        public final b b(@Nullable b bVar) {
            a.a(this.b != null);
            a.a(this.c != null);
            if (bVar == this && (bVar = this.b) == this) {
                bVar = null;
            }
            b bVar2 = this.b;
            if (bVar2 != null) {
                bVar2.c = this.c;
            }
            b bVar3 = this.c;
            if (bVar3 != null) {
                bVar3.b = bVar2;
            }
            this.c = null;
            this.b = null;
            return bVar;
        }
    }

    public u0(int i) {
        Executor executorD = com.facebook.p.d();
        this.a = i;
        this.b = executorD;
        this.c = new ReentrantLock();
    }

    public final void a(b bVar) {
        b bVar2;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        if (bVar != null) {
            this.e = bVar.b(this.e);
            this.f--;
        }
        if (this.f < this.a) {
            bVar2 = this.d;
            if (bVar2 != null) {
                this.d = bVar2.b(bVar2);
                this.e = bVar2.a(this.e, false);
                this.f++;
                bVar2.d = true;
            }
        } else {
            bVar2 = null;
        }
        reentrantLock.unlock();
        if (bVar2 != null) {
            this.b.execute(new com.aliexpress.adc.adapter.prerender.r(bVar2, this, 1));
        }
    }
}
