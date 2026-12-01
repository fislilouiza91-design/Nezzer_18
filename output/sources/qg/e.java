package qg;

import aj1.j;
import android.graphics.Bitmap;
import androidx.core.app.v;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends zi.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66468e;

    public e(v vVar, String str, int i12) {
        super(vVar, i12);
        this.f66467d = str;
        this.f66468e = i12;
    }

    public static void b(e eVar, Bitmap bitmap) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796237811")) {
            iSurgeon.surgeon$dispatch("-1796237811", new Object[]{eVar, bitmap});
            return;
        }
        v vVar = eVar.f75382b;
        if (bitmap != null) {
            try {
                vVar.h(Bitmap.createScaledBitmap(bitmap, 128, 128, true));
            } catch (Throwable th2) {
                sf.a.b("SmallPictureBuilder", "onBigPictureDownloadSuccess error:" + th2.getMessage());
                HashMap map = new HashMap();
                androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
                j.f(UTMini.PAGE_AGOO, "NotificationNotify_Error", map);
                return;
            }
        }
        vf.a.f().k(vVar);
        eVar.f75381a = eVar.f75382b.a();
        eVar.a();
        vf.a.f().m(eVar.f75381a);
        ch.b.b().a(new NotifyId(eVar.f66468e));
        if (dh.v.a()) {
            dh.v.b();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225711663")) {
            iSurgeon.surgeon$dispatch("-1225711663", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1276844517")) {
            iSurgeon2.surgeon$dispatch("1276844517", new Object[]{this});
        } else {
            new d(this).execute(new Void[0]);
        }
    }
}
