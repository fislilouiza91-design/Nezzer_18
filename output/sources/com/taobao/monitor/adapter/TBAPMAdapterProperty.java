package com.taobao.monitor.adapter;

import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBAPMAdapterProperty {
    private static final Map<String, Object> mPendingProperties = new HashMap();
    private static boolean isPendingState = true;

    public static void abtestTraceIds(String str) {
        ProcedureGlobal.instance().setAbTestTraceIds(str);
    }

    public static synchronized void onProperty(String str, Object obj) {
        try {
            if (isPendingState) {
                mPendingProperties.put(str, obj);
            } else {
                ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty(str, obj);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void transferPendingTasks() {
        try {
            if (isPendingState) {
                isPendingState = false;
                for (Map.Entry<String, Object> entry : mPendingProperties.entrySet()) {
                    ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty(entry.getKey(), entry.getValue());
                }
                mPendingProperties.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
