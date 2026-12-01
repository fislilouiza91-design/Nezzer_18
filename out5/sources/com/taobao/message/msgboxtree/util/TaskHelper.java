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

    public static String getTaskName(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "525190928")) {
            return (String) iSurgeon.surgeon$dispatch("525190928", new Object[]{Integer.valueOf(i)});
        }
        String str = mTypeNameMap.get(Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = c.a(i, "taskType_");
        mTypeNameMap.put(Integer.valueOf(i), strA);
        return strA;
    }

    public static void setTaskInfo(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "73585481")) {
            iSurgeon.surgeon$dispatch("73585481", new Object[]{Integer.valueOf(i), str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = c.a(i, "taskType_");
        }
        mTypeNameMap.put(Integer.valueOf(i), str);
    }
}
