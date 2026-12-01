package x30;

import android.os.Handler;
import android.os.Looper;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.k;
import com.aliexpress.android.globalhouyiadapter.view.PopLayerImageView;
import g40.g;
import g40.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ym.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ArrayList a = new ArrayList();
    public HashMap b = new HashMap();
    public k c = null;
    public WeakReference<PopLayerImageView> d;
    public WeakReference<PopLayerImageView> e;

    /* JADX INFO: renamed from: x30.a$a, reason: collision with other inner class name */
    public class RunnableC0229a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ g b;

        public RunnableC0229a(String str, g gVar) {
            this.a = str;
            this.b = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "302666237")) {
                iSurgeon.surgeon$dispatch("302666237", new Object[]{this});
                return;
            }
            a aVar = a.this;
            if (aVar.b == null) {
                aVar.b = new HashMap();
            }
            aVar.b.put(this.a, this.b);
        }
    }

    public static class b {
        public static final a a = new a();
    }

    public static a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1038550292") ? (a) iSurgeon.surgeon$dispatch("-1038550292", new Object[0]) : b.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    @Override // ym.b
    public final EventStatus U(xm.a aVar) {
        byte b2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761636313")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("-761636313", new Object[]{this, aVar});
        }
        if (aVar == null) {
            return EventStatus.FAIL;
        }
        String str = aVar.a;
        str.getClass();
        switch (str.hashCode()) {
            case -797024693:
                if (str.equals("AECartIslandPopoverViewDidShow")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
                break;
            case -422153378:
                if (str.equals("AECartIslandViewDidShow")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
                break;
            case 204215891:
                if (!str.equals("AEHomeCollectOrderPageShow")) {
                    b2 = -1;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                y30.f.c().e(true);
                f();
                g();
                break;
            case 1:
                y30.f.c().d(true);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2041549384")) {
                    iSurgeon2.surgeon$dispatch("-2041549384", new Object[]{this});
                } else {
                    y30.f.c().d(false);
                    HashMap map = this.b;
                    if (map != null && map.size() != 0) {
                        for (Map.Entry entry : this.b.entrySet()) {
                            if (entry.getValue() != null && !"snackBar".equals(entry.getKey())) {
                                try {
                                    h.j((g) entry.getValue(), 0);
                                    entry.setValue(null);
                                } catch (Exception e) {
                                    l.a("closeNoticeMessage", e);
                                }
                            }
                        }
                    }
                }
                g();
                break;
            case 2:
                y30.f.c().f(true);
                f();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1094908954")) {
                    iSurgeon3.surgeon$dispatch("-1094908954", new Object[]{this});
                } else {
                    y30.f.c().f(false);
                    k kVar = this.c;
                    if (kVar != null) {
                        try {
                            c40.h.h(k.D(kVar));
                            PopLayer.m().R(this.c);
                        } catch (Exception e2) {
                            l.a("closeDisplayedPoplayer", e2);
                        }
                        this.c = null;
                    }
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "40162192")) {
                    iSurgeon4.surgeon$dispatch("40162192", new Object[]{this});
                } else {
                    try {
                        WeakReference<PopLayerImageView> weakReference = this.d;
                        if (weakReference != null) {
                            PopLayerImageView popLayerImageView = weakReference.get();
                            if (popLayerImageView != null) {
                                popLayerImageView.close();
                            }
                            this.d.clear();
                            this.d = null;
                        }
                        WeakReference<PopLayerImageView> weakReference2 = this.e;
                        if (weakReference2 != null) {
                            PopLayerImageView popLayerImageView2 = weakReference2.get();
                            if (popLayerImageView2 != null) {
                                popLayerImageView2.close();
                            }
                            this.e.clear();
                            this.e = null;
                        }
                    } catch (Exception e3) {
                        l.a("closeAllImagePop", e3);
                    }
                }
                break;
        }
        return EventStatus.SUCCESS;
    }

    public final void a(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489288087")) {
            iSurgeon.surgeon$dispatch("-489288087", new Object[]{this, kVar});
        } else {
            if (kVar == null) {
                return;
            }
            this.c = kVar;
        }
    }

    public final void b(PopLayerImageView popLayerImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868017846")) {
            iSurgeon.surgeon$dispatch("-868017846", new Object[]{this, popLayerImageView});
        } else {
            this.e = new WeakReference<>(popLayerImageView);
        }
    }

    public final void c(PopLayerImageView popLayerImageView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418120054")) {
            iSurgeon.surgeon$dispatch("1418120054", new Object[]{this, popLayerImageView});
        } else {
            this.d = new WeakReference<>(popLayerImageView);
        }
    }

    public final void d(String str, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365066081")) {
            iSurgeon.surgeon$dispatch("-1365066081", new Object[]{this, str, gVar});
        } else {
            new Handler(Looper.getMainLooper()).post(new RunnableC0229a(str, gVar));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021104653")) {
            iSurgeon.surgeon$dispatch("2021104653", new Object[]{this});
            return;
        }
        if (this.b.size() > 0) {
            this.b.clear();
        }
        if (this.c != null) {
            this.c = null;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122594589")) {
            iSurgeon.surgeon$dispatch("2122594589", new Object[]{this});
            return;
        }
        y30.f.c().e(false);
        HashMap map = this.b;
        if (map == null || map.size() == 0) {
            return;
        }
        for (Map.Entry entry : this.b.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    h.j((g) entry.getValue(), 0);
                    entry.setValue(null);
                } catch (Exception e) {
                    l.a("closeAllMessage", e);
                }
            }
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805832666")) {
            iSurgeon.surgeon$dispatch("-805832666", new Object[]{this});
            return;
        }
        try {
            WeakReference<PopLayerImageView> weakReference = this.e;
            if (weakReference != null) {
                PopLayerImageView popLayerImageView = weakReference.get();
                if (popLayerImageView != null) {
                    popLayerImageView.close();
                }
                this.e.clear();
                this.e = null;
            }
        } catch (Exception e) {
            l.a("closeImageIconPop", e);
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708969483")) {
            iSurgeon.surgeon$dispatch("708969483", new Object[]{this});
            return;
        }
        j("AECartIslandPopoverViewDidShow", this);
        j("AECartIslandViewDidShow", this);
        j("AEHomeCollectOrderPageShow", this);
    }

    public final void j(String str, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994008777")) {
            iSurgeon.surgeon$dispatch("-1994008777", new Object[]{this, str, aVar});
            return;
        }
        vm.b bVar = new vm.b(str, aVar);
        this.a.add(bVar);
        vm.e.a().b(bVar);
    }
}
