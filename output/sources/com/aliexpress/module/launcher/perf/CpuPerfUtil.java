package com.aliexpress.module.launcher.perf;

import android.content.SharedPreferences;
import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import com.taobao.ju.track.impl.TrackImpl;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import ur0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CpuPerfUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f32223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f32224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f32225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f32226d = new ConcurrentHashMap();

    public static int a(String str) {
        int iB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361061031")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1361061031", new Object[]{str})).intValue();
        }
        try {
            if (PerfOptimize.c() && (iB = b(str)) != -1) {
                if (f32223a == 0) {
                    c();
                }
                return autoBindCoreNative(iB, f32225c);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return -1;
    }

    private static native int autoBindCoreNative(int i12, long j12);

    public static int b(String str) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197806513")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1197806513", new Object[]{str})).intValue();
        }
        ConcurrentHashMap concurrentHashMap = f32226d;
        if (concurrentHashMap.containsKey(str) && (num = (Integer) concurrentHashMap.get(str)) != null) {
            return num.intValue();
        }
        String str2 = "/proc/" + Process.myTid() + "/task/";
        File file = new File(str2);
        int i12 = -1;
        if (!file.exists() || !file.isDirectory()) {
            System.err.println("getThreadId: Directory " + str2 + " not found");
            return -1;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            System.err.println("getThreadId: Unable to list threads in " + str2);
            return -1;
        }
        Arrays.sort(fileArrListFiles, new a());
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (!name.equals(TrackImpl.PARAM_INTERNAL_SPM_SPLIT) && !name.equals("..")) {
                String strA = com.aliexpress.framework.base.a.a(str2, name, "/status");
                try {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(strA));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                break;
                            }
                            if (line.startsWith("Name:")) {
                                String strTrim = line.split(Constants.Symbol.COLON)[1].trim();
                                concurrentHashMap.put(strTrim, Integer.valueOf(Integer.parseInt(name)));
                                if (str.equals(strTrim)) {
                                    i12 = Integer.parseInt(name);
                                    System.out.println("getThreadId: Found name: " + str + ", tid: " + i12);
                                    bufferedReader.close();
                                    return i12;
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
                        System.err.println("getThreadId: Error reading " + strA);
                    }
                } catch (IOException unused) {
                    System.err.println("getThreadId: Error reading " + strA);
                }
            }
        }
        System.err.println("getThreadId: Thread name " + str + " not found");
        return i12;
    }

    public static void c() throws Throwable {
        boolean zBooleanValue;
        long j12;
        BufferedReader bufferedReader;
        boolean zBooleanValue2;
        char c12;
        int iIntValue;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3;
        int iIntValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        char c13 = 0;
        if (InstrumentAPI.support(iSurgeon, "-1143091197")) {
            iSurgeon.surgeon$dispatch("-1143091197", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "400766419")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("400766419", new Object[0])).booleanValue();
        } else {
            try {
                SharedPreferences sharedPreferences = com.aidc.immortal.a.f8351a.getSharedPreferences("AE_DeviceID", 0);
                long j13 = sharedPreferences.getLong("gThreadAffinityMaskAll", -1L);
                long j14 = sharedPreferences.getLong("gThreadAffinityMaskLittle", -1L);
                long j15 = sharedPreferences.getLong("gThreadAffinityMaskBig", -1L);
                if (j13 == -1 || j14 == -1 || j15 == -1) {
                    zBooleanValue = false;
                } else {
                    f32225c = j15;
                    f32223a = j13;
                    f32224b = j14;
                    zBooleanValue = true;
                }
            } catch (Exception unused) {
            }
        }
        if (zBooleanValue) {
            return;
        }
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long j16 = 1;
        f32223a = (1 << iAvailableProcessors) - 1;
        ArrayList arrayList = new ArrayList(Collections.nCopies(iAvailableProcessors, 0));
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            j12 = j16;
            if (i13 >= iAvailableProcessors) {
                break;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "611800062")) {
                Object[] objArr = new Object[1];
                objArr[c13] = Integer.valueOf(i13);
                String str = String.format("/sys/devices/system/cpu/cpufreq/stats/cpu%d/time_in_state", objArr);
                Object[] objArr2 = new Object[1];
                objArr2[c13] = Integer.valueOf(i13);
                c12 = 0;
                String[] strArr = {str, String.format("/sys/devices/system/cpu/cpu%d/cpufreq/stats/time_in_state", objArr2), String.format("/sys/devices/system/cpu/cpu%d/cpufreq/cpuinfo_max_freq", Integer.valueOf(i13))};
                int i15 = 0;
                while (true) {
                    if (i15 >= 3) {
                        iIntValue = -1;
                        break;
                    }
                    String str2 = strArr[i15];
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1924487840")) {
                        iIntValue2 = ((Integer) iSurgeon4.surgeon$dispatch("1924487840", new Object[]{str2})).intValue();
                    } else {
                        try {
                            bufferedReader3 = new BufferedReader(new FileReader(str2));
                            int iMax = 0;
                            while (true) {
                                try {
                                    String line = bufferedReader3.readLine();
                                    if (line != null) {
                                        try {
                                            iMax = Math.max(iMax, Integer.parseInt(line.split("\\s+")[0]));
                                        } catch (NumberFormatException unused2) {
                                        }
                                    } else {
                                        try {
                                            break;
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                } catch (IOException unused3) {
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                        }
                                    }
                                    iIntValue2 = -1;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader2 = bufferedReader3;
                                    Throwable th3 = th;
                                    if (bufferedReader2 == null) {
                                        throw th3;
                                    }
                                    try {
                                        bufferedReader2.close();
                                        throw th3;
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                        throw th3;
                                    }
                                }
                            }
                            bufferedReader3.close();
                            if (iMax <= 0) {
                                iMax = -1;
                            }
                            iIntValue2 = iMax;
                        } catch (IOException unused4) {
                            bufferedReader3 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = null;
                        }
                    }
                    if (iIntValue2 != -1) {
                        iIntValue = iIntValue2;
                        break;
                    }
                    i15++;
                }
            } else {
                Object[] objArr3 = new Object[1];
                objArr3[c13] = Integer.valueOf(i13);
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("611800062", objArr3)).intValue();
                c12 = 0;
            }
            PrintStream printStream = System.out;
            Integer numValueOf = Integer.valueOf(i13);
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            Object[] objArr4 = new Object[2];
            objArr4[c12] = numValueOf;
            objArr4[1] = numValueOf2;
            printStream.printf("CPU %d max freq = %d kHz%n", objArr4);
            arrayList.set(i13, Integer.valueOf(iIntValue));
            if (iIntValue > i14) {
                i14 = iIntValue;
            }
            if (iIntValue < i12) {
                i12 = iIntValue;
            }
            i13++;
            j16 = j12;
            c13 = 0;
        }
        if ((i12 + i14) / 2 == i14) {
            f32224b = 0L;
            f32225c = f32223a;
        } else {
            for (int i16 = 0; i16 < iAvailableProcessors; i16++) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-923280380")) {
                    zBooleanValue2 = ((Boolean) iSurgeon5.surgeon$dispatch("-923280380", new Object[]{Integer.valueOf(i16)})).booleanValue();
                } else {
                    String[] strArr2 = {String.format("/sys/devices/system/cpu/cpu%d/topology/core_cpus_list", Integer.valueOf(i16)), String.format("/sys/devices/system/cpu/cpu%d/topology/thread_siblings_list", Integer.valueOf(i16))};
                    int i17 = 0;
                    while (true) {
                        if (i17 >= 2) {
                            bufferedReader = null;
                            break;
                        }
                        String str3 = strArr2[i17];
                        try {
                            if (new File(str3).exists()) {
                                bufferedReader = new BufferedReader(new FileReader(str3));
                                break;
                            }
                        } catch (IOException unused5) {
                        }
                        i17++;
                    }
                    if (bufferedReader == null) {
                        zBooleanValue2 = false;
                    } else {
                        while (true) {
                            try {
                                int i18 = bufferedReader.read();
                                if (i18 != -1) {
                                    if (i18 == 44 || i18 == 45) {
                                        zBooleanValue2 = true;
                                        break;
                                    }
                                } else {
                                    zBooleanValue2 = false;
                                    break;
                                }
                            } catch (IOException unused6) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused7) {
                                }
                                zBooleanValue2 = false;
                            } catch (Throwable th5) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused8) {
                                }
                                throw th5;
                            }
                        }
                        try {
                            bufferedReader.close();
                        } catch (IOException unused9) {
                        }
                    }
                }
                if (zBooleanValue2) {
                    f32225c |= j12 << i16;
                    System.out.printf("CPU %d is SMT CPU%n", Integer.valueOf(i16));
                } else if (((Integer) arrayList.get(i16)).intValue() == i14) {
                    f32225c |= j12 << i16;
                } else {
                    f32224b |= j12 << i16;
                }
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "560341164")) {
            iSurgeon6.surgeon$dispatch("560341164", new Object[0]);
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = com.aidc.immortal.a.f8351a.getSharedPreferences("AE_DeviceID", 0).edit();
            editorEdit.putLong("gThreadAffinityMaskAll", f32223a);
            editorEdit.putLong("gThreadAffinityMaskLittle", f32224b);
            editorEdit.putLong("gThreadAffinityMaskBig", f32225c);
            editorEdit.apply();
        } catch (Exception unused10) {
        }
    }
}
