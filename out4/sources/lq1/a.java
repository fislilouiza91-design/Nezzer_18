package lq1;

import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends e {

    @NotNull
    public final ArrayList a = new ArrayList();

    @Override // lq1.e
    public final int a(int i, @NotNull String str, @NotNull StringBuilder sb) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            int iA = ((e) it.next()).a(i, str, sb);
            if (iA != 0) {
                return iA;
            }
        }
        return 0;
    }
}
