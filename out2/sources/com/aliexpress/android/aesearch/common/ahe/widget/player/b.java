package com.aliexpress.android.aesearch.common.ahe.widget.player;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import androidx.emoji2.text.l;
import androidx.recyclerview.widget.RecyclerView;
import anet.channel.status.NetworkStatusHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.ahe.widget.AEUGCPlayerLayoutViewV2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.v;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<RecyclerView> b;

    @Nullable
    public WeakReference<AEUGCPlayerLayoutViewV2> c;

    @Nullable
    public WeakReference<AEUGCPlayerLayoutViewV2> d;

    @Nullable
    public WeakReference<AEUGCPlayerLayoutViewV2> e;
    public boolean f;
    public boolean g;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final Handler h = new Handler(Looper.getMainLooper());

    @NotNull
    public final l i = new l(this, 1);

    public static void e(b bVar) {
        boolean zIsWifi;
        Object next;
        AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119902879")) {
            iSurgeon.surgeon$dispatch("-2119902879", new Object[]{bVar});
            return;
        }
        i.f(bVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1723139779")) {
            iSurgeon2.surgeon$dispatch("1723139779", new Object[]{bVar});
            return;
        }
        WeakReference<RecyclerView> weakReference = bVar.b;
        RecyclerView recyclerView = weakReference != null ? weakReference.get() : null;
        if (bVar.f || !bVar.g || recyclerView == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-407173016")) {
            zIsWifi = ((Boolean) iSurgeon3.surgeon$dispatch("-407173016", new Object[]{bVar})).booleanValue();
        } else {
            boolean z = NetworkStatusHelper.a;
            zIsWifi = anet.channel.status.b.c.isWifi();
        }
        if (!zIsWifi) {
            bVar.p();
            bVar.c = null;
            bVar.d = null;
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "425951200")) {
            iSurgeon4.surgeon$dispatch("425951200", new Object[]{bVar});
        } else {
            v.u(bVar.a, SearchVideoPlayManager$pruneDead$1.INSTANCE);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1454525437")) {
            aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) iSurgeon5.surgeon$dispatch("1454525437", new Object[]{bVar});
        } else {
            List<AEUGCPlayerLayoutViewV2> listF = bVar.f();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV3 = (AEUGCPlayerLayoutViewV2) obj;
                if (bVar.k(aEUGCPlayerLayoutViewV3) && aEUGCPlayerLayoutViewV3.playable()) {
                    arrayList.add(obj);
                }
            }
            WeakReference<AEUGCPlayerLayoutViewV2> weakReference2 = bVar.e;
            AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV4 = weakReference2 != null ? weakReference2.get() : null;
            if (aEUGCPlayerLayoutViewV4 != null && !arrayList.contains(aEUGCPlayerLayoutViewV4)) {
                bVar.e = null;
            }
            WeakReference<AEUGCPlayerLayoutViewV2> weakReference3 = bVar.e;
            AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV5 = weakReference3 != null ? weakReference3.get() : null;
            WeakReference<AEUGCPlayerLayoutViewV2> weakReference4 = bVar.d;
            AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV6 = weakReference4 != null ? weakReference4.get() : null;
            if (aEUGCPlayerLayoutViewV6 == null || aEUGCPlayerLayoutViewV6 == aEUGCPlayerLayoutViewV5 || !arrayList.contains(aEUGCPlayerLayoutViewV6)) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((AEUGCPlayerLayoutViewV2) obj2) != aEUGCPlayerLayoutViewV5) {
                        arrayList2.add(obj2);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int iS = bVar.s((AEUGCPlayerLayoutViewV2) next);
                        do {
                            Object next2 = it.next();
                            int iS2 = bVar.s((AEUGCPlayerLayoutViewV2) next2);
                            if (iS > iS2) {
                                next = next2;
                                iS = iS2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) next;
            } else {
                aEUGCPlayerLayoutViewV2 = aEUGCPlayerLayoutViewV6;
            }
        }
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference5 = bVar.c;
        AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV7 = weakReference5 != null ? weakReference5.get() : null;
        if (aEUGCPlayerLayoutViewV2 == null) {
            if (aEUGCPlayerLayoutViewV7 == null || bVar.k(aEUGCPlayerLayoutViewV7)) {
                return;
            }
            bVar.o(aEUGCPlayerLayoutViewV7);
            bVar.c = null;
            return;
        }
        if (aEUGCPlayerLayoutViewV2 != aEUGCPlayerLayoutViewV7) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1215434661")) {
                iSurgeon6.surgeon$dispatch("-1215434661", new Object[]{bVar, aEUGCPlayerLayoutViewV2});
                return;
            }
            for (AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV8 : bVar.f()) {
                if (aEUGCPlayerLayoutViewV8 != aEUGCPlayerLayoutViewV2 && aEUGCPlayerLayoutViewV8.isPlaying()) {
                    bVar.o(aEUGCPlayerLayoutViewV8);
                }
            }
            if (!aEUGCPlayerLayoutViewV2.isPlaying()) {
                aEUGCPlayerLayoutViewV2.activeItem();
                aEUGCPlayerLayoutViewV2.onPlayRender();
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-399933606")) {
                iSurgeon7.surgeon$dispatch("-399933606", new Object[]{bVar, aEUGCPlayerLayoutViewV2});
            } else {
                aEUGCPlayerLayoutViewV2.getPlaybackSessionTracker().c(SystemClock.elapsedRealtime(), aEUGCPlayerLayoutViewV2.getCoverUrl());
            }
            bVar.c = new WeakReference<>(aEUGCPlayerLayoutViewV2);
            bVar.d = null;
            if (ky.b.a.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "AEPlayer", ": manager playExclusively"));
            }
        }
    }

    @Override // com.aliexpress.android.aesearch.common.ahe.widget.player.d
    public final void a(@NotNull AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414918656")) {
            iSurgeon.surgeon$dispatch("-414918656", new Object[]{this, aEUGCPlayerLayoutViewV2, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "22819316")) {
                iSurgeon2.surgeon$dispatch("22819316", new Object[]{this, aEUGCPlayerLayoutViewV2});
                return;
            }
            WeakReference<AEUGCPlayerLayoutViewV2> weakReference = this.e;
            if ((weakReference != null ? weakReference.get() : null) == aEUGCPlayerLayoutViewV2) {
                this.e = null;
            }
            r();
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1691136016")) {
            iSurgeon3.surgeon$dispatch("1691136016", new Object[]{this, aEUGCPlayerLayoutViewV2});
            return;
        }
        o(aEUGCPlayerLayoutViewV2);
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference2 = this.c;
        if ((weakReference2 != null ? weakReference2.get() : null) == aEUGCPlayerLayoutViewV2) {
            this.c = null;
        }
        this.e = new WeakReference<>(aEUGCPlayerLayoutViewV2);
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "AEPlayer", ": manager onUserPause"));
        }
    }

    @Override // com.aliexpress.android.aesearch.common.ahe.widget.player.d
    public final void b(@NotNull final AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-569912795")) {
            iSurgeon.surgeon$dispatch("-569912795", new Object[]{this, aEUGCPlayerLayoutViewV2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2083846418")) {
            iSurgeon2.surgeon$dispatch("2083846418", new Object[]{this, aEUGCPlayerLayoutViewV2});
            return;
        }
        j(aEUGCPlayerLayoutViewV2, "slot_detached");
        ArrayList arrayList = this.a;
        v.u(arrayList, new kv1.l<WeakReference<AEUGCPlayerLayoutViewV2>, Boolean>() { // from class: com.aliexpress.android.aesearch.common.ahe.widget.player.SearchVideoPlayManager$unregister$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final Boolean invoke(@NotNull WeakReference<AEUGCPlayerLayoutViewV2> weakReference) {
                boolean z = true;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "431499828")) {
                    return (Boolean) iSurgeon3.surgeon$dispatch("431499828", new Object[]{this, weakReference});
                }
                i.f(weakReference, "it");
                if (weakReference.get() != null && weakReference.get() != aEUGCPlayerLayoutViewV2) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference = this.c;
        if ((weakReference != null ? weakReference.get() : null) == aEUGCPlayerLayoutViewV2) {
            this.c = null;
        }
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference2 = this.d;
        if ((weakReference2 != null ? weakReference2.get() : null) == aEUGCPlayerLayoutViewV2) {
            this.d = null;
        }
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference3 = this.e;
        if ((weakReference3 != null ? weakReference3.get() : null) == aEUGCPlayerLayoutViewV2) {
            this.e = null;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("AEPlayer", ": ", "manager unregister, size=", sb);
            sbA.append(arrayList.size());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        r();
    }

    @Override // com.aliexpress.android.aesearch.common.ahe.widget.player.d
    public final void c(@NotNull AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738298665")) {
            iSurgeon.surgeon$dispatch("-738298665", new Object[]{this, aEUGCPlayerLayoutViewV2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1964606087")) {
            iSurgeon2.surgeon$dispatch("-1964606087", new Object[]{this, aEUGCPlayerLayoutViewV2});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "425951200");
        ArrayList arrayList = this.a;
        if (zSupport) {
            iSurgeon3.surgeon$dispatch("425951200", new Object[]{this});
        } else {
            v.u(arrayList, SearchVideoPlayManager$pruneDead$1.INSTANCE);
        }
        List<AEUGCPlayerLayoutViewV2> listF = f();
        if (!(listF instanceof Collection) || !listF.isEmpty()) {
            Iterator<T> it = listF.iterator();
            do {
                if (!it.hasNext()) {
                    arrayList.add(new WeakReference(aEUGCPlayerLayoutViewV2));
                    break;
                }
            } while (((AEUGCPlayerLayoutViewV2) it.next()) != aEUGCPlayerLayoutViewV2);
        } else {
            arrayList.add(new WeakReference(aEUGCPlayerLayoutViewV2));
            break;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("AEPlayer", ": ", "manager register, size=", sb);
            sbA.append(arrayList.size());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        r();
    }

    @Override // com.aliexpress.android.aesearch.common.ahe.widget.player.d
    public final void d(@NotNull AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028437774")) {
            iSurgeon.surgeon$dispatch("-1028437774", new Object[]{this, aEUGCPlayerLayoutViewV2});
        } else {
            j(aEUGCPlayerLayoutViewV2, "view_rebound");
        }
    }

    public final List<AEUGCPlayerLayoutViewV2> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867642348")) {
            return (List) iSurgeon.surgeon$dispatch("1867642348", new Object[]{this});
        }
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = (AEUGCPlayerLayoutViewV2) ((WeakReference) it.next()).get();
            if (aEUGCPlayerLayoutViewV2 != null) {
                arrayList2.add(aEUGCPlayerLayoutViewV2);
            }
        }
        return arrayList2;
    }

    public final void g(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1393268544")) {
            iSurgeon.surgeon$dispatch("-1393268544", new Object[]{this, recyclerView});
            return;
        }
        this.b = new WeakReference<>(recyclerView);
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "AEPlayer", ": manager attach viewport"));
        }
        r();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861220169")) {
            iSurgeon.surgeon$dispatch("1861220169", new Object[]{this});
            return;
        }
        i("coordinator_detached");
        p();
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.h.removeCallbacks(this.i);
        if (ky.b.a.b()) {
            System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "AEPlayer", ": manager detach viewport"));
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43648723")) {
            iSurgeon.surgeon$dispatch("-43648723", new Object[]{this, str});
            return;
        }
        Iterator<T> it = f().iterator();
        while (it.hasNext()) {
            j((AEUGCPlayerLayoutViewV2) it.next(), str);
        }
    }

    public final void j(AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1906687791")) {
            iSurgeon.surgeon$dispatch("-1906687791", new Object[]{this, aEUGCPlayerLayoutViewV2, str});
            return;
        }
        Map<String, String> mapA = aEUGCPlayerLayoutViewV2.getPlaybackSessionTracker().a(SystemClock.elapsedRealtime(), str);
        if (mapA == null) {
            return;
        }
        try {
            ke.i.u("product_video_play", mapA);
        } catch (Throwable unused) {
        }
    }

    public final boolean k(AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235792369")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-235792369", new Object[]{this, aEUGCPlayerLayoutViewV2})).booleanValue();
        }
        WeakReference<RecyclerView> weakReference = this.b;
        if (weakReference == null || (recyclerView = weakReference.get()) == null || aEUGCPlayerLayoutViewV2.getVisibility() == 8 || aEUGCPlayerLayoutViewV2.getHeight() <= 0) {
            return false;
        }
        View rootView = recyclerView.getRootView();
        int height = rootView != null ? rootView.getHeight() : 0;
        if (height <= 0) {
            return false;
        }
        int[] iArr = new int[2];
        aEUGCPlayerLayoutViewV2.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        recyclerView.getLocationInWindow(iArr2);
        int i = iArr[1];
        float f = height;
        return i >= Math.max(iArr2[1], (int) (0.1f * f)) && aEUGCPlayerLayoutViewV2.getHeight() + i <= Math.min(recyclerView.getHeight() + iArr2[1], (int) (f * 0.9f));
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097501807")) {
            iSurgeon.surgeon$dispatch("1097501807", new Object[]{this});
            return;
        }
        this.g = false;
        i("page_invisible");
        q();
        p();
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690958154")) {
            iSurgeon.surgeon$dispatch("690958154", new Object[]{this});
        } else {
            this.g = true;
            r();
        }
    }

    public final void n(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128711705")) {
            iSurgeon.surgeon$dispatch("-2128711705", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.f = z;
        if (z) {
            q();
        } else {
            r();
        }
    }

    public final void o(AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1369688058")) {
            iSurgeon.surgeon$dispatch("1369688058", new Object[]{this, aEUGCPlayerLayoutViewV2});
        } else {
            aEUGCPlayerLayoutViewV2.getPlaybackSessionTracker().b(SystemClock.elapsedRealtime());
            aEUGCPlayerLayoutViewV2.pause();
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449722287")) {
            iSurgeon.surgeon$dispatch("-1449722287", new Object[]{this});
            return;
        }
        for (AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 : f()) {
            if (aEUGCPlayerLayoutViewV2.isPlaying()) {
                o(aEUGCPlayerLayoutViewV2);
            }
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562785057")) {
            iSurgeon.surgeon$dispatch("562785057", new Object[]{this});
            return;
        }
        WeakReference<AEUGCPlayerLayoutViewV2> weakReference = this.c;
        AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2 = weakReference != null ? weakReference.get() : null;
        if (aEUGCPlayerLayoutViewV2 != null) {
            o(aEUGCPlayerLayoutViewV2);
            this.d = new WeakReference<>(aEUGCPlayerLayoutViewV2);
        }
        this.c = null;
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149374292")) {
            iSurgeon.surgeon$dispatch("-1149374292", new Object[]{this});
            return;
        }
        Handler handler = this.h;
        l lVar = this.i;
        handler.removeCallbacks(lVar);
        handler.post(lVar);
    }

    public final int s(AEUGCPlayerLayoutViewV2 aEUGCPlayerLayoutViewV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899514153")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1899514153", new Object[]{this, aEUGCPlayerLayoutViewV2})).intValue();
        }
        int[] iArr = new int[2];
        aEUGCPlayerLayoutViewV2.getLocationInWindow(iArr);
        return iArr[1];
    }
}
