package com.aliexpress.adc.module.embedview.videoview;

import android.content.Context;
import com.aliexpress.component.aemediaplayer.AEMediaPlayerTextureView;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0021a a = new C0021a();

    @NotNull
    public static final LinkedList b = new LinkedList();

    @NotNull
    public static final HashMap<AEMediaPlayerTextureView, Integer> c = new HashMap<>();
    public static final int d = tq.a.a.b();

    /* JADX INFO: renamed from: com.aliexpress.adc.module.embedview.videoview.a$a, reason: collision with other inner class name */
    public static final class C0021a {
        public final synchronized void a(@NotNull AEMediaPlayerTextureView aEMediaPlayerTextureView) {
            try {
                i.f(aEMediaPlayerTextureView, "view");
                HashMap<AEMediaPlayerTextureView, Integer> map = a.c;
                Integer num = map.get(aEMediaPlayerTextureView);
                LinkedList linkedList = a.b;
                if (!linkedList.contains(aEMediaPlayerTextureView) || num == null || num.intValue() <= 1) {
                    aEMediaPlayerTextureView.stop();
                    aEMediaPlayerTextureView.destroy();
                    linkedList.remove(aEMediaPlayerTextureView);
                    map.remove(aEMediaPlayerTextureView);
                } else {
                    map.put(aEMediaPlayerTextureView, Integer.valueOf(num.intValue() - 1));
                    aEMediaPlayerTextureView.stop();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @NotNull
        public final synchronized AEMediaPlayerTextureView b(@NotNull Context context) {
            LinkedList linkedList = a.b;
            if (linkedList.size() < a.d) {
                AEMediaPlayerTextureView aEMediaPlayerTextureView = new AEMediaPlayerTextureView(context);
                linkedList.addFirst(aEMediaPlayerTextureView);
                a.c.put(aEMediaPlayerTextureView, 1);
                return aEMediaPlayerTextureView;
            }
            AEMediaPlayerTextureView aEMediaPlayerTextureView2 = (AEMediaPlayerTextureView) linkedList.removeLast();
            HashMap<AEMediaPlayerTextureView, Integer> map = a.c;
            Integer num = map.get(aEMediaPlayerTextureView2);
            int iIntValue = num == null ? 0 : num.intValue();
            i.e(aEMediaPlayerTextureView2, "view");
            map.put(aEMediaPlayerTextureView2, Integer.valueOf(iIntValue + 1));
            linkedList.addFirst(aEMediaPlayerTextureView2);
            return aEMediaPlayerTextureView2;
        }
    }
}
