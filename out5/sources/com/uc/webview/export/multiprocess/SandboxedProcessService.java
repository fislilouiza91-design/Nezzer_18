package com.uc.webview.export.multiprocess;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import aq0.a0;
import com.uc.webview.export.media.MessageID;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SandboxedProcessService extends Service {
    private static int l;
    private boolean a;
    private boolean b;
    private Constructor c;
    private Method d;
    private Method e;
    private Method f;
    private IBinder g;
    private Object h;
    private Intent i;
    private final long[] j = {0, 0, 0};
    private final IChildProcessSetup.Stub k = new IChildProcessSetup.Stub() { // from class: com.uc.webview.export.multiprocess.SandboxedProcessService.1
        @Override // com.uc.webview.export.multiprocess.IChildProcessSetup
        @Api
        public IBinder preSetupConnection(Bundle bundle) {
            ParcelFileDescriptor[] parcelFileDescriptorArr;
            com.uc.webview.export.multiprocess.helper.d.b("Service", "preSetupConnection - %s", com.uc.webview.export.multiprocess.helper.e.a(bundle));
            if (SandboxedProcessService.this.i.getExtras() == null) {
                SandboxedProcessService.this.i.putExtras(bundle);
                SandboxedProcessService.this.a();
            }
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("dex.fd");
            Parcelable[] parcelableArray = bundle.getParcelableArray("lib.fd");
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundle.getParcelable("crash.fd");
            if (parcelableArray != null) {
                parcelFileDescriptorArr = new ParcelFileDescriptor[parcelableArray.length];
                System.arraycopy(parcelableArray, 0, parcelFileDescriptorArr, 0, parcelableArray.length);
            } else {
                parcelFileDescriptorArr = null;
            }
            com.uc.webview.export.multiprocess.helper.d.b("Service", "preSetupConnection, dex.fd: %s , lib.fd: %s, crash.fd: %s", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptor), com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptorArr), com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptor2));
            try {
                SandboxedProcessService.this.a(parcelFileDescriptor, parcelFileDescriptorArr, parcelFileDescriptor2);
                return SandboxedProcessService.this.g;
            } catch (Throwable th) {
                com.uc.webview.export.multiprocess.helper.d.a(6, "Service", "preSetupConnection.init exception", th);
                throw th;
            }
        }
    };

    @Api
    public SandboxedProcessService() {
    }

    @Override // android.app.Service
    @Api
    public IBinder onBind(Intent intent) {
        com.uc.webview.export.multiprocess.helper.d.b("Service", "onBind - intent: %s, extras: %s", intent, com.uc.webview.export.multiprocess.helper.e.a(intent.getExtras()));
        this.i = intent;
        stopSelf();
        a();
        return this.k;
    }

    @Override // android.app.Service
    @Api
    public void onCreate() {
        super.onCreate();
        com.uc.webview.export.multiprocess.helper.d.a(4, "Service", "onCreate", null);
    }

    @Override // android.app.Service
    @Api
    public void onDestroy() {
        com.uc.webview.export.multiprocess.helper.d.a(4, "Service", "SandboxedProcessService.onDestroy", null);
        super.onDestroy();
        if (this.g != null) {
            Method method = this.d;
            if (method != null) {
                try {
                    method.invoke(this.h, null);
                } catch (Throwable th) {
                    com.uc.webview.export.multiprocess.helper.d.a(6, "Service", "onDestroy: onDestroy failed.", th);
                }
            }
            this.h = null;
            this.g = null;
        }
        System.exit(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [android.content.Context, com.uc.webview.export.multiprocess.SandboxedProcessService] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Class, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.StringBuilder] */
    public final void a(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor[] parcelFileDescriptorArr, ParcelFileDescriptor parcelFileDescriptor2) {
        Method declaredMethod;
        DexFile dexFile;
        ?? cls;
        String str;
        Constructor declaredConstructor;
        boolean z;
        boolean z2;
        if (this.a) {
            return;
        }
        this.b = com.uc.webview.export.multiprocess.helper.b.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit 0/3 - setCrashSdkHostFd(%s)...", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptor2));
        if (parcelFileDescriptor2 == null) {
            com.uc.webview.export.multiprocess.helper.d.a(5, "Service", "setCrashSdkHostFd: crashFd is null", null);
        } else {
            String str2 = "com.uc.crashsdk.export.CrashApi";
            Object objA = a("com.uc.crashsdk.export.CrashApi");
            if (objA == null) {
                str2 = "com.uc2.crashsdk.export.CrashApi";
                objA = a("com.uc2.crashsdk.export.CrashApi");
            }
            if (objA == null) {
                com.uc.webview.export.multiprocess.helper.d.a(5, "Service", "setCrashSdkHostFd: api is null", null);
            } else {
                try {
                    Class<?> cls2 = Class.forName(str2);
                    try {
                        declaredMethod = cls2.getDeclaredMethod("setHostFd", ParcelFileDescriptor.class);
                    } catch (Throwable unused) {
                        declaredMethod = cls2.getDeclaredMethod("setIsolatedHostFd", ParcelFileDescriptor.class);
                    }
                    declaredMethod.invoke(objA, parcelFileDescriptor2);
                } catch (Throwable th) {
                    com.uc.webview.export.multiprocess.helper.d.a(5, "Service", "setCrashSdkHostFd: init crashsdk failed.", th);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.j[0] = jCurrentTimeMillis2 - jCurrentTimeMillis;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit 1/3 - initServiceClassIfNeeded(%s)...", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptor));
        String stringExtra = this.i.getStringExtra("dex.path");
        String stringExtra2 = this.i.getStringExtra("odex.path");
        String stringExtra3 = this.i.getStringExtra("lib.path");
        String stringExtra4 = this.i.getStringExtra("source.dir");
        String stringExtra5 = this.i.getStringExtra("source.dir.prior");
        String stringExtra6 = this.i.getStringExtra("dex.orgpath");
        if (TextUtils.isEmpty(stringExtra6)) {
            stringExtra6 = stringExtra;
        }
        boolean booleanExtra = this.i.getBooleanExtra("dex.dlloader.enable", false);
        boolean booleanExtra2 = this.i.getBooleanExtra("dex.vferropt.enable", false);
        if (TextUtils.isEmpty(stringExtra6)) {
            cls = 0;
        } else {
            try {
                if (this.b && stringExtra5 != null && new File(stringExtra5).exists()) {
                    dexFile = new DexFile(stringExtra5);
                    stringExtra4 = stringExtra4;
                } else {
                    dexFile = null;
                }
            } catch (Throwable th2) {
                com.uc.webview.export.multiprocess.helper.d.a(5, "Service", android.taobao.windvane.extra.uc.i.b("DexFile(", stringExtra5, ") exception"), th2);
            }
            String str3 = dexFile == null ? stringExtra4 : stringExtra5;
            try {
                com.uc.webview.base.loader.e eVar = new com.uc.webview.base.loader.e();
                eVar.b = booleanExtra;
                eVar.c = booleanExtra2;
                eVar.f = new File(stringExtra6);
                eVar.g = TextUtils.isEmpty(stringExtra2) ? null : new File(stringExtra2);
                eVar.h = TextUtils.isEmpty(stringExtra3) ? null : new File(stringExtra3);
                eVar.l = parcelFileDescriptor;
                eVar.i = str3;
                eVar.j = dexFile;
                eVar.k = new n();
                eVar.d = new m();
                ClassLoader classLoaderB = eVar.b();
                if (parcelFileDescriptor != null && this.b) {
                    this.i.putExtra("isolated", true);
                }
                cls = classLoaderB;
            } catch (Throwable th3) {
                a("new U4Loader failed.", th3);
                throw null;
            }
        }
        try {
            cls = cls != 0 ? Class.forName("org.chromium.content.app.ContentChildProcessService", false, cls) : Class.forName("org.chromium.content.app.ContentChildProcessService");
            try {
                try {
                    declaredConstructor = cls.getConstructor(null);
                } catch (Throwable unused2) {
                    declaredConstructor = cls.getDeclaredConstructor(null);
                }
                declaredConstructor.setAccessible(true);
                this.c = declaredConstructor;
                this.d = a(cls, MessageID.onDestroy, new Class[0]);
                this.f = a(cls, "initializeEngine", Context.class, ParcelFileDescriptor[].class);
                this.e = a(cls, "onBind", Intent.class);
                try {
                    this.h = this.c.newInstance(null);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    this.j[1] = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                    com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit 2/3 - doInitService(%s)...", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptorArr));
                    Object obj = this.h;
                    if (obj == null) {
                        a("doInitService: Service instance is null", new RuntimeException("Service instance is null"));
                        throw null;
                    }
                    try {
                        this.f.invoke(obj, getApplicationContext(), parcelFileDescriptorArr);
                        try {
                            this.i.putExtra("initTimes", String.format(Locale.getDefault(), "i0.%d,i1.%d,i2.%d", Long.valueOf(this.j[0]), Long.valueOf(this.j[1]), Long.valueOf(this.j[2])));
                            Intent intent = this.i;
                            com.uc.webview.export.multiprocess.helper.d.b("Service", "doInitService, intent: %s, extras: %s", intent, com.uc.webview.export.multiprocess.helper.e.a(intent.getExtras()));
                            this.g = (IBinder) this.e.invoke(this.h, this.i);
                            this.j[2] = System.currentTimeMillis() - jCurrentTimeMillis3;
                            com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit done - times: %s", String.format(Locale.getDefault(), "i0.%d,i1.%d,i2.%d", Long.valueOf(this.j[0]), Long.valueOf(this.j[1]), Long.valueOf(this.j[2])));
                            if (this.h == null) {
                                z = false;
                                z2 = true;
                            } else {
                                z = false;
                                z2 = true;
                                com.uc.webview.export.multiprocess.helper.d.b("Service", "main process version: %s, %s", this.i.getStringExtra("info.sdk.version"), this.i.getStringExtra("info.core.version"));
                            }
                            a(com.uc.webview.export.multiprocess.helper.d.b, z);
                            this.a = z2;
                        } catch (Exception e) {
                            a("doInitService: invoke onBind failed.", e);
                            throw null;
                        }
                    } catch (Exception e2) {
                        StringBuilder sb = new StringBuilder("doInitService: invoke ");
                        sb.append(this.f);
                        sb.append(" of ");
                        a(androidx.core.util.c.a(sb, " failed.", this.h), e2);
                        throw null;
                    }
                } catch (Exception e3) {
                    a("init service class with " + cls + " failed", e3);
                    throw null;
                }
            } catch (Throwable th4) {
                a("getConstructor from " + cls + " failure", th4);
                throw null;
            }
        } catch (Throwable th5) {
            StringBuilder sb2 = new StringBuilder("Class.forName(org.chromium.content.app.ContentChildProcessService");
            if (cls == 0) {
                str = "";
            } else {
                str = ", " + cls;
            }
            a(a0.b(sb2, str, ") failed."), th5);
            throw null;
        }
    }

    private static Object a(String str) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod("getInstance", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a(String str, Throwable th) {
        com.uc.webview.export.multiprocess.helper.d.a(6, "Service", str, th);
        a(true, true);
        throw new Error(str, th);
    }

    private Method a(Class cls, String str, Class... clsArr) {
        try {
            try {
                Method method = cls.getMethod(str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable th) {
                a("method " + str + " not found in class " + cls, th);
                throw null;
            }
        } catch (Throwable unused) {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Intent intent = this.i;
        if (intent.getExtras() == null) {
            com.uc.webview.export.multiprocess.helper.d.a(4, "Service", "tryToHandleIntent - extras is null(maybe in pre startup mode), init delay", null);
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.b = intent.getBooleanExtra("log.enable", false);
        String stringExtra = intent.getStringExtra("org.chromium.base.process_launcher.proc_type");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "Render";
        }
        String stringExtra2 = intent.getStringExtra("org.chromium.base.process_launcher.browser_proc_name");
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = "Unknown";
        }
        int intExtra = intent.getIntExtra("proc.id", 0);
        int intExtra2 = intent.getIntExtra("org.chromium.base.process_launcher.browser_proc_pid", 0);
        StringBuilder sb = new StringBuilder("[");
        sb.append(stringExtra);
        sb.append(stringExtra.startsWith("Render") ? Integer.valueOf(intExtra) : "");
        sb.append("]");
        sb.append(com.uc.webview.export.multiprocess.helper.d.a);
        com.uc.webview.export.multiprocess.helper.d.a = sb.toString();
        com.uc.webview.export.multiprocess.helper.d.c = intExtra2;
        int i = l + 1;
        l = i;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "tryToHandleIntent - %s, call count %d, %s", stringExtra2, Integer.valueOf(i), intent);
    }

    private void a(boolean z, boolean z2) {
        String string;
        String string2;
        String[] stringArrayExtra;
        String stringExtra = this.i.getStringExtra("dex.path");
        String stringExtra2 = this.i.getStringExtra("odex.path");
        String stringExtra3 = this.i.getStringExtra("lib.path");
        String stringExtra4 = this.i.getStringExtra("source.dir");
        String stringExtra5 = this.i.getStringExtra("source.dir.prior");
        int i = 6;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "core info:\n        dexPath: %s\n       odexPath: %s\n        libPath: %s\n      sourceDir: %s\n sourceDirPrior: %s\n     isIsolated: %b", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, Boolean.valueOf(this.b));
        if (!z || this.b) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add(stringExtra);
        arrayList.add(stringExtra2);
        arrayList.add(stringExtra4);
        arrayList.add(stringExtra5);
        arrayList.add(stringExtra3);
        if (!TextUtils.isEmpty(stringExtra3) && !stringExtra3.equals(getApplicationInfo().nativeLibraryDir) && (stringArrayExtra = this.i.getStringArrayExtra("info.core.libs")) != null) {
            for (String str : stringArrayExtra) {
                if (!TextUtils.isEmpty(str)) {
                    if (str.endsWith(".so")) {
                        arrayList.add(new File(stringExtra3, str).getPath());
                    } else {
                        arrayList.add(new File(stringExtra3, android.taobao.windvane.extra.uc.i.b("lib", str, ".so")).getPath());
                    }
                }
            }
        }
        com.uc.webview.export.multiprocess.helper.d.a(4, "Service", "file info:", null);
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str2)) {
                com.uc.webview.export.multiprocess.helper.d.b("Service", " %s", str2);
                try {
                    File file = new File(str2);
                    if (!file.exists()) {
                        com.uc.webview.export.multiprocess.helper.d.a(i, "Service", " | not exists", null);
                    } else if (file.isDirectory()) {
                        com.uc.webview.export.multiprocess.helper.d.a(i, "Service", " | is directory", null);
                    } else if (!file.isFile()) {
                        com.uc.webview.export.multiprocess.helper.d.a(i, "Service", " | is not file", null);
                    } else {
                        Long lValueOf = Long.valueOf(file.length());
                        long jLastModified = file.lastModified();
                        try {
                            string = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(jLastModified));
                        } catch (Throwable unused) {
                            string = Long.toString(jLastModified);
                        }
                        com.uc.webview.export.multiprocess.helper.d.b("Service", " | size: %d, last modify time: %s", lValueOf, string);
                        if (z2) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i2 = fileInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                } else {
                                    messageDigest.update(bArr, 0, i2);
                                }
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            sb.append(" |  md5: ");
                            if (bArrDigest != null && bArrDigest.length != 0) {
                                StringBuilder sb2 = new StringBuilder(bArrDigest.length);
                                for (byte b : bArrDigest) {
                                    sb2.append(Integer.toString((b & 255) + 256, 16).substring(1));
                                }
                                string2 = sb2.toString();
                            } else {
                                string2 = "";
                            }
                            sb.append(string2);
                            com.uc.webview.export.multiprocess.helper.d.a(4, "Service", sb.toString(), null);
                            fileInputStream.close();
                        }
                        i = 6;
                    }
                } catch (Throwable th) {
                    com.uc.webview.export.multiprocess.helper.d.a(6, "Service", " | get info exception", th);
                }
            }
        }
    }
}
