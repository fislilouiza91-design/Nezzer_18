package com.taobao.tcommon.core;

import android.content.Context;
import android.os.Looper;
import android.util.TypedValue;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RuntimeUtil {
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: com.taobao.tcommon.core.RuntimeUtil.1
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i12 = 3; i12 < name.length(); i12++) {
                if (name.charAt(i12) < '0' || name.charAt(i12) > '9') {
                    return false;
                }
            }
            return true;
        }
    };
    public static Integer sCpuCores;

    public static String getClassShortName(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    public static int getCpuCores() {
        if (sCpuCores == null) {
            try {
                sCpuCores = 1;
                File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER);
                if (fileArrListFiles != null) {
                    sCpuCores = Integer.valueOf(fileArrListFiles.length);
                }
            } catch (Exception unused) {
                sCpuCores = 1;
            }
        }
        return sCpuCores.intValue();
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public static boolean isPictureResource(Context context, int i12) {
        CharSequence charSequence;
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i12, typedValue, true);
        } catch (Exception e12) {
            FLog.e("TCommon", "get resources type value error=%s", e12);
        }
        int i13 = typedValue.type;
        if ((i13 != 1 && i13 != 3) || (charSequence = typedValue.string) == null) {
            return false;
        }
        String string = charSequence.toString();
        return string.endsWith(".png") || string.endsWith(".jpg") || string.endsWith(".webp");
    }
}
