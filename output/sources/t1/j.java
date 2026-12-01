package t1;

import androidx.core.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Consumer<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68696a;

    public j(String str) {
        this.f68696a = str;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(k.a aVar) {
        k.a aVar2 = aVar;
        synchronized (k.f68699c) {
            try {
                androidx.collection.h<String, ArrayList<Consumer<k.a>>> hVar = k.f68700d;
                ArrayList<Consumer<k.a>> arrayList = hVar.get(this.f68696a);
                if (arrayList == null) {
                    return;
                }
                hVar.remove(this.f68696a);
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    arrayList.get(i12).accept(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
