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
    public static final SparseIntArray f10085a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f10086b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f10087c = "ae01.alicdn.com";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f10088d = "ae01.alicdn.com/aetfs";

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f10089b = new a("floor");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f10090c = new a("skuPicView");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f10091d = new a("FeedbackSmall");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f10092e = new a("OwnerAvatar");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f10093f = new a("disputeDetailEvidences");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f10094g = new a("disputeHistoryEvidences");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f10095h = new a("default");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10096a;

        public a(String str) {
            this.f10096a = str;
        }

        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1078514015") ? (String) iSurgeon.surgeon$dispatch("1078514015", new Object[]{this}) : this.f10096a;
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
        SparseIntArray sparseIntArray = f10085a;
        sparseIntArray.put(0, iMin / 3);
        sparseIntArray.put(1, iMin / 2);
        sparseIntArray.put(-1, 0);
        sparseIntArray.put(2, Math.min(iMax, 1000));
        boolean z12 = sh0.d.f68231b;
        if (z12) {
            f10087c = "ae-pic-a1.aliexpress-media.com";
            f10088d = "ae-pic-a1.aliexpress-media.com/aetfs";
        } else {
            f10087c = "ae01.alicdn.com";
            f10088d = "ae01.alicdn.com/aetfs";
        }
        HashMap map = f10086b;
        map.put("i00.i.aliimg.com", f10087c);
        map.put("i01.i.aliimg.com", f10087c);
        map.put("i02.i.aliimg.com", f10087c);
        map.put("i03.i.aliimg.com", f10087c);
        map.put("i04.i.aliimg.com", f10087c);
        map.put("i05.i.aliimg.com", f10087c);
        map.put("g01.a.alicdn.com", f10087c);
        map.put("g02.a.alicdn.com", f10087c);
        map.put("g03.a.alicdn.com", f10087c);
        map.put("g04.a.alicdn.com", f10087c);
        map.put("g01.s.alicdn.com", f10087c);
        map.put("g02.s.alicdn.com", f10087c);
        map.put("g03.s.alicdn.com", f10087c);
        map.put("g04.s.alicdn.com", f10087c);
        if (z12) {
            map.put("ae01.alicdn.com", f10087c);
        }
        map.put("ae02.alicdn.com", f10087c);
        map.put("ae03.alicdn.com", f10087c);
        map.put("ae04.alicdn.com", f10087c);
        map.put("kfdown.s.aliimg.com", f10087c);
        map.put("kfdown.a.aliimg.com", f10087c);
        map.put("img.alibaba.com", f10087c);
        map.put("img.alicdn.com", f10088d);
        map.put("gtms01.alicdn.com", f10088d);
        map.put("gtms02.alicdn.com", f10088d);
        map.put("gtms03.alicdn.com", f10088d);
        map.put("gtms04.alicdn.com", f10088d);
        map.put("atms01.alicdn.com", f10088d);
        map.put("atms02.alicdn.com", f10088d);
        map.put("gw.alicdn.com", f10088d);
    }

    public static void a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607396326")) {
            iSurgeon.surgeon$dispatch("607396326", new Object[]{Boolean.valueOf(z12)});
        }
    }

    public static void b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200386891")) {
            iSurgeon.surgeon$dispatch("-200386891", new Object[]{Boolean.valueOf(z12)});
        }
    }

    public final void c(NetworkSpeed networkSpeed) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745557488")) {
            iSurgeon.surgeon$dispatch("-745557488", new Object[]{this, networkSpeed});
        }
    }
}
