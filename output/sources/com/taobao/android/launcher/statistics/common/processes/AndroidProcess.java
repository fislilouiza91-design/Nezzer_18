package com.taobao.android.launcher.statistics.common.processes;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.os.l;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AndroidProcess {
    public final String name;
    public final int pid;

    public AndroidProcess(int i12) throws IOException {
        this.pid = i12;
        this.name = getProcessName(i12);
    }

    private String getProcessName(int i12) throws IOException {
        String strTrim;
        try {
            Locale locale = Locale.ENGLISH;
            strTrim = ProcFile.readFile("/proc/" + i12 + "/cmdline").trim();
        } catch (IOException unused) {
            strTrim = null;
        }
        if (!TextUtils.isEmpty(strTrim)) {
            return strTrim;
        }
        try {
            return Stat.get(i12).getComm();
        } catch (Exception unused2) {
            Locale locale2 = Locale.ENGLISH;
            throw new IOException(l.c(i12, "Error reading /proc/", "/stat"));
        }
    }

    public String attr_current() throws IOException {
        return read("attr/current");
    }

    public Cgroup cgroup() throws IOException {
        return Cgroup.get(this.pid);
    }

    public String cmdline() throws IOException {
        return read("cmdline");
    }

    public Debug.MemoryInfo getMemoryInfo(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{this.pid});
        if (processMemoryInfo.length == 1) {
            return processMemoryInfo[0];
        }
        return null;
    }

    public List<Thread> getThreads() {
        Locale locale = Locale.ENGLISH;
        File[] fileArrListFiles = new File(l.c(this.pid, "/proc/", "/task")).listFiles();
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                try {
                    int i12 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(Thread.get(this.pid, i12));
                    } catch (IOException e12) {
                        AndroidProcesses.log(e12, "Error reading from /proc/%d/task/%d.", Integer.valueOf(this.pid), Integer.valueOf(i12));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public int oom_adj() throws IOException {
        return Integer.parseInt(read("oom_adj"));
    }

    public int oom_score() throws IOException {
        return Integer.parseInt(read("oom_score"));
    }

    public int oom_score_adj() throws IOException {
        return Integer.parseInt(read("oom_score_adj"));
    }

    public String read(String str) throws IOException {
        Locale locale = Locale.ENGLISH;
        return ProcFile.readFile("/proc/" + this.pid + MMYYInputEditText.Separator + str);
    }

    public Stat stat() throws IOException {
        return Stat.get(this.pid);
    }

    public Statm statm() throws IOException {
        return Statm.get(this.pid);
    }

    public Status status() throws IOException {
        return Status.get(this.pid);
    }

    public String wchan() throws IOException {
        return read("wchan");
    }

    public AndroidProcess(Parcel parcel) {
        this.name = parcel.readString();
        this.pid = parcel.readInt();
    }
}
