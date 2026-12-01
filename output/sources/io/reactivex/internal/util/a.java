package io.reactivex.internal.util;

import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f56433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f56434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56435c;

    /* JADX INFO: renamed from: io.reactivex.internal.util.a$a, reason: collision with other inner class name */
    public interface InterfaceC0645a<T> extends i<T> {
    }

    public a() {
        Object[] objArr = new Object[5];
        this.f56433a = objArr;
        this.f56434b = objArr;
    }

    public final void a(T t7) {
        int i12 = this.f56435c;
        if (i12 == 4) {
            Object[] objArr = new Object[5];
            this.f56434b[4] = objArr;
            this.f56434b = objArr;
            i12 = 0;
        }
        this.f56434b[i12] = t7;
        this.f56435c = i12 + 1;
    }

    public final void b(InterfaceC0645a<? super T> interfaceC0645a) {
        Object obj;
        for (Object[] objArr = this.f56433a; objArr != null; objArr = (Object[]) objArr[4]) {
            for (int i12 = 0; i12 < 4 && (obj = objArr[i12]) != null; i12++) {
                if (interfaceC0645a.test(obj)) {
                    return;
                }
            }
        }
    }
}
