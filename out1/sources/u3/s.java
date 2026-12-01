package u3;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f16385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f16386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f16387c;

    public static Context a() {
        Context context = f16385a;
        if (context != null) {
            return context;
        }
        synchronized (s.class) {
            Context context2 = f16385a;
            if (context2 != null) {
                return context2;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                f16385a = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e10) {
                ALog.g("awcn.Utils", "getAppContext", null, e10, new Object[0]);
            }
            return f16385a;
        }
    }

    public static String b() {
        String str;
        String str2 = f16387c;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        f16387c = str;
        return str;
    }

    public static String c(Context context) {
        if (context == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
        } catch (PackageManager.NameNotFoundException unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static float d() {
        boolean z10 = NetworkStatusHelper.f3968a;
        NetworkStatusHelper.NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        float f10 = (networkStatus == NetworkStatusHelper.NetworkStatus.G4 || networkStatus == NetworkStatusHelper.NetworkStatus.G5 || networkStatus == NetworkStatusHelper.NetworkStatus.WIFI) ? 0.8f : 1.0f;
        j3.c cVar = j3.c.b.f14185a;
        cVar.getClass();
        return (anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.G2 ? 1 : cVar.f14178a) == NetworkSpeed.Fast.getCode() ? f10 * 0.75f : f10;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8 A[Catch: all -> 0x0102, Exception -> 0x0104, TryCatch #0 {all -> 0x0102, blocks: (B:24:0x00a3, B:25:0x00c2, B:27:0x00c8, B:29:0x00d7, B:31:0x00e0, B:33:0x00f0, B:54:0x0121), top: B:74:0x0081 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0130 A[Catch: IOException -> 0x012c, TRY_LEAVE, TryCatch #10 {IOException -> 0x012c, blocks: (B:56:0x0128, B:60:0x0130), top: B:85:0x0128 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0145 A[Catch: IOException -> 0x0141, TRY_LEAVE, TryCatch #3 {IOException -> 0x0141, blocks: (B:65:0x013d, B:69:0x0145), top: B:76:0x013d }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String e(Context context, int i10) throws Throwable {
        String str;
        BufferedReader bufferedReader;
        DataOutputStream dataOutputStream;
        String line;
        String[] strArrSplit;
        String str2 = CodeInputView.EMPTY_TEXT;
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == i10) {
                            str = next.processName;
                            break;
                        }
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return str;
                }
                String strA = androidx.appcompat.view.menu.c.a(i10, "ps  |  grep  ");
                try {
                    try {
                        Process processExec = Runtime.getRuntime().exec("sh");
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                            try {
                                dataOutputStream.writeBytes(strA + "  &\n");
                                dataOutputStream.flush();
                                dataOutputStream.writeBytes("exit\n");
                                processExec.waitFor();
                                while (true) {
                                    line = bufferedReader.readLine();
                                    if (line == null) {
                                        strArrSplit = line.replaceAll("\\s+", "  ").split("  ");
                                        if (strArrSplit.length < 9 && !TextUtils.isEmpty(strArrSplit[1]) && strArrSplit[1].trim().equals(String.valueOf(i10))) {
                                            str2 = strArrSplit[8];
                                            try {
                                                bufferedReader.close();
                                                dataOutputStream.close();
                                                break;
                                            } catch (IOException e10) {
                                                ALog.d("awcn.Utils", "getProcessNameNew ", null, e10, new Object[0]);
                                                break;
                                            }
                                        }
                                    } else {
                                        try {
                                            bufferedReader.close();
                                            dataOutputStream.close();
                                            break;
                                        } catch (IOException e11) {
                                            ALog.d("awcn.Utils", "getProcessNameNew ", null, e11, new Object[0]);
                                        }
                                    }
                                }
                            } catch (Exception e12) {
                                e = e12;
                                ALog.d("awcn.Utils", "getProcessNameNew ", null, e, new Object[0]);
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                        if (dataOutputStream != null) {
                                            dataOutputStream.close();
                                        }
                                    } catch (IOException e13) {
                                        ALog.d("awcn.Utils", "getProcessNameNew ", null, e13, new Object[0]);
                                    }
                                } else if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                            dataOutputStream = null;
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = null;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (dataOutputStream != null) {
                                        dataOutputStream.close();
                                    }
                                } catch (IOException e15) {
                                    ALog.d("awcn.Utils", "getProcessNameNew ", null, e15, new Object[0]);
                                    throw th;
                                }
                            } else if (dataOutputStream != null) {
                                dataOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e16) {
                    e = e16;
                    bufferedReader = null;
                    dataOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                    dataOutputStream = null;
                }
                return str2;
            }
            y2.a.f17057a.commitStat(new ExceptionStatistic(-108, q.b(g.a(-108), ":", "BuildVersion=" + String.valueOf(Build.VERSION.SDK_INT)), "rt"));
        } catch (Exception e17) {
            y2.a.f17057a.commitStat(new ExceptionStatistic(-108, e17.toString(), "rt"));
        }
        str = CodeInputView.EMPTY_TEXT;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA2 = androidx.appcompat.view.menu.c.a(i10, "ps  |  grep  ");
        Process processExec2 = Runtime.getRuntime().exec("sh");
        bufferedReader = new BufferedReader(new InputStreamReader(processExec2.getInputStream()));
        dataOutputStream = new DataOutputStream(processExec2.getOutputStream());
        dataOutputStream.writeBytes(strA2 + "  &\n");
        dataOutputStream.flush();
        dataOutputStream.writeBytes("exit\n");
        processExec2.waitFor();
        while (true) {
            line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                dataOutputStream.close();
                break;
            }
            strArrSplit = line.replaceAll("\\s+", "  ").split("  ");
            if (strArrSplit.length < 9) {
            }
        }
        return str2;
    }

    public static Object f(String str, String str2, Class<?>[] clsArr, Object... objArr) throws Exception {
        Class<?> cls = Class.forName(str);
        Method declaredMethod = clsArr != null ? cls.getDeclaredMethod(str2, clsArr) : cls.getDeclaredMethod(str2, new Class[0]);
        if (declaredMethod == null) {
            return null;
        }
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(cls, objArr);
    }

    public static boolean g() {
        Boolean bool = f16386b;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = false;
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            zEquals = "harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable unused) {
        }
        Boolean bool2 = new Boolean(zEquals);
        f16386b = bool2;
        return bool2.booleanValue();
    }
}
