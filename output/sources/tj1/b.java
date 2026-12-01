package tj1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f69354c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c f69355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f69356b;

    public static c a(c cVar) {
        if (cVar instanceof b) {
            return cVar;
        }
        b bVar = new b();
        bVar.f69356b = f69354c;
        bVar.f69355a = cVar;
        return bVar;
    }

    @Override // tj1.c
    public final Object zza() {
        Object objZza;
        Object obj = this.f69356b;
        Object obj2 = f69354c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f69356b;
                if (objZza == obj2) {
                    objZza = this.f69355a.zza();
                    Object obj3 = this.f69356b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f69356b = objZza;
                    this.f69355a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}
