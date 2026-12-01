package com.aliexpress.android.aeflash.health;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import com.taobao.android.tcrash.log.Logger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class z {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f17549a = Process.myPid();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f17550b = {"FDSize", "VmPeak", "VmSize", "VmHWM", "VmRSS", "VmData", "VmStk", "VmExe", "VmLib", "VmSwap", "Threads"};

    public static Map<String, String> a() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804427063")) {
            return (Map) iSurgeon.surgeon$dispatch("-804427063", new Object[0]);
        }
        File file = new File(com.alibaba.fastjson.serializer.b.c(f17549a, "/status", new StringBuilder("/proc/")));
        HashMap map = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return map;
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "-1345759301")) {
                        String[] strArr = f17550b;
                        int length = strArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length) {
                                zBooleanValue = false;
                                break;
                            }
                            if (line.startsWith(strArr[i12])) {
                                zBooleanValue = true;
                                break;
                            }
                            i12++;
                        }
                    } else {
                        zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1345759301", new Object[]{line})).booleanValue();
                    }
                    if (zBooleanValue) {
                        String[] strArrSplit = line.replace("\t", "").replace(" ", "").split(Constants.Symbol.COLON);
                        if (strArrSplit.length > 1) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            Logger.printThrowable(th4);
            return null;
        }
    }
}
