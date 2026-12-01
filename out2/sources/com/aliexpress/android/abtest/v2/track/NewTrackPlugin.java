package com.aliexpress.android.abtest.v2.track;

import bl.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTPageHitHelper;
import com.ut.mini.module.plugin.UTPlugin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NewTrackPlugin extends UTPlugin implements UTPageHitHelper.PageChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final int[] b = {2101, SecExceptionCode.SEC_ERROR_LBSRISK_INVALID_PARAM, 2001, 19999};

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-268150829")) {
                iSurgeon.surgeon$dispatch("-268150829", new Object[]{this});
                return;
            }
            try {
                NewTrackPlugin newTrackPlugin = new NewTrackPlugin();
                UTAnalytics.getInstance().registerPlugin(newTrackPlugin);
                UTPageHitHelper.addPageChangerListener(newTrackPlugin);
            } catch (Throwable unused) {
            }
        }
    }

    public final String a(String str) {
        Set set;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091694328")) {
            return (String) iSurgeon.surgeon$dispatch("-1091694328", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1207654967")) {
            set = (Set) iSurgeon2.surgeon$dispatch("1207654967", new Object[]{this, str});
        } else {
            Map<String, Set<NewExperimentTrack>> mapB = NewAbTrackManager.a.b();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "300467492")) {
                str = (String) iSurgeon3.surgeon$dispatch("300467492", new Object[]{this, str});
            }
            set = mapB.get(str);
            if (set == null || set.isEmpty()) {
                set = EmptySet.INSTANCE;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String abTrackId = ((NewExperimentTrack) obj).getAbTrackId();
            if (abTrackId != null && (!w.E(abTrackId))) {
                arrayList.add(obj);
            }
        }
        return y.N(arrayList, ".", (String) null, (String) null, new l<NewExperimentTrack, CharSequence>() { // from class: com.aliexpress.android.abtest.v2.track.NewTrackPlugin$getTrackId$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull NewExperimentTrack newExperimentTrack) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-955407838")) {
                    return (CharSequence) iSurgeon4.surgeon$dispatch("-955407838", new Object[]{this, newExperimentTrack});
                }
                i.f(newExperimentTrack, "it");
                String abTrackId2 = newExperimentTrack.getAbTrackId();
                i.c(abTrackId2);
                return abTrackId2;
            }
        }, 30);
    }

    public final Map b(String str, int i, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1530422693")) {
            return (Map) iSurgeon.surgeon$dispatch("-1530422693", new Object[]{this, Integer.valueOf(i), str, map});
        }
        HashMap map2 = new HashMap();
        try {
            int[] iArr = b;
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    i2 = -1;
                    break;
                }
                if (i == iArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                String strA = a(str);
                if (!w.E(strA)) {
                    String strC = NewAbTrackManager.a.c(strA, i, map);
                    map2.put("utparam-cnt", strC);
                    if (i == 2001) {
                        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(strC);
                    }
                    try {
                        b bVar = b.m;
                        bVar.k = str;
                        bVar.l = strC;
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                    map2.toString();
                }
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return map2;
    }

    @NotNull
    public final int[] getAttentionEventIds() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1857093812") ? (int[]) iSurgeon.surgeon$dispatch("-1857093812", new Object[]{this}) : b;
    }

    @NotNull
    public final Map<String, String> onEventDispatch(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1601542475") ? (Map) iSurgeon.surgeon$dispatch("-1601542475", new Object[]{this, str, Integer.valueOf(i), str2, str3, str4}) : b(str, i, null);
    }

    public final void onPageAppear(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834270615")) {
            iSurgeon.surgeon$dispatch("1834270615", new Object[]{this, obj});
        }
    }

    public final void onPageDisAppear(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127038547")) {
            iSurgeon.surgeon$dispatch("2127038547", new Object[]{this, obj});
        } else {
            i.f(obj, "o");
        }
    }

    @NotNull
    public final Map<String, String> onEventDispatch(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520813690") ? (Map) iSurgeon.surgeon$dispatch("520813690", new Object[]{this, str, Integer.valueOf(i), str2, str3, str4, map}) : b(str, i, map);
    }
}
