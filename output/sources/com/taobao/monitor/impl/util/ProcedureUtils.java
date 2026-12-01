package com.taobao.monitor.impl.util;

import android.text.TextUtils;
import com.taobao.monitor.procedure.IProcedure;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureUtils {
    public static void addPropertyIfGreaterZero(IProcedure iProcedure, String str, long j12) {
        if (iProcedure == null || TextUtils.isEmpty(str) || j12 <= 0) {
            return;
        }
        iProcedure.addProperty(str, Long.valueOf(j12));
    }

    public static void addPropertyIfNotNull(IProcedure iProcedure, String str, Object obj) {
        if (iProcedure == null || TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        iProcedure.addProperty(str, obj);
    }

    public static void addPropertyIfNotNullStr(IProcedure iProcedure, String str, Object obj) {
        if (iProcedure == null || TextUtils.isEmpty(str) || obj == null || TextUtils.isEmpty(obj.toString())) {
            return;
        }
        iProcedure.addProperty(str, obj);
    }

    public static void addStageIfGreaterZero(IProcedure iProcedure, String str, long j12) {
        if (iProcedure == null || TextUtils.isEmpty(str) || j12 <= 0) {
            return;
        }
        iProcedure.stage(str, j12);
    }
}
