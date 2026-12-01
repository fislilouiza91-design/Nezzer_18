package qg;

import aj1.j;
import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.core.app.t;
import androidx.core.app.v;
import androidx.core.graphics.drawable.IconCompat;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends zi.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f15462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f15465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15466h;

    public class a extends AsyncTask<Void, Bitmap, Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.os.AsyncTask
        public final Bitmap doInBackground(Void[] voidArr) throws Throwable {
            Void[] voidArr2 = voidArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "57745641")) {
                return (Bitmap) iSurgeon.surgeon$dispatch("57745641", new Object[]{this, voidArr2});
            }
            b bVar = b.this;
            Bitmap bitmapA = zi.c.a(bVar.f15463e);
            String str = bVar.f15463e;
            if (!TextUtils.isEmpty(str) && bitmapA == null) {
                HashMap map = new HashMap();
                map.put("url", str);
                j.g("Push_Big_Pic_Load_Fail", map);
            }
            return bitmapA;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "186211881")) {
                iSurgeon.surgeon$dispatch("186211881", new Object[]{this, bitmap2});
            } else {
                b.b(b.this, bitmap2);
            }
        }
    }

    public b(v vVar, int i10, String str, String str2, String str3) {
        super(vVar, i10);
        this.f15466h = i10;
        this.f15463e = str2;
        this.f15464f = str;
        this.f15462d = str3;
    }

    public static void b(b bVar, Bitmap bitmap) {
        IconCompat iconCompat;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103531330")) {
            iSurgeon.surgeon$dispatch("-2103531330", new Object[]{bVar, bitmap});
            return;
        }
        try {
            t tVar = new t();
            if (bitmap == null) {
                iconCompat = null;
            } else {
                iconCompat = new IconCompat(1);
                iconCompat.f1837b = bitmap;
            }
            tVar.f1728e = iconCompat;
            Bitmap bitmap2 = bVar.f15465g;
            v vVar = bVar.f17474b;
            if (bitmap2 != null) {
                IconCompat iconCompat2 = new IconCompat(1);
                iconCompat2.f1837b = bitmap2;
                tVar.f1729f = iconCompat2;
                tVar.f1730g = true;
            } else if (bitmap != null) {
                vVar.h(bitmap);
                IconCompat iconCompat3 = new IconCompat(1);
                iconCompat3.f1837b = bitmap;
                tVar.f1729f = iconCompat3;
                tVar.f1730g = true;
            }
            String str = bVar.f15462d;
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            tVar.f1762c = v.b(str);
            tVar.f1763d = true;
            vVar.f1744k = 2;
            vVar.j(tVar);
            vf.a.f().k(vVar);
            bVar.f17473a = bVar.f17474b.a();
            bVar.a();
            vf.a.f().m(bVar.f17473a);
            ch.b.b().a(new NotifyId(bVar.f15466h));
            if (dh.v.a()) {
                dh.v.b();
            }
        } catch (Throwable th2) {
            sf.a.b("NewBigPictureBuilder", "onBigPictureDownloadSuccess error:" + th2.getMessage());
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            j.f("Page_Push", "NotificationNotify_Error", map);
        }
    }

    public static void c(b bVar, Bitmap bitmap) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1692024961")) {
            iSurgeon.surgeon$dispatch("1692024961", new Object[]{bVar, bitmap});
        } else if (bitmap != null) {
            bVar.f17474b.h(bitmap);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "742956352")) {
            iSurgeon.surgeon$dispatch("742956352", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-247320335")) {
            iSurgeon2.surgeon$dispatch("-247320335", new Object[]{this});
        } else {
            new c(this).execute(new Void[0]);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1228855082")) {
            iSurgeon.surgeon$dispatch("-1228855082", new Object[]{this});
        } else {
            new a().execute(new Void[0]);
        }
    }
}
