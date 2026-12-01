package com.aliexpress.sky.user.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public static String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1919935601") ? (String) iSurgeon.surgeon$dispatch("1919935601", new Object[]{str}) : dm.h.d(str);
    }

    public static Map b(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968092194")) {
            return (Map) iSurgeon.surgeon$dispatch("-1968092194", new Object[]{TLogEventConst.PARAM_ERR_CODE, str, TLogEventConst.PARAM_ERR_MSG, obj});
        }
        Map mapC = c(TLogEventConst.PARAM_ERR_CODE, str);
        mapC.put(TLogEventConst.PARAM_ERR_MSG, obj);
        return mapC;
    }

    public static Map c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1578241626") ? (Map) iSurgeon.surgeon$dispatch("-1578241626", new Object[]{str, str2}) : androidx.appcompat.widget.k.b(str, str2);
    }

    public static Map d(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620369386")) {
            return (Map) iSurgeon.surgeon$dispatch("-620369386", new Object[]{TLogEventConst.PARAM_ERR_CODE, str, TLogEventConst.PARAM_ERR_MSG, obj, BaseMonitor.COUNT_POINT_RESEND, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES});
        }
        Map mapB = b(obj, str);
        mapB.put(BaseMonitor.COUNT_POINT_RESEND, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return mapB;
    }

    public static void e(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-856858999")) {
            iSurgeon.surgeon$dispatch("-856858999", new Object[]{str, str2, map});
        } else {
            aj1.j.d(str, str2, map);
        }
    }

    public static void f(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030265069")) {
            iSurgeon.surgeon$dispatch("-2030265069", new Object[]{str, map});
        } else {
            aj1.j.d("Sky", str, map);
        }
    }

    public static void g(String str, String str2, String str3, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829504584")) {
            iSurgeon.surgeon$dispatch("-1829504584", new Object[]{str, str2, str3, map});
        } else {
            aj1.j.h(str, str2, str3, map);
        }
    }

    public static void h(String str, String str2, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "706213378")) {
            iSurgeon.surgeon$dispatch("706213378", new Object[]{str, str2, map});
        } else {
            aj1.j.i(str, str2, map);
        }
    }

    public static void i(LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1840074956")) {
            iSurgeon.surgeon$dispatch("1840074956", new Object[]{"ip_confirm_dialog", linkedHashMap});
        } else {
            aj1.j.i("Sky", "ip_confirm_dialog", linkedHashMap);
        }
    }

    public static void j(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103731049")) {
            iSurgeon.surgeon$dispatch("-103731049", new Object[]{skyBaseTrackFragment, Boolean.FALSE});
            return;
        }
        q61.i iVarI = com.aliexpress.sky.user.manager.c0.g().i();
        if (iVarI != null) {
            iVarI.d(skyBaseTrackFragment);
        }
    }

    public static void k(SkyBaseTrackFragment skyBaseTrackFragment, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530305968")) {
            iSurgeon.surgeon$dispatch("530305968", new Object[]{skyBaseTrackFragment, Boolean.FALSE, map});
            return;
        }
        q61.i iVarI = com.aliexpress.sky.user.manager.c0.g().i();
        if (iVarI != null) {
            iVarI.h(skyBaseTrackFragment, map);
        }
    }

    public static void l(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915504532")) {
            iSurgeon.surgeon$dispatch("915504532", new Object[]{skyBaseTrackFragment, Boolean.FALSE});
            return;
        }
        q61.i iVarI = com.aliexpress.sky.user.manager.c0.g().i();
        if (iVarI != null) {
            iVarI.g(skyBaseTrackFragment);
        }
    }

    public static void m(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854363362")) {
            iSurgeon.surgeon$dispatch("854363362", new Object[]{str, str2});
        } else {
            aj1.j.c(str, str2, null);
        }
    }

    public static void n(String str, String str2, String str3, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133593639")) {
            iSurgeon.surgeon$dispatch("-1133593639", new Object[]{str, str2, str3, map});
        } else {
            aj1.j.b(str, str2, str3, map);
        }
    }

    public static void o(String str, String str2, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939634275")) {
            iSurgeon.surgeon$dispatch("939634275", new Object[]{str, str2, map});
        } else {
            aj1.j.c(str, str2, map);
        }
    }
}
