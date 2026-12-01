package androidx.coroutines;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b extends androidx.coroutines.a {

    public class a extends j.a {
        public a() {
        }

        @Override // androidx.databinding.j.a
        public final void b(int i10, j jVar) {
            b.this.notifyChange();
        }
    }

    public b() {
    }

    public b(j... jVarArr) {
        if (jVarArr == null || jVarArr.length == 0) {
            return;
        }
        a aVar = new a();
        for (j jVar : jVarArr) {
            jVar.addOnPropertyChangedCallback(aVar);
        }
    }
}
