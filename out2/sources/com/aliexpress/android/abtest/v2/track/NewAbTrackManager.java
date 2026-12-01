package com.aliexpress.android.abtest.v2.track;

import android.text.TextUtils;
import bu.a;
import bu.b;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.v2.model.NewExperimentItem;
import com.aliexpress.android.abtest.v2.model.NewExperimentResult;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NewAbTrackManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final NewAbTrackManager a = new NewAbTrackManager();

    @NotNull
    public static final ConcurrentHashMap<String, NewExperimentItem> b = new ConcurrentHashMap<>();

    @NotNull
    public static final ConcurrentHashMap<String, Set<NewExperimentTrack>> c = new ConcurrentHashMap<>();

    public final void a(@Nullable NewExperimentItem newExperimentItem) {
        NewExperimentResult newExperimentResult;
        List<String> list;
        NewExperimentTrack newExperimentTrack;
        NewExperimentTrack newExperimentTrack2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-700154686")) {
            iSurgeon.surgeon$dispatch("-700154686", new Object[]{this, newExperimentItem, null});
            return;
        }
        String string = Long.valueOf(newExperimentItem.id).toString();
        NewExperimentResult newExperimentResult2 = newExperimentItem.result;
        if (string == null || w.E(string) || newExperimentResult2 == null) {
            b.d("NewAbTrackManager", "添加已激活的实验分组失败, activateGroup is null or key is null");
            return;
        }
        b.d("NewAbTrackManager", i.l(Long.valueOf(newExperimentItem.id), "添加已激活的实验分组, experimentKey="));
        ConcurrentHashMap<String, NewExperimentItem> concurrentHashMap = b;
        NewExperimentItem newExperimentItem2 = concurrentHashMap.get(string);
        boolean z = (newExperimentItem2 == null || (newExperimentResult = newExperimentItem2.result) == null || newExperimentResult.releaseId != newExperimentResult2.releaseId) ? false : true;
        NewExperimentResult newExperimentResult3 = newExperimentItem.result;
        if (newExperimentResult3 != null && (newExperimentTrack2 = newExperimentResult3.track) != null) {
            newExperimentTrack2.setAbTrackId(newExperimentResult2.releaseId, newExperimentResult2.bucketId);
        }
        if (!z) {
            concurrentHashMap.put(string, newExperimentItem);
            NewExperimentResult newExperimentResult4 = newExperimentItem.result;
            String abTrackId = (newExperimentResult4 == null || (newExperimentTrack = newExperimentResult4.track) == null) ? null : newExperimentTrack.getAbTrackId();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-485420403")) {
                iSurgeon2.surgeon$dispatch("-485420403", new Object[]{this, abTrackId, null});
            } else if (abTrackId != null) {
                w.E(abTrackId);
            }
        }
        NewExperimentTrack newExperimentTrack3 = newExperimentResult2.track;
        if (newExperimentTrack3 == null || (list = newExperimentTrack3.pageNames) == null) {
            return;
        }
        for (String str : list) {
            ConcurrentHashMap<String, Set<NewExperimentTrack>> concurrentHashMap2 = c;
            Set<NewExperimentTrack> set = concurrentHashMap2.get(str);
            if (set == null) {
                i.e(str, "pageName");
                concurrentHashMap2.put(str, o0.e(newExperimentTrack3));
            } else {
                Set<NewExperimentTrack> setL0 = y.l0(set);
                setL0.add(newExperimentTrack3);
                i.e(str, "pageName");
                concurrentHashMap2.put(str, setL0);
            }
        }
    }

    @NotNull
    public final Map<String, Set<NewExperimentTrack>> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-785452059") ? (Map) iSurgeon.surgeon$dispatch("-785452059", new Object[]{this}) : c;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0080  */
    @Nullable
    public final String c(@NotNull String str, int i, @Nullable Map<String, String> map) {
        Map map2;
        String str2;
        List listF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367380724")) {
            return (String) iSurgeon.surgeon$dispatch("-1367380724", new Object[]{this, str, Integer.valueOf(i), map});
        }
        i.f(str, "trackId");
        if (map != null) {
            String strDecode = map.get("utparam-cnt");
            if (TextUtils.isEmpty(strDecode)) {
                map2 = null;
            } else {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-434170737")) {
                    strDecode = (String) iSurgeon2.surgeon$dispatch("-434170737", new Object[]{this, strDecode, Integer.valueOf(i)});
                } else if (i == 2001 && strDecode != null) {
                    try {
                        if (w.u(strDecode, "aliabtest", false)) {
                            strDecode = URLDecoder.decode(strDecode, "utf-8");
                        }
                    } catch (Exception unused) {
                    }
                }
                map2 = (Map) a.a(strDecode, new TypeReference<Map<String, ? extends String>>() { // from class: com.aliexpress.android.abtest.v2.track.NewAbTrackManager$getTrackUtParam$1
                }.getType());
            }
        } else {
            map2 = null;
        }
        if (map2 == null) {
            map2 = new HashMap();
        } else if (!TextUtils.isEmpty(str) && (str2 = (String) map2.get("utabtest")) != null && (!w.E(str2))) {
            StringBuilder sb = new StringBuilder(str2);
            List listM = w.M(str, new String[]{"."}, 0, 6);
            if (!listM.isEmpty()) {
                ListIterator listIterator = listM.listIterator(listM.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listF0 = EmptyList.INSTANCE;
                        break;
                    }
                    if (((String) listIterator.previous()).length() != 0) {
                        listF0 = y.f0(listM, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listF0 = EmptyList.INSTANCE;
                break;
            }
            Object[] array = listF0.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i2 = 0;
            while (i2 < length) {
                String str3 = strArr[i2];
                i2++;
                if (!w.u(str2, str3, false)) {
                    sb.append(str3);
                    sb.append(".");
                }
            }
            str = sb.deleteCharAt(sb.length() - 1).toString();
            i.e(str, "result.deleteCharAt(result.length - 1).toString()");
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put("utabtest", str);
        }
        return a.b(map2);
    }
}
