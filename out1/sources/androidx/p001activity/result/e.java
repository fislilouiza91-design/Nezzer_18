package androidx.p001activity.result;

import androidx.annotation.NonNull;
import e1.a;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends d<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f683c;

    public e(g gVar, String str, a aVar) {
        this.f683c = gVar;
        this.f681a = str;
        this.f682b = aVar;
    }

    @Override // androidx.p001activity.result.d
    @NonNull
    public final a<Object, ?> a() {
        return this.f682b;
    }

    @Override // androidx.p001activity.result.d
    public final void b(Object obj) throws Exception {
        g gVar = this.f683c;
        HashMap map = gVar.f689c;
        String str = this.f681a;
        Integer num = (Integer) map.get(str);
        a aVar = this.f682b;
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
        this.f683c.f(this.f681a);
    }
}
