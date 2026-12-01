package com.taobao.android.tcrash.utils;

import android.os.Process;
import android.text.TextUtils;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ThreadHelperUtils {
    private static Method READ_PROC_FILE;
    private static final int[] PROCESS_STATS_FORMAT_NAME = {4128};
    private static final int PID = Process.myPid();
    private static final File PROCESS_FILE = new File("/proc/" + Process.myPid() + "/task/");

    public static class ThreadInfo {
        private final String mThreadName;
        private final int mTid;

        public ThreadInfo(int i12, String str) {
            this.mThreadName = str;
            this.mTid = i12;
        }

        public String getThreadName() {
            return this.mThreadName;
        }

        public int getTid() {
            return this.mTid;
        }
    }

    static {
        try {
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            READ_PROC_FILE = method;
            method.setAccessible(true);
        } catch (Exception unused) {
        }
    }

    private static String delNumberInString(String str) {
        StringBuilder sb2 = new StringBuilder();
        boolean z12 = false;
        for (char c12 : str.toCharArray()) {
            if (c12 < '0' || c12 > '9') {
                sb2.append(c12);
                z12 = false;
            } else {
                if (!z12) {
                    sb2.append("x");
                }
                z12 = true;
            }
        }
        return sb2.toString();
    }

    private static String getLongName(String str, String str2) {
        return str.length() > str2.length() ? str : str2;
    }

    public static String getThreads2String() {
        try {
            List<ThreadInfo> listThreadInfos = threadInfos();
            HashMap map = new HashMap();
            Iterator<ThreadInfo> it = listThreadInfos.iterator();
            while (it.hasNext()) {
                String strDelNumberInString = delNumberInString(it.next().getThreadName());
                Integer num = (Integer) map.get(strDelNumberInString);
                if (num == null) {
                    map.put(strDelNumberInString, 1);
                } else {
                    map.put(strDelNumberInString, Integer.valueOf(num.intValue() + 1));
                }
            }
            ArrayList arrayList = new ArrayList(map.entrySet());
            Collections.sort(arrayList, new c());
            return arrayList.toString();
        } catch (Throwable th2) {
            Logger.printThrowable(th2);
            return "exception";
        }
    }

    private static int getTid(String str) {
        if (str == null) {
            return -1;
        }
        int iLastIndexOf = str.lastIndexOf("\\.");
        if (iLastIndexOf != -1) {
            str = str.substring(iLastIndexOf + 1);
        }
        return Integer.valueOf(str).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getThreads2String$0(Map.Entry entry, Map.Entry entry2) {
        return ((Integer) entry2.getValue()).compareTo((Integer) entry.getValue());
    }

    private static String loadThreadNameByComm(int i12) {
        try {
            String string = FileUtils.readString(new File("/proc/" + PID + "/task/" + i12 + "/comm"));
            return string != null ? string.trim() : "";
        } catch (Throwable th2) {
            Logger.printThrowable(th2);
            return "";
        }
    }

    private static String loadThreadNameByProc(int i12) {
        String[] strArr = new String[1];
        try {
            READ_PROC_FILE.invoke(null, "/proc/" + PID + "/task/" + i12 + "/comm", PROCESS_STATS_FORMAT_NAME, strArr, null, null);
        } catch (Exception e12) {
            Logger.printThrowable(e12);
        }
        StringBuilder sb2 = new StringBuilder();
        String str = strArr[0];
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str.trim());
        }
        return sb2.toString();
    }

    private static List<ThreadInfo> threadInfos() {
        String[] list;
        ArrayList arrayList = new ArrayList();
        try {
            File file = PROCESS_FILE;
            if (file.isDirectory() && (list = file.list()) != null) {
                for (String str : list) {
                    int tid = getTid(str);
                    arrayList.add(new ThreadInfo(tid, tid != -1 ? getLongName(loadThreadNameByProc(tid), loadThreadNameByComm(tid)) : ""));
                }
            }
        } catch (Exception e12) {
            Logger.printThrowable(e12);
        }
        return arrayList;
    }
}
