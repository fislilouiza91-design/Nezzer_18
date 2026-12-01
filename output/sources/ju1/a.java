package ju1;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f57221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<d> f57222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile int f57223d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57220a = hashCode();

    public a(Context context) {
        this.f57221b = context;
    }

    public abstract pu1.a a(@NonNull qu1.a aVar, e eVar);

    public abstract pu1.a b(@NonNull qu1.a aVar, e eVar, pu1.a aVar2);

    public abstract void c();

    public abstract void d(int i12, Object obj);

    public final void e(@Nullable qu1.a aVar, pu1.a aVar2, int i12) {
        int i13 = this.f57223d;
        if (iu1.b.b(8)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f57220a);
            sb2.append(" stop, session:");
            sb2.append(aVar == null ? "null" : Integer.valueOf(aVar.hashCode()));
            sb2.append(" oldState:");
            sb2.append(i13);
            sb2.append(" error:");
            sb2.append(aVar2);
            sb2.append(" reason:");
            sb2.append(i12);
            iu1.b.a(8, "AbstractUploaderAction", sb2.toString(), null);
        }
        if (aVar != null) {
            c();
            aVar.b(null);
            aVar.a();
        }
        int i14 = 2;
        if (i12 == 2) {
            f(this.f57223d == 2 ? 5 : 4);
            i14 = 4;
        } else {
            f(3);
            WeakReference<d> weakReference = this.f57222c;
            d dVar = weakReference != null ? weakReference.get() : null;
            if (dVar != null) {
                dVar.b(this);
            }
            if (i12 == 0) {
                i14 = 1;
            }
        }
        d(i14, aVar2);
    }

    public final boolean f(int i12) {
        if (this.f57223d == i12) {
            return false;
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "AbstractUploaderAction", this.f57220a + " setState, oldState:" + this.f57223d + " state:" + i12, null);
        }
        this.f57223d = i12;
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
        int i12 = this.f57223d == 0 ? 5 : 6;
        if (iu1.b.b(8)) {
            iu1.b.a(8, "AbstractUploaderAction", this.f57220a + " onStart, state:" + this.f57223d + " notifyType:" + i12 + " session:" + aVar.hashCode(), null);
        }
        int i13 = this.f57223d;
        if (i13 == 0 || i13 == 1) {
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
                iu1.b.a(2, "AbstractUploaderAction", this.f57220a + " submit timeConsuming, session:" + aVar.hashCode() + " state:" + this.f57223d, null);
            }
        } else if (i13 == 2) {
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
        } else if (i13 == 4) {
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
                iu1.b.a(2, "AbstractUploaderAction", this.f57220a + " submit timeConsuming, session:" + aVar.hashCode() + " state:" + this.f57223d, null);
            }
        } else if (i13 == 5) {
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
            iu1.b.a(8, "AbstractUploaderAction", this.f57220a + " no need to begin,  state:" + this.f57223d, null);
        }
        d(i12, null);
    }

    public abstract boolean i();

    public final void j(@Nullable qu1.a aVar) {
        if (this.f57223d != 3) {
            e(aVar, null, 0);
        } else if (iu1.b.b(8)) {
            iu1.b.a(8, "AbstractUploaderAction", com.alibaba.fastjson.serializer.b.c(this.f57220a, " onCancel, state is finish", new StringBuilder()), null);
        }
    }

    public final void k(qu1.a aVar, e eVar, pu1.a aVar2) {
        if (aVar2 == null) {
            return;
        }
        if (!aVar2.f66001d) {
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
            iu1.b.a(2, "AbstractUploaderAction", this.f57220a + " begin, session:" + aVar.hashCode() + " state:" + this.f57223d + " stepUp:" + zI, null);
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
