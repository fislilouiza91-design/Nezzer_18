package com.taobao.message.msgboxtree.util;

import android.text.TextUtils;
import androidx.appcompat.view.menu.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static Map<Integer, String> mTypeNameMap = new ConcurrentHashMap();

    public static String getTaskName(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525190928")) {
            return (String) iSurgeon.surgeon$dispatch("525190928", new Object[]{Integer.valueOf(i12)});
        }
        String str = mTypeNameMap.get(Integer.valueOf(i12));
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = c.a(i12, "taskType_");
        mTypeNameMap.put(Integer.valueOf(i12), strA);
        return strA;
    }

    public static void setTaskInfo(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73585481")) {
            iSurgeon.surgeon$dispatch("73585481", new Object[]{Integer.valueOf(i12), str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c.a(i12, "taskType_");
        }
        mTypeNameMap.put(Integer.valueOf(i12), str);
    }
}
