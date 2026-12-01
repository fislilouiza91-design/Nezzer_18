package anet.channel.strategy;

import android.content.Context;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f4154a = 604800000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static File f4155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4156c = new a();

    public static final class a implements Comparator<File> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-455090164") ? ((Integer) iSurgeon.surgeon$dispatch("-455090164", new Object[]{this, file3, file4})).intValue() : (int) (file4.lastModified() - file3.lastModified());
        }
    }

    public static boolean a(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717407774")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1717407774", new Object[]{file})).booleanValue();
        }
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    public static synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370462197")) {
            iSurgeon.surgeon$dispatch("1370462197", new Object[0]);
            return;
        }
        ALog.f("awcn.StrategySerializeHelper", "clear start.", null, new Object[0]);
        File file = f4155b;
        if (file == null) {
            ALog.h("awcn.StrategySerializeHelper", "folder path not initialized", null, new Object[0]);
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
        ALog.f("awcn.StrategySerializeHelper", "clear end.", null, new Object[0]);
    }

    public static long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897822638")) {
            return ((Long) iSurgeon.surgeon$dispatch("1897822638", new Object[]{"StrategyConfig"})).longValue();
        }
        try {
            File fileF = f("StrategyConfig");
            if (fileF.exists()) {
                return fileF.lastModified();
            }
            return 0L;
        } catch (Throwable th2) {
            ALog.d("awcn.StrategySerializeHelper", "getLastModifyTime error", null, th2, new Object[0]);
            return 0L;
        }
    }

    public static synchronized File[] d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2043949439")) {
            return (File[]) iSurgeon.surgeon$dispatch("2043949439", new Object[0]);
        }
        File file = f4155b;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, f4156c);
        }
        return fileArrListFiles;
    }

    public static long e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1158520422") ? ((Long) iSurgeon.surgeon$dispatch("-1158520422", new Object[0])).longValue() : f4154a;
    }

    public static File f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868455109")) {
            return (File) iSurgeon.surgeon$dispatch("1868455109", new Object[]{str});
        }
        a(f4155b);
        return new File(f4155b, str);
    }

    public static void g(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548377551")) {
            iSurgeon.surgeon$dispatch("-1548377551", new Object[]{context});
            return;
        }
        if (context != null) {
            try {
                File file = new File(context.getFilesDir(), "awcn_strategy_" + anet.channel.g.g());
                f4155b = file;
                if (!a(file)) {
                    ALog.e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f4155b.getAbsolutePath());
                }
                if (!anet.channel.g.o()) {
                    String strF = anet.channel.g.f();
                    File file2 = new File(f4155b, strF.substring(strF.indexOf(58) + 1));
                    f4155b = file2;
                    if (!a(file2)) {
                        ALog.e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f4155b.getAbsolutePath());
                    }
                }
                ALog.f("awcn.StrategySerializeHelper", "StrateyFolder", null, "path", f4155b.getAbsolutePath());
                i();
            } catch (Throwable th2) {
                ALog.d("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th2, new Object[0]);
            }
        }
    }

    public static synchronized void h(Serializable serializable, String str, StrategyStatObject strategyStatObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186982006")) {
            iSurgeon.surgeon$dispatch("186982006", new Object[]{serializable, str, strategyStatObject});
        } else {
            u3.n.c(serializable, f(str), strategyStatObject);
        }
    }

    public static synchronized void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1539716180")) {
            iSurgeon.surgeon$dispatch("1539716180", new Object[0]);
            return;
        }
        File[] fileArrD = d();
        if (fileArrD == null) {
            return;
        }
        int i10 = 0;
        for (File file : fileArrD) {
            if (!file.isDirectory()) {
                if (System.currentTimeMillis() - file.lastModified() > f4154a) {
                    ALog.f("awcn.StrategySerializeHelper", "移除过期的文件", null, "file", file.getName(), "lastModified", Long.valueOf(file.lastModified()), "sMaxAvailablePeriod", Long.valueOf(f4154a));
                    file.delete();
                } else if (file.getName().startsWith("WIFI")) {
                    int i11 = i10 + 1;
                    if (i10 > 10) {
                        file.delete();
                    }
                    i10 = i11;
                }
            }
        }
    }

    public static synchronized <T> T j(String str, StrategyStatObject strategyStatObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589445806")) {
            return (T) iSurgeon.surgeon$dispatch("589445806", new Object[]{str, strategyStatObject});
        }
        return (T) u3.n.d(f(str), strategyStatObject);
    }

    public static void k(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418570414")) {
            iSurgeon.surgeon$dispatch("-1418570414", new Object[]{Long.valueOf(j10)});
        } else {
            f4154a = j10;
        }
    }
}
