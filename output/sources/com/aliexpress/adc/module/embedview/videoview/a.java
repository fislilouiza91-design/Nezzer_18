package com.aliexpress.adc.module.embedview.videoview;

import android.content.Context;
import com.aliexpress.component.aemediaplayer.AEMediaPlayerTextureView;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0153a f15560a = new C0153a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedList f15561b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final HashMap<AEMediaPlayerTextureView, Integer> f15562c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15563d = tq.a.f69569a.b();

    /* JADX INFO: renamed from: com.aliexpress.adc.module.embedview.videoview.a$a, reason: collision with other inner class name */
    public static final class C0153a {
        public final synchronized void a(@NotNull AEMediaPlayerTextureView view) {
            try {
                i.f(view, "view");
                HashMap<AEMediaPlayerTextureView, Integer> map = a.f15562c;
                Integer num = map.get(view);
                LinkedList linkedList = a.f15561b;
                if (!linkedList.contains(view) || num == null || num.intValue() <= 1) {
                    view.stop();
                    view.destroy();
                    linkedList.remove(view);
                    map.remove(view);
                } else {
                    map.put(view, Integer.valueOf(num.intValue() - 1));
                    view.stop();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @NotNull
        public final synchronized AEMediaPlayerTextureView b(@NotNull Context context) {
            LinkedList linkedList = a.f15561b;
            if (linkedList.size() < a.f15563d) {
                AEMediaPlayerTextureView aEMediaPlayerTextureView = new AEMediaPlayerTextureView(context);
                linkedList.addFirst(aEMediaPlayerTextureView);
                a.f15562c.put(aEMediaPlayerTextureView, 1);
                return aEMediaPlayerTextureView;
            }
            AEMediaPlayerTextureView view = (AEMediaPlayerTextureView) linkedList.removeLast();
            HashMap<AEMediaPlayerTextureView, Integer> map = a.f15562c;
            Integer num = map.get(view);
            int iIntValue = num == null ? 0 : num.intValue();
            i.e(view, "view");
            map.put(view, Integer.valueOf(iIntValue + 1));
            linkedList.addFirst(view);
            return view;
        }
    }
}
