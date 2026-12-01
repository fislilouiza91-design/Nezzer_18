package lz0;

import com.aliexpress.module.share.domain.ShareClickModel;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class e implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61590a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f61590a) {
            case 0:
                return f.a((ShareClickModel) obj, (ShareClickModel) obj2);
            default:
                return nt.g.c.b((Integer) obj, (Integer) obj2);
        }
    }
}
