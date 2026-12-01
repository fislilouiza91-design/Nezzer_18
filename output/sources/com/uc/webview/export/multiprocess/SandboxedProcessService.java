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
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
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

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f49311l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f49312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f49313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Constructor f49314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f49315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Method f49316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Method f49317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IBinder f49318g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f49319h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Intent f49320i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long[] f49321j = {0, 0, 0};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final IChildProcessSetup.Stub f49322k = new IChildProcessSetup.Stub() { // from class: com.uc.webview.export.multiprocess.SandboxedProcessService.1
        @Override // com.uc.webview.export.multiprocess.IChildProcessSetup
        @Api
        public IBinder preSetupConnection(Bundle bundle) {
            ParcelFileDescriptor[] parcelFileDescriptorArr;
            com.uc.webview.export.multiprocess.helper.d.b("Service", "preSetupConnection - %s", com.uc.webview.export.multiprocess.helper.e.a(bundle));
            if (SandboxedProcessService.this.f49320i.getExtras() == null) {
                SandboxedProcessService.this.f49320i.putExtras(bundle);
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
                return SandboxedProcessService.this.f49318g;
            } catch (Throwable th2) {
                com.uc.webview.export.multiprocess.helper.d.a(6, "Service", "preSetupConnection.init exception", th2);
                throw th2;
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
        this.f49320i = intent;
        stopSelf();
        a();
        return this.f49322k;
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
        if (this.f49318g != null) {
            Method method = this.f49315d;
            if (method != null) {
                try {
                    method.invoke(this.f49319h, null);
                } catch (Throwable th2) {
                    com.uc.webview.export.multiprocess.helper.d.a(6, "Service", "onDestroy: onDestroy failed.", th2);
                }
            }
            this.f49319h = null;
            this.f49318g = null;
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
        boolean z12;
        boolean z13;
        if (this.f49312a) {
            return;
        }
        this.f49313b = com.uc.webview.export.multiprocess.helper.b.a();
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
                } catch (Throwable th2) {
                    com.uc.webview.export.multiprocess.helper.d.a(5, "Service", "setCrashSdkHostFd: init crashsdk failed.", th2);
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        this.f49321j[0] = jCurrentTimeMillis2 - jCurrentTimeMillis;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit 1/3 - initServiceClassIfNeeded(%s)...", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptor));
        String stringExtra = this.f49320i.getStringExtra("dex.path");
        String stringExtra2 = this.f49320i.getStringExtra("odex.path");
        String stringExtra3 = this.f49320i.getStringExtra("lib.path");
        String stringExtra4 = this.f49320i.getStringExtra("source.dir");
        String stringExtra5 = this.f49320i.getStringExtra("source.dir.prior");
        String stringExtra6 = this.f49320i.getStringExtra("dex.orgpath");
        if (TextUtils.isEmpty(stringExtra6)) {
            stringExtra6 = stringExtra;
        }
        boolean booleanExtra = this.f49320i.getBooleanExtra("dex.dlloader.enable", false);
        boolean booleanExtra2 = this.f49320i.getBooleanExtra("dex.vferropt.enable", false);
        if (TextUtils.isEmpty(stringExtra6)) {
            cls = 0;
        } else {
            try {
                if (this.f49313b && stringExtra5 != null && new File(stringExtra5).exists()) {
                    dexFile = new DexFile(stringExtra5);
                    stringExtra4 = stringExtra4;
                } else {
                    dexFile = null;
                }
            } catch (Throwable th3) {
                com.uc.webview.export.multiprocess.helper.d.a(5, "Service", android.taobao.windvane.extra.uc.i.b("DexFile(", stringExtra5, ") exception"), th3);
            }
            String str3 = dexFile == null ? stringExtra4 : stringExtra5;
            try {
                com.uc.webview.base.loader.e eVar = new com.uc.webview.base.loader.e();
                eVar.f49223b = booleanExtra;
                eVar.f49224c = booleanExtra2;
                eVar.f49227f = new File(stringExtra6);
                eVar.f49228g = TextUtils.isEmpty(stringExtra2) ? null : new File(stringExtra2);
                eVar.f49229h = TextUtils.isEmpty(stringExtra3) ? null : new File(stringExtra3);
                eVar.f49233l = parcelFileDescriptor;
                eVar.f49230i = str3;
                eVar.f49231j = dexFile;
                eVar.f49232k = new n();
                eVar.f49225d = new m();
                ClassLoader classLoaderB = eVar.b();
                if (parcelFileDescriptor != null && this.f49313b) {
                    this.f49320i.putExtra("isolated", true);
                }
                cls = classLoaderB;
            } catch (Throwable th4) {
                a("new U4Loader failed.", th4);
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
                this.f49314c = declaredConstructor;
                this.f49315d = a(cls, MessageID.onDestroy, new Class[0]);
                this.f49317f = a(cls, "initializeEngine", Context.class, ParcelFileDescriptor[].class);
                this.f49316e = a(cls, "onBind", Intent.class);
                try {
                    this.f49319h = this.f49314c.newInstance(null);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    this.f49321j[1] = jCurrentTimeMillis3 - jCurrentTimeMillis2;
                    com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit 2/3 - doInitService(%s)...", com.uc.webview.export.multiprocess.helper.e.a(parcelFileDescriptorArr));
                    Object obj = this.f49319h;
                    if (obj == null) {
                        a("doInitService: Service instance is null", new RuntimeException("Service instance is null"));
                        throw null;
                    }
                    try {
                        this.f49317f.invoke(obj, getApplicationContext(), parcelFileDescriptorArr);
                        try {
                            this.f49320i.putExtra("initTimes", String.format(Locale.getDefault(), "i0.%d,i1.%d,i2.%d", Long.valueOf(this.f49321j[0]), Long.valueOf(this.f49321j[1]), Long.valueOf(this.f49321j[2])));
                            Intent intent = this.f49320i;
                            com.uc.webview.export.multiprocess.helper.d.b("Service", "doInitService, intent: %s, extras: %s", intent, com.uc.webview.export.multiprocess.helper.e.a(intent.getExtras()));
                            this.f49318g = (IBinder) this.f49316e.invoke(this.f49319h, this.f49320i);
                            this.f49321j[2] = System.currentTimeMillis() - jCurrentTimeMillis3;
                            com.uc.webview.export.multiprocess.helper.d.b("Service", "doInit done - times: %s", String.format(Locale.getDefault(), "i0.%d,i1.%d,i2.%d", Long.valueOf(this.f49321j[0]), Long.valueOf(this.f49321j[1]), Long.valueOf(this.f49321j[2])));
                            if (this.f49319h == null) {
                                z12 = false;
                                z13 = true;
                            } else {
                                z12 = false;
                                z13 = true;
                                com.uc.webview.export.multiprocess.helper.d.b("Service", "main process version: %s, %s", this.f49320i.getStringExtra("info.sdk.version"), this.f49320i.getStringExtra("info.core.version"));
                            }
                            a(com.uc.webview.export.multiprocess.helper.d.f49351b, z12);
                            this.f49312a = z13;
                        } catch (Exception e12) {
                            a("doInitService: invoke onBind failed.", e12);
                            throw null;
                        }
                    } catch (Exception e13) {
                        StringBuilder sb2 = new StringBuilder("doInitService: invoke ");
                        sb2.append(this.f49317f);
                        sb2.append(" of ");
                        a(androidx.core.util.c.a(sb2, " failed.", this.f49319h), e13);
                        throw null;
                    }
                } catch (Exception e14) {
                    a("init service class with " + cls + " failed", e14);
                    throw null;
                }
            } catch (Throwable th5) {
                a("getConstructor from " + cls + " failure", th5);
                throw null;
            }
        } catch (Throwable th6) {
            StringBuilder sb3 = new StringBuilder("Class.forName(org.chromium.content.app.ContentChildProcessService");
            if (cls == 0) {
                str = "";
            } else {
                str = AVFSCacheConstants.COMMA_SEP + cls;
            }
            a(a0.b(sb3, str, ") failed."), th6);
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

    private void a(String str, Throwable th2) {
        com.uc.webview.export.multiprocess.helper.d.a(6, "Service", str, th2);
        a(true, true);
        throw new Error(str, th2);
    }

    private Method a(Class cls, String str, Class... clsArr) {
        try {
            try {
                Method method = cls.getMethod(str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable th2) {
                a("method " + str + " not found in class " + cls, th2);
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
        Intent intent = this.f49320i;
        if (intent.getExtras() == null) {
            com.uc.webview.export.multiprocess.helper.d.a(4, "Service", "tryToHandleIntent - extras is null(maybe in pre startup mode), init delay", null);
            return;
        }
        com.uc.webview.export.multiprocess.helper.d.f49351b = intent.getBooleanExtra("log.enable", false);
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
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(stringExtra);
        sb2.append(stringExtra.startsWith("Render") ? Integer.valueOf(intExtra) : "");
        sb2.append("]");
        sb2.append(com.uc.webview.export.multiprocess.helper.d.f49350a);
        com.uc.webview.export.multiprocess.helper.d.f49350a = sb2.toString();
        com.uc.webview.export.multiprocess.helper.d.f49352c = intExtra2;
        int i12 = f49311l + 1;
        f49311l = i12;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "tryToHandleIntent - %s, call count %d, %s", stringExtra2, Integer.valueOf(i12), intent);
    }

    private void a(boolean z12, boolean z13) {
        String string;
        String string2;
        String[] stringArrayExtra;
        String stringExtra = this.f49320i.getStringExtra("dex.path");
        String stringExtra2 = this.f49320i.getStringExtra("odex.path");
        String stringExtra3 = this.f49320i.getStringExtra("lib.path");
        String stringExtra4 = this.f49320i.getStringExtra("source.dir");
        String stringExtra5 = this.f49320i.getStringExtra("source.dir.prior");
        int i12 = 6;
        com.uc.webview.export.multiprocess.helper.d.b("Service", "core info:\n        dexPath: %s\n       odexPath: %s\n        libPath: %s\n      sourceDir: %s\n sourceDirPrior: %s\n     isIsolated: %b", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, Boolean.valueOf(this.f49313b));
        if (!z12 || this.f49313b) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add(stringExtra);
        arrayList.add(stringExtra2);
        arrayList.add(stringExtra4);
        arrayList.add(stringExtra5);
        arrayList.add(stringExtra3);
        if (!TextUtils.isEmpty(stringExtra3) && !stringExtra3.equals(getApplicationInfo().nativeLibraryDir) && (stringArrayExtra = this.f49320i.getStringArrayExtra("info.core.libs")) != null) {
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
                        com.uc.webview.export.multiprocess.helper.d.a(i12, "Service", " | not exists", null);
                    } else if (file.isDirectory()) {
                        com.uc.webview.export.multiprocess.helper.d.a(i12, "Service", " | is directory", null);
                    } else if (!file.isFile()) {
                        com.uc.webview.export.multiprocess.helper.d.a(i12, "Service", " | is not file", null);
                    } else {
                        Long lValueOf = Long.valueOf(file.length());
                        long jLastModified = file.lastModified();
                        try {
                            string = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(jLastModified));
                        } catch (Throwable unused) {
                            string = Long.toString(jLastModified);
                        }
                        com.uc.webview.export.multiprocess.helper.d.b("Service", " | size: %d, last modify time: %s", lValueOf, string);
                        if (z13) {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            FileInputStream fileInputStream = new FileInputStream(file);
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i13 = fileInputStream.read(bArr);
                                if (i13 <= 0) {
                                    break;
                                } else {
                                    messageDigest.update(bArr, 0, i13);
                                }
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(" |  md5: ");
                            if (bArrDigest != null && bArrDigest.length != 0) {
                                StringBuilder sb3 = new StringBuilder(bArrDigest.length);
                                for (byte b12 : bArrDigest) {
                                    sb3.append(Integer.toString((b12 & Draft_75.END_OF_FRAME) + 256, 16).substring(1));
                                }
                                string2 = sb3.toString();
                            } else {
                                string2 = "";
                            }
                            sb2.append(string2);
                            com.uc.webview.export.multiprocess.helper.d.a(4, "Service", sb2.toString(), null);
                            fileInputStream.close();
                        }
                        i12 = 6;
                    }
                } catch (Throwable th2) {
                    com.uc.webview.export.multiprocess.helper.d.a(6, "Service", " | get info exception", th2);
                }
            }
        }
    }
}
