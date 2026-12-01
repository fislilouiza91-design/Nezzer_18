package androidx.p001activity;

import androidx.p001activity.result.g;
import e1.a;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.C0109a f651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f652c;

    public e(ComponentActivity.b bVar, int i10, a.C0109a c0109a) {
        this.f652c = bVar;
        this.f650a = i10;
        this.f651b = c0109a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.p001activity.result.a<O> aVar;
        Serializable serializable = this.f651b.f12973a;
        ComponentActivity.b bVar = this.f652c;
        String str = (String) bVar.f688b.get(Integer.valueOf(this.f650a));
        if (str == null) {
            return;
        }
        g.a aVar2 = (g.a) bVar.f692f.get(str);
        if (aVar2 == null || (aVar = aVar2.f695a) == 0) {
            bVar.f694h.remove(str);
            bVar.f693g.put(str, serializable);
        } else if (bVar.f691e.remove(str)) {
            aVar.c((O) serializable);
        }
    }
}
