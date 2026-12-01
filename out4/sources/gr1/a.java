package gr1;

import com.alibaba.emas.publish.EmasPublishCallback;
import dr1.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public ir1.a a;
    public ArrayList b;

    /* JADX INFO: renamed from: gr1.a$a, reason: collision with other inner class name */
    public class C0076a implements EmasPublishCallback {
    }

    public final void a(i iVar) {
        synchronized (this.b) {
            this.b.add(iVar);
        }
    }
}
