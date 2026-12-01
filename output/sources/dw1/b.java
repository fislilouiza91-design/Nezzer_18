package dw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f51650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h[] f51651b;

    public b(m1 m1Var, h[] hVarArr) {
        this.f51650a = m1Var;
        this.f51651b = hVarArr;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        h hVar;
        int iIntValue = ((Number) obj).intValue();
        m1 m1Var = this.f51650a;
        if (m1Var != null && (hVar = (h) m1Var.f51722a.get(Integer.valueOf(iIntValue))) != null) {
            return hVar;
        }
        if (iIntValue >= 0) {
            h[] hVarArr = this.f51651b;
            if (iIntValue < hVarArr.length) {
                return hVarArr[iIntValue];
            }
        }
        return h.f51687e;
    }
}
