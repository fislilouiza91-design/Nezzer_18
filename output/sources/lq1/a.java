package lq1;

import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f61342a = new ArrayList();

    @Override // lq1.e
    public final int a(int i12, @NotNull String str, @NotNull StringBuilder sb2) {
        Iterator it = this.f61342a.iterator();
        while (it.hasNext()) {
            int iA = ((e) it.next()).a(i12, str, sb2);
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }
}
