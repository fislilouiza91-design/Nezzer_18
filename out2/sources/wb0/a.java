package wb0;

import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.h;
import java.util.HashMap;
import java.util.Map;
import ke.f;
import ke.g;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    public static void a(AHERuntimeContext aHERuntimeContext, String str, String str2, String str3, Object obj) {
        Map map;
        String strValueOf;
        f fVarA;
        g spmTracker;
        byte b = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041488282")) {
            iSurgeon.surgeon$dispatch("-2041488282", new Object[]{aHERuntimeContext, str, str2, str3, obj});
        }
        if (aHERuntimeContext == null || TextUtils.isEmpty(str)) {
            return;
        }
        String str4 = InitSecurityBridge.BLANK_STRING;
        Map map2 = null;
        try {
            map = (Map) JSON.parseObject(JSON.toJSONString(obj), HashMap.class);
            try {
                strValueOf = (String) map.get("spm-cnt");
                try {
                    for (String str5 : map.keySet()) {
                        Object obj2 = map.get(str5);
                        if (obj2 != null && !(obj2 instanceof String)) {
                            map.put(str5, String.valueOf(map.get(str5)));
                        }
                    }
                    if (aHERuntimeContext.a0() instanceof com.aliexpress.component.ahe.event.a) {
                        map.putAll(((com.aliexpress.component.ahe.event.a) aHERuntimeContext.a0()).d());
                    }
                } catch (Exception unused) {
                    str4 = strValueOf;
                    map2 = map;
                    map = map2;
                    strValueOf = str4;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
        }
        str.getClass();
        switch (str.hashCode()) {
            case 1538176:
                if (str.equals("2101")) {
                    b = 0;
                } else {
                    b = -1;
                }
                break;
            case 1539137:
                if (str.equals("2201")) {
                    b = 1;
                } else {
                    b = -1;
                }
                break;
            case 47007217:
                if (!str.equals("19999")) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                View viewK = aHERuntimeContext.K();
                if (viewK != null) {
                    if (TextUtils.isEmpty(strValueOf)) {
                        Object tag = viewK.getTag(2131362113);
                        if (tag instanceof String) {
                            strValueOf = String.valueOf(tag);
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf) && (fVarA = g.a(h.c(aHERuntimeContext))) != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                        spmTracker.g(String.valueOf(strValueOf));
                    }
                }
                i.F(str2, str3, map);
                break;
            case 1:
                if (TextUtils.isEmpty(str2)) {
                    i.g(str3, map);
                } else {
                    i.f(str2, str3, map);
                }
                break;
            case 2:
                i.u(str3, map);
                break;
        }
    }
}
