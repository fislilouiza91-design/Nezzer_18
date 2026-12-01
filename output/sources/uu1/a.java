package uu1;

import io.reactivex.annotations.SchedulerSupport;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements c {
    @Override // uu1.c
    @SchedulerSupport("none")
    public final void a(b bVar) {
        io.reactivex.internal.functions.a.b(bVar, "observer is null");
        try {
            b(bVar);
        } catch (NullPointerException e12) {
            throw e12;
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.a(th2);
            bv1.a.b(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void b(b bVar);
}
