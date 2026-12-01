package wk;

import ag0.i;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import aq0.a0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.splitinstall.internal.f0;
import com.google.android.play.core.splitinstall.internal.i0;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: wk.a$a, reason: collision with other inner class name */
    public class C0225a extends c {
    }

    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Context f16825c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashMap f16826d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f16827e;

        public static String a(String str) throws Throwable {
            Process processStart;
            int i10;
            int i11;
            int i12;
            StringBuilder sb2 = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            arrayList.add("logcat");
            arrayList.add("-d");
            if (i0.d(str)) {
                sb2.append("logcat main: \n");
            } else {
                sb2.append("logcat " + str + ": \n");
                arrayList.add("-b");
                arrayList.add(str);
            }
            arrayList.add("-v");
            arrayList.add("threadtime");
            arrayList.add("-t");
            arrayList.add(String.valueOf(100));
            BufferedReader bufferedReader = null;
            try {
                processStart = new ProcessBuilder(new String[0]).command(arrayList).redirectErrorStream(true).start();
            } catch (Exception unused) {
                processStart = null;
            }
            if (processStart == null) {
                sb2.append("[DEBUG] exec logcat failed!\n");
            } else {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processStart.getInputStream()), AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                    i11 = 0;
                    i12 = 0;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            i11++;
                            if (i12 < 100) {
                                sb2.append(line + "\n");
                                i12++;
                            }
                        } catch (Exception unused2) {
                            i10 = i12;
                            bufferedReader = bufferedReader2;
                            hl.a.a(bufferedReader);
                            i12 = i10;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            hl.a.a(bufferedReader);
                            throw th;
                        }
                    }
                    hl.a.a(bufferedReader2);
                } catch (Exception unused3) {
                    i10 = 0;
                    i11 = 0;
                } catch (Throwable th3) {
                    th = th3;
                }
                sb2.append(String.format("[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            sb2.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            return sb2.toString();
        }

        public final String b() throws Throwable {
            char c10;
            File[] fileArrListFiles;
            ByteArrayOutputStream byteArrayOutputStream;
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n");
            sb3.append(String.format("Basic Information: 'pid: %d/tid: %d/logver: 2/time: %s/cpu: %s/cpu hardware: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), Long.valueOf(this.f16824b), Build.CPU_ABI, Build.HARDWARE));
            sb3.append(String.format("Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)));
            sb3.append(String.format(a0.b(new StringBuilder("Build fingerprint: '"), Build.FINGERPRINT, "'\n"), new Object[0]));
            sb3.append("Runtime Information: 'start: " + wk.b.a().f16832b + "/maxheap: " + Runtime.getRuntime().maxMemory() + "'\n");
            String str = bl.b.f4557m.f4561d;
            String str2 = Build.ID;
            StringBuilder sbC = i.c("Application Information: 'version: ", str, "/subversion: ", str, "/buildseq: ");
            sbC.append(str2);
            sbC.append("'\n");
            sb3.append(sbC.toString());
            sb3.append("BizErrorReporterSDK Information: 'version: 1.0.0.0/nativeseq: 160509105620/javaseq: /target: beta'\n");
            sb3.append("Report Name: " + this.f16823a + "\n");
            sb3.append("UUID: " + UUID.randomUUID().toString().toLowerCase() + "\n");
            sb3.append("Log Type: " + this.f16827e + "\n");
            sb3.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            sb2.append(sb3.toString());
            C0225a c0225a = (C0225a) this;
            Throwable th2 = c0225a.f16828f;
            StringBuilder sb4 = new StringBuilder();
            Thread thread = c0225a.f16829g;
            StringBuilder sb5 = new StringBuilder();
            try {
                wk.b bVarA = wk.b.a();
                c10 = 0;
                try {
                    Context context = c0225a.f16825c;
                    String strE = bVarA.f16833c;
                    if (strE == null) {
                        try {
                            strE = hl.a.h().trim();
                        } catch (Exception unused) {
                            strE = null;
                        }
                        if (i0.d(strE)) {
                            strE = hl.a.e(context);
                        }
                        bVarA.f16833c = strE;
                    }
                    sb5.append("Process Name: '" + strE + "' \n");
                    if (thread != null) {
                        sb5.append("Thread Name: '" + thread.getName() + "' \n");
                    } else {
                        sb5.append("Thread Name: 'adapter no thread name' \n");
                    }
                    sb5.append("Back traces starts.\n");
                    try {
                        if (th2 != null) {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                th2.printStackTrace(new PrintStream(byteArrayOutputStream));
                                sb5.append(byteArrayOutputStream.toString());
                            } catch (Exception unused2) {
                            } catch (Throwable th3) {
                                th = th3;
                                hl.a.a(byteArrayOutputStream);
                                throw th;
                            }
                        } else {
                            String str3 = c0225a.f16830h;
                            if (str3 != null) {
                                sb5.append(str3);
                                sb5.append("\n");
                            } else {
                                sb5.append("无内容");
                            }
                            byteArrayOutputStream = null;
                        }
                    } catch (Exception unused3) {
                        byteArrayOutputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        byteArrayOutputStream = null;
                    }
                    hl.a.a(byteArrayOutputStream);
                    sb5.append("Back traces end.\n");
                    sb5.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                } catch (Exception unused4) {
                }
            } catch (Exception unused5) {
                c10 = 0;
            }
            if (thread != null) {
                try {
                    sb5.append(c.c(thread));
                } catch (Exception unused6) {
                }
            }
            sb5.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            sb4.append(sb5.toString());
            StringBuilder sb6 = new StringBuilder();
            HashMap map = c0225a.f16826d;
            if (map != null && !map.isEmpty()) {
                try {
                    sb6.append("extrainfo:\n");
                    for (String str4 : c0225a.f16826d.keySet()) {
                        Object obj = c0225a.f16826d.get(str4);
                        Object[] objArr = new Object[2];
                        objArr[c10] = str4;
                        objArr[1] = obj;
                        sb6.append(String.format("%s: %s\n", objArr));
                    }
                } catch (Exception unused7) {
                }
                sb6.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }
            sb4.append(sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            try {
                sb7.append("meminfo:\n");
                sb7.append(i0.c(hl.a.g(new File("/proc/meminfo")).trim(), CodeInputView.EMPTY_TEXT) + "\n");
                sb7.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            } catch (Exception unused8) {
            }
            try {
                sb7.append("status:\n");
                sb7.append(i0.c(hl.a.g(new File("/proc/self/status")).trim(), CodeInputView.EMPTY_TEXT) + "\n");
                sb7.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            } catch (Exception unused9) {
            }
            try {
                sb7.append("virtual machine:\nMaxMemory: " + Runtime.getRuntime().maxMemory() + " TotalMemory: " + Runtime.getRuntime().totalMemory() + " FreeMemory: " + Runtime.getRuntime().freeMemory() + "\n");
            } catch (Exception unused10) {
            }
            sb7.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            sb4.append(sb7.toString());
            sb4.append("storageinfo:\n" + hl.a.c(c0225a.f16825c) + "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            StringBuilder sb8 = new StringBuilder();
            try {
                fileArrListFiles = new File("/proc/self/fd").listFiles();
                try {
                    if (fileArrListFiles != null) {
                        Object[] objArr2 = new Object[2];
                        objArr2[c10] = Integer.valueOf(fileArrListFiles.length);
                        objArr2[1] = 1024;
                        sb8.append(String.format("opened file count: %d, write limit: %d.\n", objArr2));
                    } else {
                        sb8.append("[DEBUG] listFiles failed!\n");
                    }
                } catch (Exception unused11) {
                }
            } catch (Exception unused12) {
                fileArrListFiles = null;
            }
            if (fileArrListFiles != null) {
                try {
                    if (fileArrListFiles.length >= 1024) {
                        sb8.append("opened files:\n");
                        StringBuilder sb9 = new StringBuilder();
                        try {
                            for (File file : fileArrListFiles) {
                                sb9.append(file.getName());
                                sb9.append(" -> ");
                                sb9.append(file.getCanonicalPath());
                                sb9.append("\n");
                            }
                        } catch (Exception unused13) {
                        }
                        sb8.append(sb9.toString());
                    }
                } catch (Exception unused14) {
                }
            }
            sb8.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            sb4.append(sb8.toString());
            if (th2 instanceof OutOfMemoryError) {
                sb4.append("appliction meminfo:\n" + hl.a.b(c0225a.f16825c) + "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }
            sb4.append(a(null) + a("events"));
            sb2.append(sb4.toString());
            Object[] objArr3 = new Object[4];
            objArr3[c10] = 0L;
            objArr3[1] = 0L;
            objArr3[2] = 0L;
            objArr3[3] = 0L;
            sb2.append(String.format("Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", objArr3).concat("log end: " + a.b(System.currentTimeMillis()) + "\n"));
            return sb2.toString();
        }
    }

    public class c extends b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Throwable f16828f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Thread f16829g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f16830h;

        public static String c(Thread thread) {
            StringBuilder sb2 = new StringBuilder();
            try {
                sb2.append("Thread Name: '" + thread.getName() + "'\n");
                sb2.append(String.format("\"%s\" prio=%d tid=%d %s\n", thread.getName(), Integer.valueOf(thread.getPriority()), Long.valueOf(thread.getId()), thread.getState()));
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    sb2.append("\tat " + stackTraceElement.toString() + "\n");
                }
            } catch (Exception unused) {
            }
            return sb2.toString();
        }
    }

    public static xk.b a(Context context, xk.a aVar) {
        xk.b bVar = new xk.b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        bl.b bVar2 = bl.b.f4557m;
        String str = bVar2.f4560c;
        String str2 = bVar2.f4561d;
        String strReplace = str2 != null ? str2.replace("_", "&#95;") : CodeInputView.EMPTY_TEXT;
        String strReplace2 = "catch".replace("_", "&#95;");
        StringBuilder sbC = i.c("BizErrorReporterSDK_1.0.0.0_df_df_df_df_", str, "_", strReplace, "_");
        sbC.append(String.valueOf(jCurrentTimeMillis));
        sbC.append("_");
        sbC.append(b(jCurrentTimeMillis));
        sbC.append("_");
        sbC.append(i0.c(strReplace2, "df"));
        sbC.append("_BUSINESS.log");
        String string = sbC.toString();
        C0225a c0225a = new C0225a();
        Throwable th2 = aVar.f16940k;
        c0225a.f16828f = th2;
        c0225a.f16829g = aVar.f16941l;
        String str3 = aVar.f16939j;
        c0225a.f16830h = str3;
        if (c0225a.f16826d == null) {
            c0225a.f16826d = new HashMap();
        }
        String str4 = aVar.f16932c;
        if (str4 != null) {
            c0225a.f16826d.put("exceptionId", str4);
        }
        String str5 = aVar.f16933d;
        if (str5 != null) {
            c0225a.f16826d.put("exceptionCode", str5);
        }
        String str6 = aVar.f16934e;
        if (str6 != null) {
            c0225a.f16826d.put("exceptionVersion", str6);
        }
        String str7 = aVar.f16935f;
        if (str7 != null) {
            c0225a.f16826d.put("exceptionArg1", str7);
        }
        String str8 = aVar.f16936g;
        if (str8 != null) {
            c0225a.f16826d.put("exceptionArg2", str8);
        }
        String str9 = aVar.f16937h;
        if (str9 != null) {
            c0225a.f16826d.put("exceptionArg3", str9);
        }
        if (th2 != null && str3 != null) {
            c0225a.f16826d.put("exceptionDetail", str3);
        }
        Map<String, Object> map = aVar.f16938i;
        if (map != null && map.size() > 0) {
            c0225a.f16826d.putAll(map);
        }
        c0225a.f16825c = context;
        c0225a.f16823a = string;
        c0225a.f16824b = jCurrentTimeMillis;
        c0225a.f16827e = "BUSINESS";
        try {
            bVar.f16942a = hl.b.b(f0.c(c0225a.b().getBytes()));
            bVar.f16944c = String.valueOf(aVar.f16931b);
            bVar.f16943b = aVar.f16930a;
            bVar.f16945d = 61005;
            bVar.f16946e = "MOTU_REPORTER_SDK_3.0.0_PRIVATE_COMPRESS";
            return bVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(long j10) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
            return simpleDateFormat.format(new Date(j10));
        } catch (Exception unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
