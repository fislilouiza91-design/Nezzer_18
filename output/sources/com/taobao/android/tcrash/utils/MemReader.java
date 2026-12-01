package com.taobao.android.tcrash.utils;

import android.os.Process;
import com.taobao.android.tcrash.log.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MemReader {
    private static final int PID = Process.myPid();
    private static final String[] CORES = {"FDSize", "VmPeak", "VmSize", "VmHWM", "VmRSS", "VmData", "VmStk", "VmExe", "VmLib", "VmSwap", "Threads"};

    private static boolean inCores(String str) {
        for (String str2 : CORES) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String readMemContent() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(com.alibaba.fastjson.serializer.b.c(PID, "/status", new StringBuilder("/proc/")))));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        String string = sb2.toString();
                        bufferedReader.close();
                        return string;
                    }
                    if (inCores(line)) {
                        String strReplace = line.replace("\t", "").replace(" ", "");
                        sb2.append(" ,");
                        sb2.append(strReplace);
                    }
                    Logger.printThrowable(th);
                    return null;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            Logger.printThrowable(th5);
            return null;
        }
    }
}
