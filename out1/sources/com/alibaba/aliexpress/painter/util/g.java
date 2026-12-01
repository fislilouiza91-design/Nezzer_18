package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f7978a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f7979b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f7980c = "ae01.alicdn.com";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f7981d = "ae01.alicdn.com/aetfs";

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f7982b = new a("floor");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f7983c = new a("skuPicView");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f7984d = new a("FeedbackSmall");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f7985e = new a("OwnerAvatar");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f7986f = new a("disputeDetailEvidences");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f7987g = new a("disputeHistoryEvidences");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f7988h = new a("default");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7989a;

        public a(String str) {
            this.f7989a = str;
        }

        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1078514015") ? (String) iSurgeon.surgeon$dispatch("1078514015", new Object[]{this}) : this.f7989a;
        }
    }

    public g(Context context) {
        int iMin;
        int iMax;
        NetworkSpeed networkSpeed = NetworkSpeed.LOW;
        c(NetWorkUtil.f());
        if (context == null || context.getResources() == null || context.getResources().getDisplayMetrics() == null) {
            iMin = 1080;
            iMax = 1080;
        } else {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        SparseIntArray sparseIntArray = f7978a;
        sparseIntArray.put(0, iMin / 3);
        sparseIntArray.put(1, iMin / 2);
        sparseIntArray.put(-1, 0);
        sparseIntArray.put(2, Math.min(iMax, 1000));
        boolean z10 = sh0.d.b;
        if (z10) {
            f7980c = "ae-pic-a1.aliexpress-media.com";
            f7981d = "ae-pic-a1.aliexpress-media.com/aetfs";
        } else {
            f7980c = "ae01.alicdn.com";
            f7981d = "ae01.alicdn.com/aetfs";
        }
        HashMap map = f7979b;
        map.put("i00.i.aliimg.com", f7980c);
        map.put("i01.i.aliimg.com", f7980c);
        map.put("i02.i.aliimg.com", f7980c);
        map.put("i03.i.aliimg.com", f7980c);
        map.put("i04.i.aliimg.com", f7980c);
        map.put("i05.i.aliimg.com", f7980c);
        map.put("g01.a.alicdn.com", f7980c);
        map.put("g02.a.alicdn.com", f7980c);
        map.put("g03.a.alicdn.com", f7980c);
        map.put("g04.a.alicdn.com", f7980c);
        map.put("g01.s.alicdn.com", f7980c);
        map.put("g02.s.alicdn.com", f7980c);
        map.put("g03.s.alicdn.com", f7980c);
        map.put("g04.s.alicdn.com", f7980c);
        if (z10) {
            map.put("ae01.alicdn.com", f7980c);
        }
        map.put("ae02.alicdn.com", f7980c);
        map.put("ae03.alicdn.com", f7980c);
        map.put("ae04.alicdn.com", f7980c);
        map.put("kfdown.s.aliimg.com", f7980c);
        map.put("kfdown.a.aliimg.com", f7980c);
        map.put("img.alibaba.com", f7980c);
        map.put("img.alicdn.com", f7981d);
        map.put("gtms01.alicdn.com", f7981d);
        map.put("gtms02.alicdn.com", f7981d);
        map.put("gtms03.alicdn.com", f7981d);
        map.put("gtms04.alicdn.com", f7981d);
        map.put("atms01.alicdn.com", f7981d);
        map.put("atms02.alicdn.com", f7981d);
        map.put("gw.alicdn.com", f7981d);
    }

    public static void a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607396326")) {
            iSurgeon.surgeon$dispatch("607396326", new Object[]{Boolean.valueOf(z10)});
        }
    }

    public static void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200386891")) {
            iSurgeon.surgeon$dispatch("-200386891", new Object[]{Boolean.valueOf(z10)});
        }
    }

    public final void c(NetworkSpeed networkSpeed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745557488")) {
            iSurgeon.surgeon$dispatch("-745557488", new Object[]{this, networkSpeed});
        }
    }
}
