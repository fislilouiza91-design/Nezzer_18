package ju1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements g {
    public final Context b;
    public WeakReference<d> c;
    public volatile int d = 0;
    public final int a = hashCode();

    public a(Context context) {
        this.b = context;
    }

    public abstract pu1.a a(@NonNull qu1.a aVar, e eVar);

    public abstract pu1.a b(@NonNull qu1.a aVar, e eVar, pu1.a aVar2);

    public abstract void c();

    public abstract void d(int i, Object obj);

    public final void e(@Nullable qu1.a aVar, pu1.a aVar2, int i) {
        int i2 = this.d;
        if (iu1.b.b(8)) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(" stop, session:");
            sb.append(aVar == null ? "null" : Integer.valueOf(aVar.hashCode()));
            sb.append(" oldState:");
            sb.append(i2);
            sb.append(" error:");
            sb.append(aVar2);
            sb.append(" reason:");
            sb.append(i);
            iu1.b.a(8, "AbstractUploaderAction", sb.toString(), null);
        }
        if (aVar != null) {
            c();
            aVar.b(null);
            aVar.a();
        }
        int i3 = 2;
        if (i == 2) {
            f(this.d == 2 ? 5 : 4);
            i3 = 4;
        } else {
            f(3);
            WeakReference<d> weakReference = this.c;
            d dVar = weakReference != null ? weakReference.get() : null;
            if (dVar != null) {
                dVar.b(this);
            }
            if (i == 0) {
                i3 = 1;
            }
        }
        d(i3, aVar2);
    }

    public final boolean f(int i) {
        if (this.d == i) {
            return false;
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "AbstractUploaderAction", this.a + " setState, oldState:" + this.d + " state:" + i, null);
        }
        this.d = i;
        return true;
    }

    public abstract boolean g(qu1.a aVar);

    /* JADX WARN: Code duplicated, block: B:19:0x0073  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00b6, please report this as an issue */
    public final void h(@NonNull qu1.a aVar) {
        pu1.a aVarA;
        int i = this.d == 0 ? 5 : 6;
        if (iu1.b.b(8)) {
            iu1.b.a(8, "AbstractUploaderAction", this.a + " onStart, state:" + this.d + " notifyType:" + i + " session:" + aVar.hashCode(), null);
        }
        int i2 = this.d;
        if (i2 == 0 || i2 == 1) {
            if (!f(1)) {
                c();
                aVar.b(null);
                aVar.a();
            }
            aVar.b((i) this);
            if (!g(aVar)) {
                l(aVar);
            }
            if (iu1.b.b(2)) {
                iu1.b.a(2, "AbstractUploaderAction", this.a + " submit timeConsuming, session:" + aVar.hashCode() + " state:" + this.d, null);
            }
        } else if (i2 == 2) {
            if (!f(2)) {
                c();
                aVar.b(null);
                aVar.a();
            }
            aVar.b((i) this);
            aVarA = a(aVar, null);
            if (aVarA != null) {
                e(aVar, aVarA, 1);
            }
        } else if (i2 == 4) {
            if (!f(1)) {
                c();
                aVar.b(null);
                aVar.a();
            }
            aVar.b((i) this);
            if (!g(aVar)) {
                l(aVar);
            }
            if (iu1.b.b(2)) {
                iu1.b.a(2, "AbstractUploaderAction", this.a + " submit timeConsuming, session:" + aVar.hashCode() + " state:" + this.d, null);
            }
        } else if (i2 == 5) {
            if (!f(2)) {
                c();
                aVar.b(null);
                aVar.a();
            }
            aVar.b((i) this);
            aVarA = a(aVar, null);
            if (aVarA != null) {
                e(aVar, aVarA, 1);
            }
        } else if (iu1.b.b(8)) {
            iu1.b.a(8, "AbstractUploaderAction", this.a + " no need to begin,  state:" + this.d, null);
        }
        d(i, null);
    }

    public abstract boolean i();

    public final void j(@Nullable qu1.a aVar) {
        if (this.d != 3) {
            e(aVar, null, 0);
        } else if (iu1.b.b(8)) {
            iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(this.a, " onCancel, state is finish", new StringBuilder()), null);
        }
    }

    public final void k(qu1.a aVar, e eVar, pu1.a aVar2) {
        if (aVar2 == null) {
            return;
        }
        if (!aVar2.d) {
            e(aVar, aVar2, 1);
            return;
        }
        pu1.a aVarB = b(aVar, eVar, aVar2);
        if (aVarB != null) {
            e(aVar, aVarB, 1);
        }
    }

    public final void l(qu1.a aVar) {
        boolean zI = i();
        if (iu1.b.b(2)) {
            iu1.b.a(2, "AbstractUploaderAction", this.a + " begin, session:" + aVar.hashCode() + " state:" + this.d + " stepUp:" + zI, null);
        }
        if (zI) {
            f(2);
        }
        pu1.a aVarA = a(aVar, null);
        if (aVarA != null) {
            e(aVar, aVarA, 1);
        }
    }
}
