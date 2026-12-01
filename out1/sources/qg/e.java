package qg;

import aj1.j;
import android.graphics.Bitmap;
import androidx.core.app.v;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends zi.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15471e;

    public e(v vVar, String str, int i10) {
        super(vVar, i10);
        this.f15470d = str;
        this.f15471e = i10;
    }

    public static void b(e eVar, Bitmap bitmap) {
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796237811")) {
            iSurgeon.surgeon$dispatch("-1796237811", new Object[]{eVar, bitmap});
            return;
        }
        v vVar = eVar.f17474b;
        if (bitmap != null) {
            try {
                vVar.h(Bitmap.createScaledBitmap(bitmap, 128, 128, true));
            } catch (Throwable th2) {
                sf.a.b("SmallPictureBuilder", "onBigPictureDownloadSuccess error:" + th2.getMessage());
                HashMap map = new HashMap();
                androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
                j.f("Page_Push", "NotificationNotify_Error", map);
                return;
            }
        }
        vf.a.f().k(vVar);
        eVar.f17473a = eVar.f17474b.a();
        eVar.a();
        vf.a.f().m(eVar.f17473a);
        ch.b.b().a(new NotifyId(eVar.f15471e));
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
