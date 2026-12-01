package com.taobao.android.tcrash.utils;

import android.text.TextUtils;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class LogcatUtils {
    private static final Set<String> sSupportCommands;

    static {
        HashSet hashSet = new HashSet();
        sSupportCommands = hashSet;
        hashSet.add("main");
        hashSet.add("radio");
        hashSet.add("system");
        hashSet.add(ProtocolConst.KEY_EVENTS);
    }

    public static String logcatNow(String str, int i) {
        int i2;
        int i3;
        Throwable th;
        StringBuilder sbA = androidx.appcompat.view.a.a("logcat ", (TextUtils.isEmpty(str) || !sSupportCommands.contains(str)) ? "main" : str, ": \n");
        if (i < 0) {
            sbA.append("[DEBUG] custom java logcat lines count is 0!\n");
            return sbA.toString();
        }
        Process processMakeProcess = makeProcess(str, i);
        if (processMakeProcess == null) {
            sbA.append("[DEBUG] exec logcat failed!\n");
            return sbA.toString();
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processMakeProcess.getInputStream()));
            i2 = 0;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        i3 = i2 + 1;
                        if (i2 < i) {
                            try {
                                sbA.append(line);
                                sbA.append("\n");
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    try {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th4) {
                                            th.addSuppressed(th4);
                                        }
                                        throw th3;
                                    } catch (Exception e) {
                                        e = e;
                                        i2 = i3;
                                        Logger.e("print log.", e);
                                        sbA.append(String.format("[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i2), Integer.valueOf(Math.min(i, i2))));
                                        return sbA.toString();
                                    }
                                }
                            }
                        }
                        i2 = i3;
                    } else {
                        try {
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            Logger.e("print log.", e);
                        }
                    }
                } catch (Throwable th5) {
                    i3 = i2;
                    th = th5;
                }
            }
            bufferedReader.close();
        } catch (Exception e3) {
            e = e3;
            i2 = 0;
        }
        sbA.append(String.format("[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i2), Integer.valueOf(Math.min(i, i2))));
        return sbA.toString();
    }

    private static List<String> makeCommand(String str, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        arrayList.add("-d");
        if (!TextUtils.isEmpty(str)) {
            arrayList.add("-b");
            arrayList.add(str);
        }
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        arrayList.add(String.valueOf(i));
        return arrayList;
    }

    private static Process makeProcess(String str, int i) {
        try {
            return new ProcessBuilder(new String[0]).command(makeCommand(str, i)).redirectErrorStream(true).start();
        } catch (Throwable th) {
            Logger.printThrowable(th);
            return null;
        }
    }
}
