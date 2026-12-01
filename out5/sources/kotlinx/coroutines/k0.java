package kotlinx.coroutines;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class k0<T> extends a<T> implements j0<T> {
    @Override // kotlinx.coroutines.j0
    public final T i() throws Throwable {
        Object objP = P();
        if (objP instanceof d1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objP instanceof t) {
            throw ((t) objP).a;
        }
        return (T) p1.a(objP);
    }
}
