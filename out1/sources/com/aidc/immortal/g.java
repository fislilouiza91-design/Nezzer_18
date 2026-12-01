package com.aidc.immortal;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f6265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f6267c;

    public g(Uri uri, String str, String[] strArr) {
        this.f6265a = strArr;
        this.f6266b = str;
        this.f6267c = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DaemonParams daemonParams = new DaemonParams();
            daemonParams.fileList = this.f6265a;
            daemonParams.processName = this.f6266b;
            daemonParams.tmpDirPath = b.f6251a;
            daemonParams.contentUri = this.f6267c;
            daemonParams.apiLevel = Build.VERSION.SDK_INT;
            boolean zExists = new File(a.a("L3N5c3RlbS9iaW4vYXBwX3Byb2Nlc3M2NA==")).exists();
            String str = a.a("ZXhwb3J0IENMQVNTUEFUSD0kQ0xBU1NQQVRIOg==") + b.f6253c + "\n";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.a("ZXhwb3J0IF9MRF9MSUJSQVJZX1BBVEg9L3N5c3RlbS8="));
            sb2.append(a.a("bGliNjQ="));
            sb2.append(a.a("LzovdmVuZG9yLw=="));
            sb2.append(a.a("bGliNjQ="));
            sb2.append(a.a("Lzo="));
            sb2.append(b.f6252b);
            sb2.append("\n");
            String string = sb2.toString();
            String str2 = a.a("ZXhwb3J0IExEX0xJQlJBUllfUEFUSD0vc3lzdGVtLw==") + a.a("bGliNjQ=") + a.a("LzovdmVuZG9yLw==") + a.a("bGliNjQ=") + a.a("Lzo=") + b.f6252b + "\n";
            StringBuilder sb3 = new StringBuilder();
            sb3.append(String.format(a.a("JXMgLyAlcyAlcyAtLWFwcGxpY2F0aW9uIC0tbmljZS1uYW1lPSVzIC0tZGFlbW9uICY="), zExists ? a.a("YXBwX3Byb2Nlc3M2NA==") : a.a("YXBwX3Byb2Nlc3M="), DaemonEntry.class.getName(), daemonParams, daemonParams.processName));
            sb3.append("\n");
            String string2 = sb3.toString();
            String str3 = System.getenv("PATH");
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            String[] strArrSplit = new String[0];
            if (str3 != null) {
                strArrSplit = str3.split(":");
            }
            if (strArrSplit.length == 0) {
                return;
            }
            for (String str4 : strArrSplit) {
                File file = new File(str4, a.a("c2g="));
                if (file.exists()) {
                    try {
                        ProcessBuilder processBuilderRedirectErrorStream = new ProcessBuilder(new String[0]).command(file.getPath()).redirectErrorStream(true);
                        processBuilderRedirectErrorStream.directory(new File("/"));
                        processBuilderRedirectErrorStream.environment().putAll(System.getenv());
                        Process processStart = processBuilderRedirectErrorStream.start();
                        OutputStream outputStream = processStart.getOutputStream();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), StandardCharsets.UTF_8));
                        outputStream.write(str.getBytes());
                        outputStream.flush();
                        outputStream.write(string.getBytes());
                        outputStream.flush();
                        outputStream.write(str2.getBytes());
                        outputStream.flush();
                        outputStream.write(string2.getBytes());
                        outputStream.flush();
                        outputStream.write((a.a("ZXhpdCAxNTYK") + "\n").getBytes());
                        outputStream.flush();
                        processStart.waitFor();
                        String strB = e.b(bufferedReader);
                        KLog.c("e", "format: " + string2, new Object[0]);
                        KLog.c("e", "app_process: result" + strB, new Object[0]);
                        return;
                    } catch (Exception e10) {
                        KLog.d("e", "start process error", e10, new Object[0]);
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            KLog.d("e", "start process error", th2, new Object[0]);
        }
    }
}
