package com.taobao.android.tcrash.build;

import ag0.i;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import aq0.a0;
import com.google.android.play.core.splitinstall.internal.i0;
import com.taobao.android.tcrash.config.Configuration;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.FileUtils;
import com.taobao.android.tcrash.utils.LogcatUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import hl.a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.PrintStream;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashContentBuilder {
    private final StringBuilder builder = new StringBuilder();

    private void write(String str) {
        this.builder.append(str);
    }

    public TCrashContentBuilder append(String str) {
        write(str);
        return this;
    }

    public TCrashContentBuilder appendApplicationMemInfo(Context context, boolean z) {
        if (z) {
            write("appliction meminfo:\n");
            write(a.b(context));
            appendLine();
        }
        return this;
    }

    public TCrashContentBuilder appendBanner(TCrashEnv tCrashEnv, String str, String str2) {
        String strAppVersion = tCrashEnv.appVersion();
        write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
        write(String.format("Basic Information: 'pid: %d/tid: %d/logver: 2/time: %s/cpu: %s/cpu hardware: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), Long.valueOf(System.currentTimeMillis()), Build.CPU_ABI, Build.HARDWARE));
        write(String.format("Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)));
        write(String.format(a0.b(new StringBuilder("Build fingerprint: '"), Build.FINGERPRINT, "'\n"), new Object[0]));
        write("Runtime Information: 'start: " + tCrashEnv.getString(Constants.STARTUP_TIME, "") + "/maxheap: " + Runtime.getRuntime().maxMemory() + "'\n");
        write(a0.b(i.c("Application Information: 'version: ", tCrashEnv.getString(Constants.APP_VERSION, strAppVersion), "/subversion: ", tCrashEnv.getString(Constants.APP_SUBVERSION, ""), "/buildseq: "), tCrashEnv.getString(Constants.APP_BUILD, ""), "'\n"));
        write("CrashSDK Information: 'version: 3.3.0.0/nativeseq: 160509105620/javaseq: /target: beta'\n");
        write(android.taobao.windvane.extra.uc.i.b("Report Name: ", str, "\n"));
        write("UUID: " + UUID.randomUUID().toString().toLowerCase() + "\n");
        write(android.taobao.windvane.extra.uc.i.b("Log Type: ", str2, "\n"));
        appendLine();
        return this;
    }

    public TCrashContentBuilder appendContent(File file) {
        write(FileUtils.readString(file));
        return this;
    }

    @Deprecated
    public TCrashContentBuilder appendDumpThread(Thread thread) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("Thread Name: '" + thread.getName() + "'\n");
            sb.append(String.format("\"%s\" prio=%d tid=%d %s\n", thread.getName(), Integer.valueOf(thread.getPriority()), Long.valueOf(thread.getId()), thread.getState()));
            for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                sb.append("\tat " + stackTraceElement.toString() + "\n");
            }
        } catch (Exception unused) {
        }
        write(sb.toString());
        appendLine();
        return this;
    }

    public TCrashContentBuilder appendExtraInfo(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            try {
                write("extrainfo:\n");
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    write(String.format("%s: %s\n", entry.getKey(), entry.getValue()));
                }
            } catch (Exception e) {
                Logger.e("write extral info", e);
            }
            appendLine();
        }
        return this;
    }

    public TCrashContentBuilder appendFileDescriptor() {
        int i = Configuration.instance().getInt(Configuration.fileDescriptorLimit, 900);
        File[] fileArrListFiles = null;
        try {
            fileArrListFiles = new File("/proc/self/fd").listFiles();
            if (fileArrListFiles != null) {
                write(String.format("opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArrListFiles.length), Integer.valueOf(i)));
            } else {
                write("[DEBUG] listFiles failed!\n");
            }
        } catch (Exception e) {
            Logger.e("print file descriptor.", e);
        }
        if (fileArrListFiles != null) {
            try {
                if (fileArrListFiles.length >= i) {
                    write("opened files:\n");
                    StringBuilder sb = new StringBuilder();
                    try {
                        for (File file : fileArrListFiles) {
                            sb.append(file.getName());
                            sb.append(" -> ");
                            sb.append(file.getCanonicalPath());
                            sb.append("\n");
                        }
                    } catch (Exception e2) {
                        Logger.e("print file descriptor.", e2);
                    }
                    write(sb.toString());
                }
            } catch (Exception e3) {
                Logger.e("print file descriptor.", e3);
            }
        }
        appendLine();
        return this;
    }

    public TCrashContentBuilder appendLine() {
        write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
        return this;
    }

    public TCrashContentBuilder appendLogcat() {
        Configuration configurationInstance = Configuration.instance();
        int i = configurationInstance.getInt(Configuration.mainLogLineLimit, 2000);
        int i2 = configurationInstance.getInt(Configuration.eventsLogLineLimit, 200);
        write(LogcatUtils.logcatNow(null, i));
        write(LogcatUtils.logcatNow(ProtocolConst.KEY_EVENTS, i2));
        return this;
    }

    public TCrashContentBuilder appendStatus() {
        try {
            write("meminfo:\n");
            write(i0.c(a.g(new File("/proc/meminfo")).trim(), "") + "\n");
            appendLine();
        } catch (Exception e) {
            Logger.e("write meminfo.", e);
        }
        try {
            write("status:\n");
            write(i0.c(a.g(new File("/proc/self/status")).trim(), "") + "\n");
            appendLine();
        } catch (Exception e2) {
            Logger.e("write status.", e2);
        }
        try {
            write("virtual machine:\nMaxMemory: " + Runtime.getRuntime().maxMemory() + " TotalMemory: " + Runtime.getRuntime().totalMemory() + " FreeMemory: " + Runtime.getRuntime().freeMemory() + "\n");
        } catch (Exception e3) {
            Logger.e("write virtual machine info.", e3);
        }
        appendLine();
        return this;
    }

    public TCrashContentBuilder appendStorageInfo(Context context) {
        write("storageinfo:\n");
        write(a.c(context));
        appendLine();
        return this;
    }

    public TCrashContentBuilder appendThrowable(String str, Throwable th, Thread thread) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th2;
        Exception e;
        write(android.taobao.windvane.extra.uc.i.b("Process Name: '", str, "' \n"));
        write(android.taobao.windvane.extra.uc.i.b("Thread Name: '", thread.getName(), "' \n"));
        write("Back traces starts.\n");
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    th.printStackTrace(new PrintStream(byteArrayOutputStream));
                    write(byteArrayOutputStream.toString());
                } catch (Exception e2) {
                    e = e2;
                    Logger.e("print throwable", e);
                }
            } catch (Throwable th3) {
                th2 = th3;
                a.a(byteArrayOutputStream);
                write("Back traces end.\n");
                throw th2;
            }
        } catch (Exception e3) {
            byteArrayOutputStream = null;
            e = e3;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th2 = th4;
            a.a(byteArrayOutputStream);
            write("Back traces end.\n");
            throw th2;
        }
        a.a(byteArrayOutputStream);
        write("Back traces end.\n");
        appendLine();
        return this;
    }

    public void done() {
        write(String.format("Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", 0, 0, 0, 0));
        write(android.taobao.windvane.extra.uc.i.b("log end: ", a.d(System.currentTimeMillis()), "\n"));
    }

    public String toString() {
        return this.builder.toString();
    }
}
