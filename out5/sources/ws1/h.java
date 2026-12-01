package ws1;

import android.app.ActivityManager;
import android.os.Build;
import com.uc.crashsdk.export.LogType;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public static final HashMap k = new HashMap(1);
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final long h;
    public final long i;
    public InputStream j;

    public h(String str, int i, long j, int i2, int i3, int i4, String str2, long j2, long j3, InputStream inputStream) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = str2;
        this.h = j2;
        this.i = j3;
        this.j = inputStream;
    }

    public static List b(int i, String str) {
        InputStream inputStream;
        if (Build.VERSION.SDK_INT < 30) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        try {
            ActivityManager activityManager = (ActivityManager) xs1.f.a.getSystemService("activity");
            if (activityManager != null) {
                Class cls = Integer.TYPE;
                for (Object obj : (List) ActivityManager.class.getMethod("getHistoricalProcessExitReasons", String.class, cls, cls).invoke(activityManager, str, Integer.valueOf(i), 1)) {
                    Method method = obj.getClass().getMethod("getProcessName", new Class[0]);
                    Method method2 = obj.getClass().getMethod("getPid", new Class[0]);
                    Method method3 = obj.getClass().getMethod("getTimestamp", new Class[0]);
                    Method method4 = obj.getClass().getMethod("getStatus", new Class[0]);
                    Method method5 = obj.getClass().getMethod("getReason", new Class[0]);
                    Method method6 = obj.getClass().getMethod("getImportance", new Class[0]);
                    Method method7 = obj.getClass().getMethod("getDescription", new Class[0]);
                    Method method8 = obj.getClass().getMethod("getRss", new Class[0]);
                    Method method9 = obj.getClass().getMethod("getPss", new Class[0]);
                    int iIntValue = ((Integer) method5.invoke(obj, new Object[0])).intValue();
                    if (iIntValue == 6) {
                        try {
                            inputStream = (InputStream) obj.getClass().getMethod("getTraceInputStream", new Class[0]).invoke(obj, new Object[0]);
                        } catch (Throwable th) {
                            xs1.f.h(false, th);
                            inputStream = null;
                        }
                    } else {
                        inputStream = null;
                    }
                    arrayList.add(new h((String) method.invoke(obj, new Object[0]), ((Integer) method2.invoke(obj, new Object[0])).intValue(), ((Long) method3.invoke(obj, new Object[0])).longValue(), ((Integer) method4.invoke(obj, new Object[0])).intValue(), iIntValue, ((Integer) method6.invoke(obj, new Object[0])).intValue(), (String) method7.invoke(obj, new Object[0]), ((Long) method8.invoke(obj, new Object[0])).longValue(), ((Long) method9.invoke(obj, new Object[0])).longValue(), inputStream));
                }
            }
        } catch (Throwable th2) {
            xs1.f.h(false, th2);
        }
        return arrayList;
    }

    public static h c(int i) {
        h hVar = null;
        if (Build.VERSION.SDK_INT >= 30) {
            HashMap map = k;
            if (map.containsKey(Integer.valueOf(i))) {
                return (h) map.get(Integer.valueOf(i));
            }
            try {
                String packageName = xs1.f.a.getPackageName();
                if (((ActivityManager) xs1.f.a.getSystemService("activity")) != null) {
                    List listB = b(i, packageName);
                    hVar = listB.size() > 0 ? (h) listB.get(0) : null;
                    map.put(Integer.valueOf(i), hVar);
                }
            } catch (Throwable th) {
                xs1.f.h(false, th);
                return hVar;
            }
        }
        return hVar;
    }

    public final int a() {
        int i = this.e;
        int i2 = LogType.UNEXP_OTHER;
        switch (i) {
            case 1:
                i2 = 8448;
                break;
            case 2:
                i2 = LogType.UNEXP_KILL_PROCESS;
                break;
            case 3:
                i2 = LogType.UNEXP_LOW_MEMORY;
                break;
            case 4:
                i2 = 33024;
                break;
            case 5:
                i2 = LogType.UNEXP_CRASH_NATIVE;
                break;
            case 6:
                i2 = LogType.UNEXP_ANR;
                break;
            case 7:
                i2 = LogType.UNEXP_INITIALIZATION_FAILURE;
                break;
            case 8:
                i2 = LogType.UNEXP_PERMISSION_CHANGE;
                break;
            case 9:
                i2 = LogType.UNEXP_EXCESSIVE_RESOURCE_USAGE;
                break;
            case 10:
                i2 = LogType.UNEXP_USER_REQUESTED;
                break;
            case 11:
                i2 = LogType.UNEXP_USER_STOPPED;
                break;
            case 12:
                i2 = LogType.UNEXP_DEPENDENCY_DIED;
                break;
            case 13:
                i2 = LogType.UNEXP_OTHER_KILLED_BY_SYSTEM;
                break;
            case 14:
                i2 = LogType.UNEXP_FREEZER;
                break;
            case 15:
                i2 = LogType.UNEXP_PACKAGE_STATE_CHANGE;
                break;
            case 16:
                i2 = LogType.UNEXP_PACKAGE_UPDATED;
                break;
        }
        return i2 & (-257);
    }

    public final String d() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        if (this.j == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        try {
            inputStreamReader = new InputStreamReader(this.j);
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append("\n");
                    } catch (Throwable th) {
                        th = th;
                        try {
                            xs1.f.h(false, th);
                        } catch (Throwable th2) {
                            xs1.f.f(bufferedReader);
                            xs1.f.f(inputStreamReader);
                            xs1.f.f(this.j);
                            this.j = null;
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
            bufferedReader = null;
        }
        xs1.f.f(bufferedReader);
        xs1.f.f(inputStreamReader);
        xs1.f.f(this.j);
        this.j = null;
        return sb.length() > 0 ? sb.toString() : "";
    }

    public final String toString() {
        String strValueOf;
        String strValueOf2;
        StringBuilder sb = new StringBuilder("Process Name: '");
        sb.append(this.a);
        sb.append("'\nunexp types: ");
        int i = this.e;
        switch (i) {
            case 0:
                strValueOf = "unknown";
                break;
            case 1:
                strValueOf = "exit";
                break;
            case 2:
                strValueOf = "kill";
                break;
            case 3:
                strValueOf = "lowmemory";
                break;
            case 4:
                strValueOf = "REASON_CRASH_JAVA";
                break;
            case 5:
                strValueOf = "REASON_CRASH_NATIVE";
                break;
            case 6:
                strValueOf = LogType.ANR_TYPE;
                break;
            case 7:
                strValueOf = "REASON_INITIALIZATION_FAILURE";
                break;
            case 8:
                strValueOf = "REASON_PERMISSION_CHANGE";
                break;
            case 9:
                strValueOf = "REASON_EXCESSIVE_RESOURCE_USAGE";
                break;
            case 10:
                strValueOf = "REASON_USER_REQUESTED";
                break;
            case 11:
                strValueOf = "REASON_USER_STOPPED";
                break;
            case 12:
                strValueOf = "REASON_DEPENDENCY_DIED";
                break;
            case 13:
                strValueOf = "REASON_OTHER_KILL_BY_SYSTEM";
                break;
            case 14:
                strValueOf = "REASON_FREEZER";
                break;
            case 15:
                strValueOf = "REASON_PACKAGE_STATE_CHANGE";
                break;
            case 16:
                strValueOf = "REASON_PACKAGE_UPDATED";
                break;
            default:
                strValueOf = String.valueOf(i);
                break;
        }
        sb.append(strValueOf);
        sb.append("\nimportance: ");
        int i2 = this.f;
        if (i2 == 100) {
            strValueOf2 = "FOREGROUND";
        } else if (i2 == 125) {
            strValueOf2 = "FOREGROUND_SERVICE";
        } else if (i2 == 200) {
            strValueOf2 = "VISIBLE";
        } else if (i2 == 230) {
            strValueOf2 = "PERCEPTIBLE";
        } else if (i2 == 300) {
            strValueOf2 = "SERVICE";
        } else if (i2 == 325) {
            strValueOf2 = "TOP_SLEEPING";
        } else if (i2 == 350) {
            strValueOf2 = "CANT_SAVE_STATE";
        } else if (i2 == 400) {
            strValueOf2 = "CACHE";
        } else if (i2 != 500) {
            strValueOf2 = i2 != 1000 ? String.valueOf(i2) : "GONE";
        } else {
            strValueOf2 = "EMPTY";
        }
        sb.append(strValueOf2);
        sb.append(" (");
        sb.append(i2);
        sb.append(")\n");
        String str = this.g;
        if (str != null) {
            ah0.a.a("description: ", str, "\n", sb);
        }
        sb.append("last signal: ");
        sb.append(this.d);
        sb.append("\nlast pid: ");
        sb.append(this.b);
        sb.append("\nlast exit time: ");
        long j = this.c;
        sb.append(j);
        sb.append(" ");
        sb.append(e.n(new Date(j)));
        sb.append("\nlast rss: ");
        sb.append(this.h);
        sb.append(" kB\nlast pss: ");
        return a50.a.d(sb, this.i, " kB\n");
    }
}
