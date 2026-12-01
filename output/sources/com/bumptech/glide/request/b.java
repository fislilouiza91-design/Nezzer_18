package com.bumptech.glide.request;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements RequestCoordinator, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f41882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f41883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d f41884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile d f41885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f41886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("requestLock")
    public RequestCoordinator.RequestState f41887f;

    public b(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f41886e = requestState;
        this.f41887f = requestState;
        this.f41882a = obj;
        this.f41883b = requestCoordinator;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.d
    public final boolean a() {
        boolean z12;
        synchronized (this.f41882a) {
            try {
                z12 = this.f41884c.a() || this.f41885d.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final RequestCoordinator b() {
        RequestCoordinator requestCoordinatorB;
        synchronized (this.f41882a) {
            try {
                ?? r1 = this.f41883b;
                requestCoordinatorB = r1 != 0 ? r1.b() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return requestCoordinatorB;
    }

    @Override // com.bumptech.glide.request.d
    public final void begin() {
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = this.f41886e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f41886e = requestState2;
                    this.f41884c.begin();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean c() {
        boolean z12;
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = this.f41886e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.CLEARED;
                z12 = requestState == requestState2 && this.f41887f == requestState2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean d(d dVar) {
        boolean z12;
        boolean zEquals;
        RequestCoordinator.RequestState requestState;
        synchronized (this.f41882a) {
            ?? r1 = this.f41883b;
            z12 = false;
            if (r1 == 0 || r1.d(this)) {
                RequestCoordinator.RequestState requestState2 = this.f41886e;
                RequestCoordinator.RequestState requestState3 = RequestCoordinator.RequestState.FAILED;
                if (requestState2 != requestState3) {
                    zEquals = dVar.equals(this.f41884c);
                } else {
                    zEquals = dVar.equals(this.f41885d) && ((requestState = this.f41887f) == RequestCoordinator.RequestState.SUCCESS || requestState == requestState3);
                }
                if (zEquals) {
                    z12 = true;
                }
            }
        }
        return z12;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean e(d dVar) {
        boolean z12;
        synchronized (this.f41882a) {
            ?? r1 = this.f41883b;
            z12 = r1 == 0 || r1.e(this);
        }
        return z12;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean f() {
        boolean z12;
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = this.f41886e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.SUCCESS;
                z12 = requestState == requestState2 || this.f41887f == requestState2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void g(d dVar) {
        synchronized (this.f41882a) {
            try {
                if (dVar.equals(this.f41885d)) {
                    this.f41887f = RequestCoordinator.RequestState.FAILED;
                    ?? r6 = this.f41883b;
                    if (r6 != 0) {
                        r6.g(this);
                    }
                    return;
                }
                this.f41886e = RequestCoordinator.RequestState.FAILED;
                RequestCoordinator.RequestState requestState = this.f41887f;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState != requestState2) {
                    this.f41887f = requestState2;
                    this.f41885d.begin();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean h(d dVar) {
        if (dVar instanceof b) {
            b bVar = (b) dVar;
            if (this.f41884c.h(bVar.f41884c) && this.f41885d.h(bVar.f41885d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final void i(d dVar) {
        synchronized (this.f41882a) {
            try {
                if (dVar.equals(this.f41884c)) {
                    this.f41886e = RequestCoordinator.RequestState.SUCCESS;
                } else if (dVar.equals(this.f41885d)) {
                    this.f41887f = RequestCoordinator.RequestState.SUCCESS;
                }
                ?? r6 = this.f41883b;
                if (r6 != 0) {
                    r6.i(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean isRunning() {
        boolean z12;
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = this.f41886e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                z12 = requestState == requestState2 || this.f41887f == requestState2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    @Override // com.bumptech.glide.request.d
    public final void j() {
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
                this.f41886e = requestState;
                this.f41884c.j();
                if (this.f41887f != requestState) {
                    this.f41887f = requestState;
                    this.f41885d.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.RequestCoordinator
    public final boolean k(d dVar) {
        boolean z12;
        synchronized (this.f41882a) {
            ?? r1 = this.f41883b;
            z12 = (r1 == 0 || r1.k(this)) && dVar.equals(this.f41884c);
        }
        return z12;
    }

    @Override // com.bumptech.glide.request.d
    public final void pause() {
        synchronized (this.f41882a) {
            try {
                RequestCoordinator.RequestState requestState = this.f41886e;
                RequestCoordinator.RequestState requestState2 = RequestCoordinator.RequestState.RUNNING;
                if (requestState == requestState2) {
                    this.f41886e = RequestCoordinator.RequestState.PAUSED;
                    this.f41884c.pause();
                }
                if (this.f41887f == requestState2) {
                    this.f41887f = RequestCoordinator.RequestState.PAUSED;
                    this.f41885d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
