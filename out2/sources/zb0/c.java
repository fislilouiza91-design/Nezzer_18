package zb0;

import a5.f;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotActionModel;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final HashMap<String, SoftReference<Bitmap>> b = new HashMap<>(6);

    @NotNull
    public static final HashMap<String, List<AHESnapshotActionModel.EventModel>> c = new HashMap<>(6);
    public static boolean d;

    public static final class a extends Thread {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayList a;

        public a(@NotNull ArrayList arrayList) {
            this.a = arrayList;
            setPriority(10);
            setName("sp_data_preloader");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Bitmap bitmapDecodeFile;
            ArrayList<AHESnapshotModel> arrayList = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "611327356")) {
                iSurgeon.surgeon$dispatch("611327356", new Object[]{this});
                return;
            }
            super.run();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = false;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String filePath = ((AHESnapshotModel) it.next()).getFilePath();
                    if (filePath != null && (bitmapDecodeFile = BitmapFactory.decodeFile(filePath, options)) != null) {
                        c.a.a().put(filePath, new SoftReference<>(bitmapDecodeFile));
                    }
                }
                for (AHESnapshotModel aHESnapshotModel : arrayList) {
                    if (aHESnapshotModel.getFilePath() != null) {
                        f fVar = f.a;
                        AEApp aEApp = com.aidc.immortal.a.a;
                        i.e(aEApp, "getContext()");
                        c.a.b().put(aHESnapshotModel.getCacheKey(), fVar.c(aEApp, aHESnapshotModel));
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
            if (u5.f.a.d()) {
                System.out.println((Object) ("AHE_Snapshot_: " + i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "AHESnapshotImageCache onFutureDone ")));
            }
        }
    }

    @NotNull
    public final HashMap<String, SoftReference<Bitmap>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2058295239") ? (HashMap) iSurgeon.surgeon$dispatch("-2058295239", new Object[]{this}) : b;
    }

    @NotNull
    public final HashMap<String, List<AHESnapshotActionModel.EventModel>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "280117473") ? (HashMap) iSurgeon.surgeon$dispatch("280117473", new Object[]{this}) : c;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1867486238") ? ((Boolean) iSurgeon.surgeon$dispatch("-1867486238", new Object[]{this})).booleanValue() : d;
    }

    public final void d(@NotNull ArrayList arrayList) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127647876")) {
            iSurgeon.surgeon$dispatch("2127647876", new Object[]{this, arrayList});
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            AHESnapshotModel aHESnapshotModel = (AHESnapshotModel) obj;
            if (i % 2 == 0) {
                arrayList2.add(aHESnapshotModel);
            } else {
                arrayList3.add(aHESnapshotModel);
            }
            i = i2;
        }
        new a(arrayList2).start();
        new a(arrayList3).start();
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5180990")) {
            iSurgeon.surgeon$dispatch("-5180990", new Object[]{this, Boolean.TRUE});
        } else {
            d = true;
        }
    }
}
