package com.ahe.android.hybridengine.animation;

import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Float[] a(@NotNull JSONArray jSONArray) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708654944")) {
            return (Float[]) iSurgeon.surgeon$dispatch("708654944", new Object[]{jSONArray});
        }
        int size = jSONArray.size();
        Float[] fArr = new Float[size];
        if (size > 0) {
            while (true) {
                int i13 = i12 + 1;
                fArr[i12] = Float.valueOf(TypeUtil.INSTANCE.getFloat(jSONArray.get(i12), 0.0f));
                if (i13 >= size) {
                    break;
                }
                i12 = i13;
            }
        }
        return fArr;
    }

    @NotNull
    public static final Integer[] b(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095689355")) {
            return (Integer[]) iSurgeon.surgeon$dispatch("1095689355", new Object[]{jSONArray});
        }
        int size = jSONArray.size();
        Integer[] numArr = new Integer[size];
        if (size > 0) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                numArr[i12] = Integer.valueOf(TypeUtil.INSTANCE.getInt(jSONArray.get(i12), 0));
                if (i13 >= size) {
                    break;
                }
                i12 = i13;
            }
        }
        return numArr;
    }

    @NotNull
    public static final String[] c(@NotNull JSONArray jSONArray) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893672918")) {
            return (String[]) iSurgeon.surgeon$dispatch("-1893672918", new Object[]{jSONArray});
        }
        int size = jSONArray.size();
        String[] strArr = new String[size];
        if (size > 0) {
            while (true) {
                int i13 = i12 + 1;
                strArr[i12] = TypeUtil.INSTANCE.getString(jSONArray.get(i12), "");
                if (i13 >= size) {
                    break;
                }
                i12 = i13;
            }
        }
        return strArr;
    }
}
