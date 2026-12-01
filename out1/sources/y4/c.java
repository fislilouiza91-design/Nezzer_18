package y4;

import android.graphics.Bitmap;
import android.graphics.PaintFlagsDrawFilter;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import aq0.a0;
import com.ahe.android.hybridengine.AHEDarkModeCenter;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f17077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AHERootView f17078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a5.d.a f17079c;

    public static class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<View> f17080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f17081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a5.d.a f17082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f17083d = CodeInputView.EMPTY_TEXT;

        public a(AHERootView aHERootView, b bVar, a5.d.a aVar) {
            this.f17080a = new WeakReference<>(aHERootView);
            this.f17081b = bVar;
            this.f17082c = aVar;
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1182294439")) {
                iSurgeon.surgeon$dispatch("1182294439", new Object[]{this});
                return;
            }
            a5.d.a aVar = this.f17082c;
            if (aVar != null) {
                aVar.a(this.f17081b.a(), this.f17083d);
            }
        }

        public final Bitmap b(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1340824945")) {
                return (Bitmap) iSurgeon.surgeon$dispatch("-1340824945", new Object[]{this, view});
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            b bVar = this.f17081b;
            bVar.a().setHeight(view.getHeight());
            bVar.a().setWidth(view.getWidth());
            Object parent = view.getParent();
            if (parent instanceof View) {
                View view2 = (View) parent;
                int height = view2.getHeight();
                if (height < bVar.a().getHeight()) {
                    bVar.a().setHeight(height);
                }
                int width = view2.getWidth();
                if (width < bVar.a().getWidth()) {
                    bVar.a().setWidth(width);
                }
            }
            Bitmap bitmap = null;
            if (bVar.a().getWidth() <= 0 || bVar.a().getHeight() <= 0) {
                this.f17083d = a0.b(new StringBuilder(), this.f17083d, "viewParamsZero");
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bVar.a().getWidth(), bVar.a().getHeight(), Bitmap.Config.ARGB_8888);
                String cacheKey = bVar.a().getCacheKey();
                i.f(bitmapCreateBitmap, "bitmap");
                i.f(cacheKey, "key");
                z4.b bVar2 = new z4.b(bitmapCreateBitmap);
                bVar2.f17380b = Log.isLoggable("darkRectMock", 2);
                bVar2.f17381c = (!AHEDarkModeCenter.b() || y4.a.a(cacheKey) || Log.isLoggable("disableDarkMode", 2)) ? false : true;
                bVar2.f17382d = true ^ y4.a.b(cacheKey);
                f fVar = f.f16403a;
                if (fVar.d()) {
                    System.out.println((Object) android.taobao.windvane.jsbridge.api.d.c("AHESnapshotCanvas: draw floor: ", cacheKey, " ------", new StringBuilder("AHE_Snapshot_: ")));
                }
                bVar2.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                view.draw(bVar2);
                bVar2.setBitmap(null);
                fVar.g("AHE_Snapshot_", "AHESnapshotCanvas: draw floor: " + bVar.a().getCacheKey() + " ------");
                fVar.g("AHE_Snapshot_", "\n \n");
                bitmap = bitmapCreateBitmap;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            bVar.a().setGenBitmapCost(jCurrentTimeMillis2);
            f.f16403a.g("AHE_Snapshot_", bVar.a().getCacheKey() + " genBitmap cost:" + jCurrentTimeMillis2);
            return bitmap;
        }

        public final String c(Bitmap bitmap, String str, String str2) {
            b bVar = this.f17081b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1370707364")) {
                return (String) iSurgeon.surgeon$dispatch("-1370707364", new Object[]{this, bitmap, str, str2});
            }
            try {
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, str2 + ".temp");
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                bitmap.compress(Bitmap.CompressFormat.PNG, 30, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                String str3 = str2 + ".nomedia";
                if (bVar.b()) {
                    x4.b.f16866a.b(file, file2, str3);
                }
                return file.getAbsolutePath() + File.separator + str3;
            } catch (Exception e10) {
                this.f17083d = e10.toString();
                e10.getMessage();
                HashMap map = new HashMap();
                map.put("errorCode", String.valueOf(241000));
                map.put(AHESnapshotModel.KEY_ERROR_MSG, n4.a.a(e10));
                map.put("templateName", bVar.a().getCacheKey());
                f.f16403a.g("AHE_Snapshot_", "AHE_Error_Track: " + map.toString());
                return null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f17081b;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1567189845")) {
                iSurgeon.surgeon$dispatch("1567189845", new Object[]{this});
                return;
            }
            try {
                View view = this.f17080a.get();
                if (view == null) {
                    this.f17083d += "viewRefIsNull";
                    a();
                    return;
                }
                Bitmap bitmapB = b(view);
                if (bitmapB == null) {
                    this.f17083d += "genBitmapNull";
                    a();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strC = c(bitmapB, x4.b.f16866a.a(view.getContext(), bVar.a().getBizType()), bVar.a().getCacheKey());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                f.f16403a.g("AHE_Snapshot_", bVar.a().getCacheKey() + " saveBitmap cost:" + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                if (TextUtils.isEmpty(strC)) {
                    this.f17083d += "filePathEmpty";
                    a();
                    return;
                }
                bVar.a().setFilePath(strC);
                a5.d.a aVar = this.f17082c;
                if (aVar != null) {
                    aVar.b(bVar.a());
                }
            } catch (Throwable th2) {
                th2.getMessage();
                HashMap map = new HashMap();
                map.put("errorCode", String.valueOf(241000));
                map.put(AHESnapshotModel.KEY_ERROR_MSG, n4.a.a(th2));
                if (bVar.a() != null) {
                    map.put("templateName", bVar.a().getCacheKey());
                }
                f.f16403a.g("AHE_Snapshot_", "AHE_Error_Track: " + map.toString());
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939547843")) {
            iSurgeon.surgeon$dispatch("939547843", new Object[]{this});
        } else {
            s5.c.o(new a(this.f17078b, this.f17077a, this.f17079c));
        }
    }

    public final c b(@NonNull a5.d.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052901605")) {
            return (c) iSurgeon.surgeon$dispatch("-1052901605", new Object[]{this, aVar});
        }
        this.f17079c = aVar;
        return this;
    }

    public final c c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981285008")) {
            return (c) iSurgeon.surgeon$dispatch("981285008", new Object[]{this, bVar});
        }
        this.f17077a = bVar;
        return this;
    }

    public final c d(@NonNull AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476454763")) {
            return (c) iSurgeon.surgeon$dispatch("1476454763", new Object[]{this, aHERootView});
        }
        this.f17078b = aHERootView;
        return this;
    }
}
