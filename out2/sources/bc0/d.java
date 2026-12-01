package bc0;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.widgets.LottieView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;
    public static boolean e;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final HashMap<String, WeakReference<RemoteImageView>> c = new HashMap<>();

    @NotNull
    public static final HashSet<WeakReference<LottieView>> d = new HashSet<>();

    static {
        zg0.a.c("ae_android_biz_home", new c());
    }

    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841026092")) {
            iSurgeon.surgeon$dispatch("-1841026092", new Object[]{str, map});
        } else if (map != null) {
            boolean zEquals = "true".equals(map.get("isDisableGifOpt"));
            b = zEquals;
            com.aliexpress.service.utils.l.a("HomeOrange", kotlin.jvm.internal.i.l(Boolean.valueOf(zEquals), "isDisableGifOpt onConfig update = "), new Object[0]);
        }
    }

    @NotNull
    public final HashMap<String, WeakReference<RemoteImageView>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1673371151") ? (HashMap) iSurgeon.surgeon$dispatch("-1673371151", new Object[]{this}) : c;
    }

    @NotNull
    public final HashSet<WeakReference<LottieView>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1805743299") ? (HashSet) iSurgeon.surgeon$dispatch("1805743299", new Object[]{this}) : d;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1084223194")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1084223194", new Object[]{this})).booleanValue();
        }
        boolean z = b;
        if (z) {
            return true;
        }
        if (e) {
            return z;
        }
        Map mapB = zg0.a.b("ae_android_biz_home");
        if (mapB != null) {
            e = true;
            boolean zEquals = "true".equals(mapB.get("isDisableGifOpt"));
            b = zEquals;
            com.aliexpress.service.utils.l.a("HomeOrange", kotlin.jvm.internal.i.l(Boolean.valueOf(zEquals), "isDisableGifOpt = "), new Object[0]);
        }
        return b;
    }

    public final void e(@NotNull RemoteImageView remoteImageView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824660121")) {
            iSurgeon.surgeon$dispatch("-1824660121", new Object[]{this, remoteImageView, str});
            return;
        }
        kotlin.jvm.internal.i.f(remoteImageView, "remoteImageView");
        if (remoteImageView.getDrawable() != null) {
            h(remoteImageView);
        } else {
            remoteImageView.load(str);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189574921")) {
            iSurgeon.surgeon$dispatch("-189574921", new Object[]{this});
            return;
        }
        HashMap<String, WeakReference<RemoteImageView>> map = c;
        try {
            for (Map.Entry<String, WeakReference<RemoteImageView>> entry : map.entrySet()) {
                String key = entry.getKey();
                RemoteImageView remoteImageView = entry.getValue().get();
                if (remoteImageView != null) {
                    com.aliexpress.service.utils.l.a("DXPerfImage", "HomeFlowMonitor reloadGifImageList = " + com.aliexpress.component.monitor.launch.a.a.c() + "  attach = " + remoteImageView.isAttachedToWindow() + " image = " + key, new Object[0]);
                    if (remoteImageView.isAttachedToWindow()) {
                        a.h(remoteImageView);
                    }
                }
            }
            map.clear();
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439051862")) {
            iSurgeon.surgeon$dispatch("-1439051862", new Object[]{this});
        }
    }

    public final void h(RemoteImageView remoteImageView) {
        String imageUrl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389841116")) {
            iSurgeon.surgeon$dispatch("1389841116", new Object[]{this, remoteImageView});
            return;
        }
        remoteImageView.asBitmap(false);
        remoteImageView.setFadeIn(false);
        remoteImageView.overide(remoteImageView.getWidth(), remoteImageView.getHeight());
        Drawable bitmapDrawable = null;
        if (o.d()) {
            Object tag = remoteImageView.getTag(2131362102);
            imageUrl = tag instanceof String ? (String) tag : null;
            if (TextUtils.isEmpty(imageUrl)) {
                imageUrl = remoteImageView.getImageUrl();
            }
        } else {
            imageUrl = remoteImageView.getImageUrl();
        }
        if (remoteImageView.getDrawable() == null) {
            remoteImageView.load(imageUrl);
            return;
        }
        Drawable drawable = remoteImageView.getDrawable();
        kotlin.jvm.internal.i.e(drawable, "it.drawable");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-58687354")) {
            bitmapDrawable = (Drawable) iSurgeon2.surgeon$dispatch("-58687354", new Object[]{this, drawable});
        } else {
            try {
                Bitmap bitmap = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
                if (bitmap != null) {
                    bitmapDrawable = new BitmapDrawable(com.aidc.immortal.a.a.getResources(), bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
                }
            } catch (Throwable unused) {
            }
        }
        remoteImageView.load(imageUrl, bitmapDrawable);
    }
}
