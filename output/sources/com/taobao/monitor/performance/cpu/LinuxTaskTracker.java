package com.taobao.monitor.performance.cpu;

import android.os.Build;
import android.os.Process;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.l;
import com.taobao.accs.common.Constants;
import com.taobao.monitor.performance.common.ParseUtil;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LinuxTaskTracker {
    public static final int DEFAULT_JIFFY_HZ = 100;
    private static final int PROC_USER_TIME_FIELD = 13;
    private static final String TAG = "ProcessCpuTracker";
    private static long sJiffyHz;
    private final String procName;
    private final String procStatPath;
    private final String threadTaskDirPath;
    private static final int PID = Process.myPid();
    private static final ThreadLocal<byte[]> TASK_BUFFER_REF = new ThreadLocal<>();

    static {
        sJiffyHz = 100L;
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                Class<?> cls = Class.forName("libcore.io.Libcore");
                Class<?> cls2 = Class.forName("libcore.io.Os");
                Field declaredField = cls.getDeclaredField(Constants.KEY_OS_VERSION);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(cls);
                Method method = cls2.getMethod("sysconf", Integer.TYPE);
                method.setAccessible(true);
                Object objInvoke = method.invoke(obj, Integer.valueOf(OsConstants._SC_CLK_TCK));
                if (objInvoke != null) {
                    sJiffyHz = ((Long) objInvoke).longValue();
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            PerfLog.log(TAG, "sJiffyHz fail to get.");
        }
    }

    public LinuxTaskTracker(String str) {
        this.procName = str;
        StringBuilder sb2 = new StringBuilder("/proc/");
        int i12 = PID;
        this.procStatPath = com.alibaba.fastjson.serializer.b.c(i12, "/stat", sb2);
        this.threadTaskDirPath = l.c(i12, "/proc/", "/task/");
    }

    public static TaskStat diff(TaskStat taskStat, @NonNull TaskStat taskStat2) {
        if (taskStat == null) {
            taskStat2.newAddFlag = true;
            taskStat2.diffJiffy = taskStat2.getJiffies();
            return taskStat2;
        }
        taskStat2.newAddFlag = false;
        taskStat2.diffJiffy = taskStat2.getJiffies() - taskStat.getJiffies();
        return taskStat2;
    }

    public static long getJiffyHz() {
        return sJiffyHz;
    }

    private static byte[] getTaskLocalBuffers() {
        ThreadLocal<byte[]> threadLocal = TASK_BUFFER_REF;
        if (threadLocal.get() == null) {
            threadLocal.set(new byte[128]);
        }
        return threadLocal.get();
    }

    @Nullable
    private static TaskStat parse(long j12, String str, byte[] bArr) {
        FileReader fileReader = new FileReader(str, bArr);
        try {
            try {
                int i12 = fileReader.read();
                TaskStat taskStat = new TaskStat();
                taskStat.id = j12;
                TaskStat taskStat2 = parse(taskStat, bArr, i12);
                try {
                    fileReader.close();
                } catch (Exception unused) {
                }
                return taskStat2;
            } catch (Exception unused2) {
                return null;
            }
        } catch (Throwable unused3) {
            fileReader.close();
            return null;
        }
    }

    private static long readJiffy(FileParser fileParser) {
        long number = fileParser.readNumber();
        fileParser.skipSpaces();
        return number;
    }

    public static TaskStat readOnly(long j12, String str) {
        byte[] bArr = new byte[128];
        FileReader fileReader = new FileReader(str, bArr);
        try {
            try {
                TaskStat taskStat = new TaskStat();
                taskStat.id = j12;
                taskStat.bufferSize = fileReader.read();
                taskStat.origin = bArr;
                try {
                    fileReader.close();
                } catch (Exception unused) {
                }
                return taskStat;
            } catch (Exception unused2) {
                return null;
            }
        } catch (Throwable unused3) {
            fileReader.close();
            return null;
        }
    }

    @Nullable
    public TaskStat of() {
        TaskStat taskStat = parse(PID, this.procStatPath, getTaskLocalBuffers());
        if (taskStat != null) {
            taskStat.name = this.procName;
        }
        return taskStat;
    }

    @NonNull
    public List<TaskStat> ofAllThread() {
        String[] list;
        ArrayList arrayList = new ArrayList();
        try {
            list = new File(this.threadTaskDirPath).list();
        } catch (Exception e12) {
            PerfLog.log(TAG, e12.toString());
            list = null;
        }
        if (list != null) {
            for (String str : list) {
                int i12 = ParseUtil.parseInt(str, -1);
                if (i12 >= 0) {
                    long j12 = i12;
                    TaskStat taskStat = parse(j12, this.threadTaskDirPath + i12 + "/stat", getTaskLocalBuffers());
                    if (taskStat != null) {
                        taskStat.id = j12;
                        arrayList.add(taskStat);
                    }
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public TaskStat of(long j12) {
        return parse(j12, this.threadTaskDirPath + j12 + "/stat", getTaskLocalBuffers());
    }

    public static List<TaskStat> diff(List<TaskStat> list, @NonNull List<TaskStat> list2) {
        if (list == null) {
            for (TaskStat taskStat : list2) {
                taskStat.newAddFlag = true;
                taskStat.diffJiffy = taskStat.getJiffies();
            }
            return list2;
        }
        HashMap map = new HashMap();
        for (TaskStat taskStat2 : list) {
            map.put(Long.valueOf(taskStat2.id), taskStat2);
        }
        for (TaskStat taskStat3 : list2) {
            TaskStat taskStat4 = (TaskStat) map.get(Long.valueOf(taskStat3.id));
            if (taskStat4 == null) {
                taskStat3.newAddFlag = true;
                taskStat3.diffJiffy = taskStat3.getJiffies();
            } else {
                taskStat3.newAddFlag = false;
                taskStat3.diffJiffy = taskStat3.getJiffies() - taskStat4.getJiffies();
            }
        }
        return list2;
    }

    public static TaskStat parse(TaskStat taskStat, byte[] bArr, int i12) {
        try {
            FileParser fileParser = new FileParser(bArr, i12);
            fileParser.reset();
            fileParser.skipLeftBrace();
            CharBuffer toSymbol = fileParser.readToSymbol(')', CharBuffer.allocate(16));
            fileParser.skipSpaces();
            CharBuffer word = fileParser.readWord(CharBuffer.allocate(1));
            for (int i13 = 0; i13 < 11; i13++) {
                fileParser.skipSpaces();
            }
            taskStat.name = String.valueOf(toSymbol);
            taskStat.stat = String.valueOf(word);
            taskStat.utime = readJiffy(fileParser);
            taskStat.stime = readJiffy(fileParser);
            taskStat.cutime = readJiffy(fileParser);
            taskStat.cstime = readJiffy(fileParser);
            return taskStat;
        } catch (Throwable unused) {
            return null;
        }
    }
}
