package dw1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements kv1.l {
    public final m1 a;
    public final h[] b;

    public b(m1 m1Var, h[] hVarArr) {
        this.a = m1Var;
        this.b = hVarArr;
    }

    @Override // kv1.l
    public final Object invoke(Object obj) {
        h hVar;
        int iIntValue = ((Number) obj).intValue();
        m1 m1Var = this.a;
        if (m1Var != null && (hVar = (h) m1Var.a.get(Integer.valueOf(iIntValue))) != null) {
            return hVar;
        }
        if (iIntValue >= 0) {
            h[] hVarArr = this.b;
            if (iIntValue < hVarArr.length) {
                return hVarArr[iIntValue];
            }
        }
        return h.e;
    }
}
