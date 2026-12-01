package com.ahe.android.hybridengine.animation;

import com.ahe.jscore.sdk.util.TypeUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Float[] a(@NotNull JSONArray jSONArray) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708654944")) {
            return (Float[]) iSurgeon.surgeon$dispatch("708654944", new Object[]{jSONArray});
        }
        int size = jSONArray.size();
        Float[] fArr = new Float[size];
        if (size > 0) {
            while (true) {
                int i11 = i10 + 1;
                fArr[i10] = Float.valueOf(TypeUtil.INSTANCE.getFloat(jSONArray.get(i10), 0.0f));
                if (i11 >= size) {
                    break;
                }
                i10 = i11;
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
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                numArr[i10] = Integer.valueOf(TypeUtil.INSTANCE.getInt(jSONArray.get(i10), 0));
                if (i11 >= size) {
                    break;
                }
                i10 = i11;
            }
        }
        return numArr;
    }

    @NotNull
    public static final String[] c(@NotNull JSONArray jSONArray) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893672918")) {
            return (String[]) iSurgeon.surgeon$dispatch("-1893672918", new Object[]{jSONArray});
        }
        int size = jSONArray.size();
        String[] strArr = new String[size];
        if (size > 0) {
            while (true) {
                int i11 = i10 + 1;
                strArr[i10] = TypeUtil.INSTANCE.getString(jSONArray.get(i10), CodeInputView.EMPTY_TEXT);
                if (i11 >= size) {
                    break;
                }
                i10 = i11;
            }
        }
        return strArr;
    }
}
