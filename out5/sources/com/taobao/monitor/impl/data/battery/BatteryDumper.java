package com.taobao.monitor.impl.data.battery;

import android.os.Process;
import android.text.TextUtils;
import com.taobao.monitor.impl.util.Printer;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.cpu.TaskStat;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatteryDumper {
    private static final int APPEND_MAX_THREAD_DEFAULT = 10;
    private static final int ONE_SEC = 1000;
    private static final String TAG = "BatteryDumper";
    private float mBatteryTemp;
    private long mDuration;
    private String mFlag;
    private TaskStat mProcStat;
    private List<TaskStat> mThreadStatList;
    private long[] mTraffic;
    private String mType;

    private BatteryDumper() {
    }

    public static BatteryDumper Builder() {
        return new BatteryDumper();
    }

    private String buildDumpContent(boolean z) {
        Printer printer = new Printer();
        printer.enter();
        long jMax = Math.max(1L, this.mDuration / 1000);
        printer.writeTitle(TAG).append("| ").append("pid=").append(Integer.valueOf(Process.myPid())).tab().append("flag=").append(this.mFlag).tab().append("type=").append(this.mType).enter().append("| ").append("BatteryTemp=").append(Float.valueOf(this.mBatteryTemp)).tab().append("during(seconds)=").append(Long.valueOf(jMax)).tab().append("diff(jiffies)=").append(Long.valueOf(this.mProcStat.diffJiffy)).tab().append("avg(jiffies/seconds)=").append(new Formatter().format("%.2f", Double.valueOf((this.mProcStat.diffJiffy * 1.0d) / jMax))).enter();
        List<TaskStat> arrayList = this.mThreadStatList;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Collections.sort(arrayList);
        printer.createSection("thread").writeLine("desc", "(status)name(tid)\tavg/total").writeLine("inc_thread_num", String.valueOf(countIncThread(arrayList))).writeLine("cur_thread_num", String.valueOf(arrayList.size()));
        Iterator<TaskStat> it = (z ? arrayList : arrayList.subList(0, Math.min(arrayList.size(), 10))).iterator();
        while (it.hasNext()) {
            TaskStat next = it.next();
            printer.writeLineHeader().append("(").append(next.newAddFlag ? "+" : "~").append("/").append(next.stat).append(")").append(next.name).append("(").append(Long.valueOf(next.id)).append(")").tab().append(Long.valueOf(next.diffJiffy / jMax)).append("/").append(Long.valueOf(next.diffJiffy)).append(" jiffies").enter();
            it = it;
            arrayList = arrayList;
        }
        List<TaskStat> list = arrayList;
        if (!z && list.size() > 10) {
            printer.append("|\t\t......\n");
        }
        long[] jArr = this.mTraffic;
        if (jArr != null && jArr.length == 2) {
            printer.createSection("network").writeLineHeader().append("uid=").append(Integer.valueOf(Process.myUid())).enter().writeLineHeader().append("Rx(received)=").append(new Formatter().format("%.2f", Double.valueOf(this.mTraffic[0] / 1048576.0d))).append("M").enter().writeLineHeader().append("Tx(transmitted)=").append(new Formatter().format("%.2f", Double.valueOf(this.mTraffic[1] / 1048576.0d))).append("M").enter();
        }
        printer.writeEnding();
        return printer.toString();
    }

    private int countIncThread(List<TaskStat> list) {
        int i = 0;
        if (list == null) {
            return 0;
        }
        for (TaskStat taskStat : list) {
            if (taskStat != null && taskStat.newAddFlag) {
                i++;
            }
        }
        return i;
    }

    private void save2File(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    File file = new File(str);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, System.currentTimeMillis() + ".txt");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file2, false));
                    try {
                        bufferedWriter2.write(buildDumpContent(true));
                        bufferedWriter2.close();
                    } catch (Exception e) {
                        e = e;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void dump() {
        DataLoggerUtils.log(TAG, buildDumpContent(false));
    }

    public BatteryDumper setBatteryTemp(float f) {
        this.mBatteryTemp = f;
        return this;
    }

    public BatteryDumper setDuration(long j) {
        this.mDuration = j;
        return this;
    }

    public BatteryDumper setFlag(String str) {
        this.mFlag = str;
        return this;
    }

    public BatteryDumper setProcStat(TaskStat taskStat) {
        this.mProcStat = taskStat;
        return this;
    }

    public BatteryDumper setThreadStatList(List<TaskStat> list) {
        this.mThreadStatList = list;
        return this;
    }

    public BatteryDumper setTraffic(long[] jArr) {
        this.mTraffic = jArr;
        return this;
    }

    public BatteryDumper setType(String str) {
        this.mType = str;
        return this;
    }

    public void dump(String str) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        save2File(str);
    }
}
