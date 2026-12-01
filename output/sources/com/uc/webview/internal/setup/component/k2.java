package com.uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class k2 {
    public static void a(long j12) {
        long jCurrentTimeMillis = System.currentTimeMillis() + j12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jCurrentTimeMillis);
        String.format("%02d:%02d:%02d.%03d", Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)), Integer.valueOf(calendar.get(14)));
    }

    public static String a(ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder();
        if (arrayList == null) {
            sb2.append("null");
        } else if (arrayList.isEmpty()) {
            sb2.append("empty");
        } else {
            sb2.append("[");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            if (sb2.length() > 2) {
                sb2.setLength(sb2.length() - 2);
            }
            sb2.append("]");
        }
        return sb2.toString();
    }

    public static int a(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.isEmpty(str2)) {
            return 1;
        }
        if (str.equals(str2)) {
            return 0;
        }
        try {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            if (strArrSplit.length >= 3 && strArrSplit2.length >= 3) {
                for (int i12 = 0; i12 < 4; i12++) {
                    int i13 = Integer.parseInt(strArrSplit[i12]);
                    int i14 = Integer.parseInt(strArrSplit2[i12]);
                    if (i13 > i14) {
                        return 1;
                    }
                    if (i13 < i14) {
                        return -1;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static long a(File file) {
        File[] fileArrListFiles;
        long jA;
        long j12 = 0;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jA = file2.length();
                } else {
                    if (file2.isDirectory()) {
                        jA = a(file2);
                    }
                }
                j12 = jA + j12;
            }
        }
        return j12;
    }
}
