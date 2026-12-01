package androidx.p001activity.result;

import androidx.annotation.NonNull;
import e1.a;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends d<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f686c;

    public f(g gVar, String str, a aVar) {
        this.f686c = gVar;
        this.f684a = str;
        this.f685b = aVar;
    }

    @Override // androidx.p001activity.result.d
    @NonNull
    public final a<Object, ?> a() {
        return this.f685b;
    }

    @Override // androidx.p001activity.result.d
    public final void b(Object obj) {
        g gVar = this.f686c;
        HashMap map = gVar.f689c;
        String str = this.f684a;
        Integer num = (Integer) map.get(str);
        a aVar = this.f685b;
        if (num != null) {
            gVar.f691e.add(str);
            try {
                gVar.b(num.intValue(), aVar, obj);
                return;
            } catch (Exception e10) {
                gVar.f691e.remove(str);
                throw e10;
            }
        }
        throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + aVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
    }

    @Override // androidx.p001activity.result.d
    public final void c() {
        this.f686c.f(this.f684a);
    }
}
