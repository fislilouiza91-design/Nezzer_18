package c30;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ConcurrentHashMap a;
    public int b;

    public static class a {
        public static final b a;

        static {
            b bVar = new b();
            bVar.a = new ConcurrentHashMap();
            bVar.b = 3;
            a = bVar;
        }
    }

    public static c30.a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018062724")) {
            return (c30.a) iSurgeon.surgeon$dispatch("1018062724", new Object[0]);
        }
        return !PopLayer.m().x() ? c.a() : a.a;
    }

    @Override // c30.a
    public final void onJumpPagePause(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43478778")) {
            iSurgeon.surgeon$dispatch("-43478778", new Object[]{this, str});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        try {
            Iterator it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                n30.b bVar = (n30.b) concurrentHashMap.get((String) it.next());
                if (bVar != null && !TextUtils.isEmpty(bVar.L) && bVar.L.equals(str) && bVar.K) {
                    int i = bVar.H;
                    if (i == 1) {
                        bVar.B = (SystemClock.elapsedRealtime() - bVar.J) + bVar.B;
                    } else if (i == 2) {
                        bVar.C = (SystemClock.elapsedRealtime() - bVar.J) + bVar.C;
                    } else if (i == 3) {
                        bVar.D = (SystemClock.elapsedRealtime() - bVar.J) + bVar.D;
                    } else if (i == 4) {
                        bVar.E = (SystemClock.elapsedRealtime() - bVar.J) + bVar.E;
                    } else if (i == 5) {
                        bVar.F = (SystemClock.elapsedRealtime() - bVar.J) + bVar.F;
                    } else if (i == 6) {
                        bVar.G = (SystemClock.elapsedRealtime() - bVar.J) + bVar.G;
                    }
                    bVar.K = false;
                    f.f("onJumpPagePause.jumpModule=%s", bVar);
                }
            }
        } catch (Throwable th) {
            f.h("JumpInfoManager.onPagePause.error.", th);
        }
    }

    @Override // c30.a
    public final void onJumpPageResume(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027163733")) {
            iSurgeon.surgeon$dispatch("2027163733", new Object[]{this, str});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.a;
        try {
            Iterator it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                n30.b bVar = (n30.b) concurrentHashMap.get((String) it.next());
                if (bVar != null && !TextUtils.isEmpty(bVar.L) && bVar.L.equals(str) && !bVar.K) {
                    bVar.J = SystemClock.elapsedRealtime();
                    bVar.K = true;
                    f.f("onJumpPageResume.jumpModule=%s", bVar);
                }
            }
        } catch (Throwable th) {
            f.h("JumpInfoManager.onPageResume.error.", th);
        }
    }

    @Override // c30.a
    public final void startJump(BaseConfigItem baseConfigItem, Event event, String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275449905")) {
            iSurgeon.surgeon$dispatch("-1275449905", new Object[]{this, baseConfigItem, event, str, Integer.valueOf(i)});
            return;
        }
        if (baseConfigItem == null || event == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(baseConfigItem.indexID)) {
                return;
            }
            this.a.put(baseConfigItem.indexID, new n30.b(baseConfigItem, event, str, i));
        } catch (Throwable th) {
            f.h("JumpInfoManager.startJump.error.", th);
        }
    }

    @Override // c30.a
    public final void updateJumpInfo(String str, String str2, String str3) {
        int i = 2;
        int i2 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "82911853")) {
            iSurgeon.surgeon$dispatch("82911853", new Object[]{this, str, str2, str3});
            return;
        }
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = this.a;
            Iterator it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                n30.b bVar = (n30.b) concurrentHashMap.get((String) it.next());
                if (bVar != null) {
                    int i3 = bVar.H + i2;
                    bVar.H = i3;
                    bVar.L = str3;
                    if (i3 == i2) {
                        bVar.o = str;
                        bVar.n = str2;
                    } else if (i3 == i) {
                        bVar.q = str;
                        bVar.p = str2;
                        if (bVar.K) {
                            bVar.B = (SystemClock.elapsedRealtime() - bVar.J) + bVar.B;
                        }
                    } else if (i3 == 3) {
                        bVar.s = str;
                        bVar.r = str2;
                        if (bVar.K) {
                            bVar.C = (SystemClock.elapsedRealtime() - bVar.J) + bVar.C;
                        }
                    } else if (i3 == 4) {
                        bVar.u = str;
                        bVar.t = str2;
                        if (bVar.K) {
                            bVar.D = (SystemClock.elapsedRealtime() - bVar.J) + bVar.D;
                        }
                    } else if (i3 == 5) {
                        bVar.w = str;
                        bVar.v = str2;
                        if (bVar.K) {
                            bVar.E = (SystemClock.elapsedRealtime() - bVar.J) + bVar.E;
                        }
                    } else if (i3 == 6) {
                        bVar.y = str;
                        bVar.x = str2;
                        if (bVar.K) {
                            bVar.F = (SystemClock.elapsedRealtime() - bVar.J) + bVar.F;
                        }
                    } else if (i3 == 7) {
                        bVar.A = str;
                        bVar.z = str2;
                        if (bVar.K) {
                            bVar.G = (SystemClock.elapsedRealtime() - bVar.J) + bVar.G;
                        }
                    }
                    bVar.J = SystemClock.elapsedRealtime();
                    bVar.K = true;
                    int i4 = bVar.H;
                    int i5 = this.b;
                    if (i4 == i5) {
                        f.f("onJumpPageResume.trackJumpLose=%s.jumpPageMaxCount=%s", bVar, Integer.valueOf(i5));
                        l30.c.c(bVar);
                        it.remove();
                    }
                    i = 2;
                    i2 = 1;
                }
            }
        } catch (Throwable th) {
            f.h("JumpInfoManager.updateJumpInfo.error.", th);
        }
    }
}
