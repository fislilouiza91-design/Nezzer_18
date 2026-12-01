package com.aliexpress.component.ahe.event;

import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Map<String, String> a(View view, String str, Object[] objArr, Map<String, String> map, boolean z, int i) {
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859847176")) {
            return (Map) iSurgeon.surgeon$dispatch("-1859847176", new Object[]{view, str, objArr, map, Boolean.valueOf(z), Integer.valueOf(i)});
        }
        String string2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map2 = new HashMap(map);
        map2.put("spm-cnt", str);
        Object tag = view.getTag(2131362114);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1041085335")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1041085335", new Object[]{tag});
        } else {
            string = tag != null ? tag.toString() : null;
        }
        Object tag2 = view.getTag(2131362115);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1041085335")) {
            string2 = (String) iSurgeon3.surgeon$dispatch("-1041085335", new Object[]{tag2});
        } else if (tag2 != null) {
            string2 = tag2.toString();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "909436827")) {
            iSurgeon4.surgeon$dispatch("909436827", new Object[]{string, string2, map2});
        } else {
            if (string != null) {
                map2.put("floorspmc", string);
            }
            if (string2 != null) {
                map2.put("floorspmd", string2);
            }
        }
        while (true) {
            int i2 = i + 1;
            if (i2 >= objArr.length) {
                map2.put("isFromCache", String.valueOf(z));
                return map2;
            }
            Object obj2 = objArr[i];
            if ((obj2 instanceof String) && (obj = objArr[i2]) != null) {
                map2.put((String) obj2, obj.toString());
            }
            i += 2;
        }
    }

    public static int b(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390625367")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-390625367", new Object[]{aHERuntimeContext})).intValue();
        }
        AHERootView aHERootViewT = aHERuntimeContext.T();
        if (aHERootViewT != null) {
            return aHERootViewT.getPosition();
        }
        return -1;
    }

    public static ke.f c(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995325784")) {
            return (ke.f) iSurgeon.surgeon$dispatch("-995325784", new Object[]{aHERuntimeContext});
        }
        ke.f fVarC = pb0.a.c(aHERuntimeContext);
        if (fVarC == null) {
            r0 r0VarA0 = aHERuntimeContext.a0();
            if (r0VarA0 instanceof a) {
                return ((a) r0VarA0).b();
            }
        }
        return fVarC;
    }
}
