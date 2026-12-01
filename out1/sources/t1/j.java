package t1;

import androidx.core.util.Consumer;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j implements Consumer<k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15955a;

    public j(String str) {
        this.f15955a = str;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(k.a aVar) {
        k.a aVar2 = aVar;
        synchronized (k.f15958c) {
            try {
                androidx.collection.h<String, ArrayList<Consumer<k.a>>> hVar = k.f15959d;
                ArrayList<Consumer<k.a>> arrayList = hVar.get(this.f15955a);
                if (arrayList == null) {
                    return;
                }
                hVar.remove(this.f15955a);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(aVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
