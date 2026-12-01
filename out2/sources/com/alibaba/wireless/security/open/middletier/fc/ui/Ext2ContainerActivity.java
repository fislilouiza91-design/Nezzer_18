package com.alibaba.wireless.security.open.middletier.fc.ui;

import ah1.d;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Application;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.text.TextUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.view.menu.c;
import androidx.core.app.b;
import androidx.core.content.ContextCompat;
import aq0.a0;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.middletier.MidBridge;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.biz.task.s;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class Ext2ContainerActivity extends Activity {
    private static ActivityManager L;
    private boolean J;
    private boolean K;
    long f;
    IBXWebview a = null;
    Handler b = null;
    long c = 0;
    String d = InitSecurityBridge.BLANK_STRING;
    String e = "?action=close";
    String g = InitSecurityBridge.BLANK_STRING;
    String h = InitSecurityBridge.BLANK_STRING;
    String i = null;
    String j = null;
    boolean k = false;
    boolean l = false;
    boolean m = false;
    boolean n = true;
    boolean o = false;
    boolean p = false;
    boolean q = true;
    boolean r = false;
    boolean s = true;
    boolean t = true;
    boolean u = false;
    boolean v = false;
    int w = 0;
    boolean x = false;
    float y = 1.0f;
    float z = 1.0f;
    int A = 0;
    volatile int B = 0;
    volatile int C = 0;
    volatile int D = 0;
    volatile int E = 0;
    private DownloadCompleteReceiver F = null;
    private long G = -1;
    private int H = 0;
    private String I = null;

    public class DownloadCompleteReceiver extends BroadcastReceiver {
        private DownloadCompleteReceiver() {
        }

        private File a(Context context, long j) {
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            File file = null;
            if (j != -1) {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(j);
                query.setFilterByStatus(8);
                Cursor cursorQuery = downloadManager.query(query);
                if (cursorQuery != null) {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("local_uri"));
                        if (!TextUtils.isEmpty(string)) {
                            file = new File(Uri.parse(string).getPath());
                        }
                    }
                    cursorQuery.close();
                }
            }
            return file;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Uri uriFromFile;
            if (intent != null) {
                try {
                    long longExtra = intent.getLongExtra("extra_download_id", -1L);
                    if (longExtra == Ext2ContainerActivity.this.G && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        Ext2ContainerActivity ext2ContainerActivity = Ext2ContainerActivity.this;
                        if (ext2ContainerActivity.r) {
                            ext2ContainerActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                        } else if (ext2ContainerActivity.u) {
                            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
                            String mimeTypeForDownloadedFile = downloadManager.getMimeTypeForDownloadedFile(longExtra);
                            if (TextUtils.isEmpty(mimeTypeForDownloadedFile)) {
                                mimeTypeForDownloadedFile = "*/*";
                            }
                            Intent intent2 = new Intent("android.intent.action.VIEW");
                            intent2.addFlags(268435456);
                            int i = Build.VERSION.SDK_INT;
                            if (i < 23) {
                                uriFromFile = downloadManager.getUriForDownloadedFile(longExtra);
                            } else if (i < 24) {
                                uriFromFile = Uri.fromFile(a(context, longExtra));
                            } else {
                                Ext2ContainerActivity.this.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                                uriFromFile = null;
                            }
                            if (uriFromFile != null) {
                                intent2.setDataAndType(uriFromFile, mimeTypeForDownloadedFile);
                                Ext2ContainerActivity.this.startActivity(intent2);
                            }
                        }
                    }
                } catch (Exception e) {
                    Ext2ContainerActivity.this.a(true, 2305, InitSecurityBridge.BLANK_STRING, 0L, e.getMessage(), InitSecurityBridge.BLANK_STRING);
                }
            }
            Ext2ContainerActivity ext2ContainerActivity2 = Ext2ContainerActivity.this;
            ext2ContainerActivity2.a(ext2ContainerActivity2.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "onReceive", InitSecurityBridge.BLANK_STRING + Ext2ContainerActivity.this.G);
        }
    }

    public class DownloadSerice implements IBXWebview.IBXDownloadService {
        private DownloadSerice() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IBXWebview.IBXDownloadService
        public long startDownload(String str, String str2) {
            Exception exc;
            int size;
            int iA;
            AlertDialog.Builder positiveButton;
            String absolutePath;
            Ext2ContainerActivity ext2ContainerActivity;
            int i = 0;
            try {
                Context applicationContext = Ext2ContainerActivity.this.getApplicationContext();
                Ext2ContainerActivity ext2ContainerActivity2 = Ext2ContainerActivity.this;
                ext2ContainerActivity2.i = str;
                ext2ContainerActivity2.j = str2;
                if (!ext2ContainerActivity2.J) {
                    Ext2ContainerActivity.this.H = applicationContext.getApplicationInfo().targetSdkVersion;
                    if (Ext2ContainerActivity.this.H < 33) {
                        ext2ContainerActivity = Ext2ContainerActivity.this;
                        absolutePath = Environment.DIRECTORY_DOWNLOADS;
                    } else {
                        File externalCacheDir = applicationContext.getExternalCacheDir();
                        Ext2ContainerActivity ext2ContainerActivity3 = Ext2ContainerActivity.this;
                        absolutePath = externalCacheDir.getAbsolutePath();
                        ext2ContainerActivity = ext2ContainerActivity3;
                    }
                    ext2ContainerActivity.I = absolutePath;
                }
                Ext2ContainerActivity ext2ContainerActivity4 = Ext2ContainerActivity.this;
                if (!ext2ContainerActivity4.n) {
                    if (!ext2ContainerActivity4.o) {
                        if (ext2ContainerActivity4.p) {
                            size = 0;
                        }
                        Ext2ContainerActivity ext2ContainerActivity5 = Ext2ContainerActivity.this;
                        ext2ContainerActivity5.a(ext2ContainerActivity5.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", Ext2ContainerActivity.this.G + "|" + i + "|" + iA + "|" + Ext2ContainerActivity.this.n + "|" + Ext2ContainerActivity.this.o + "|" + Ext2ContainerActivity.this.p);
                        return Ext2ContainerActivity.this.G;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    Ext2ContainerActivity.this.startActivity(intent);
                    iA = 0;
                    Ext2ContainerActivity ext2ContainerActivity6 = Ext2ContainerActivity.this;
                    ext2ContainerActivity6.a(ext2ContainerActivity6.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", Ext2ContainerActivity.this.G + "|" + i + "|" + iA + "|" + Ext2ContainerActivity.this.n + "|" + Ext2ContainerActivity.this.o + "|" + Ext2ContainerActivity.this.p);
                    return Ext2ContainerActivity.this.G;
                }
                final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(ext2ContainerActivity4);
                size = installedMarketPackageName.size();
                try {
                    if (installedMarketPackageName.size() <= 1) {
                        if (installedMarketPackageName.size() == 1) {
                            Ext2ContainerActivity ext2ContainerActivity7 = Ext2ContainerActivity.this;
                            AppStoreUtils.toMarket(ext2ContainerActivity7, Ext2ContainerActivity.getPackageNameWrapper(ext2ContainerActivity7), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                        } else {
                            ext2ContainerActivity4 = Ext2ContainerActivity.this;
                            if (!ext2ContainerActivity4.p) {
                                positiveButton = new AlertDialog.Builder(Ext2ContainerActivity.this).setMessage(2131890720).setPositiveButton(2131890725, (DialogInterface.OnClickListener) null);
                            }
                        }
                        i = size;
                        iA = 0;
                        Ext2ContainerActivity ext2ContainerActivity8 = Ext2ContainerActivity.this;
                        ext2ContainerActivity8.a(ext2ContainerActivity8.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", Ext2ContainerActivity.this.G + "|" + i + "|" + iA + "|" + Ext2ContainerActivity.this.n + "|" + Ext2ContainerActivity.this.o + "|" + Ext2ContainerActivity.this.p);
                        return Ext2ContainerActivity.this.G;
                    }
                    final String[] strArr = new String[installedMarketPackageName.size()];
                    Iterator<String> it = installedMarketPackageName.keySet().iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        strArr[i2] = it.next();
                        i2++;
                    }
                    positiveButton = new AlertDialog.Builder(Ext2ContainerActivity.this).setTitle(2131890721).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.DownloadSerice.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            Ext2ContainerActivity ext2ContainerActivity9 = Ext2ContainerActivity.this;
                            AppStoreUtils.toMarket(ext2ContainerActivity9, Ext2ContainerActivity.getPackageNameWrapper(ext2ContainerActivity9), (String) installedMarketPackageName.get(strArr[i3]));
                        }
                    });
                    positiveButton.create().show();
                } catch (Exception e) {
                    exc = e;
                    Ext2ContainerActivity.this.a(true, SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNSUPPORT_BINARY_DATA_YET, InitSecurityBridge.BLANK_STRING, 0L, exc.getMessage(), InitSecurityBridge.BLANK_STRING);
                }
                i = size;
                iA = 0;
                Ext2ContainerActivity ext2ContainerActivity9 = Ext2ContainerActivity.this;
                ext2ContainerActivity9.a(ext2ContainerActivity9.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", Ext2ContainerActivity.this.G + "|" + i + "|" + iA + "|" + Ext2ContainerActivity.this.n + "|" + Ext2ContainerActivity.this.o + "|" + Ext2ContainerActivity.this.p);
                return Ext2ContainerActivity.this.G;
                iA = ext2ContainerActivity4.a(str, str2);
                i = size;
            } catch (Exception e2) {
                exc = e2;
                size = 0;
            }
            Ext2ContainerActivity ext2ContainerActivity10 = Ext2ContainerActivity.this;
            ext2ContainerActivity10.a(ext2ContainerActivity10.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", Ext2ContainerActivity.this.G + "|" + i + "|" + iA + "|" + Ext2ContainerActivity.this.n + "|" + Ext2ContainerActivity.this.o + "|" + Ext2ContainerActivity.this.p);
            return Ext2ContainerActivity.this.G;
        }
    }

    public Ext2ContainerActivity() {
        this.J = MidBridge.getWvmlfcdmSwitch() > 0;
        this.K = MidBridge.getFcdfcSwitch() > 0;
    }

    private int a(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 1.0f);
    }

    public static String getMIMEType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    public static String getPackageNameWrapper(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l && this.C == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.D == 0) {
                        this.D = 1;
                    }
                } else if (this.C == 0) {
                    this.C = 1;
                    a(0, InitSecurityBridge.BLANK_STRING, "Dispatchtouchevent", InitSecurityBridge.BLANK_STRING + this.B + InitSecurityBridge.BLANK_STRING + this.D + InitSecurityBridge.BLANK_STRING + this.C, false, true, 21);
                }
            } else if (this.B == 0) {
                this.B = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (this.x) {
            overridePendingTransition(2130772152, 2130772153);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.m) {
            return;
        }
        super.onBackPressed();
        this.E = 4;
        a();
        a(this.c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        a(0, InitSecurityBridge.BLANK_STRING, "Onbackpressed", InitSecurityBridge.BLANK_STRING + this.m, false, this.k, 19);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.x) {
            a(getWindow());
        }
    }

    @Override // android.app.Activity
    @SuppressLint({"WrongConstant"})
    public void onCreate(Bundle bundle) {
        String strA;
        IBXWebview bXWebview;
        IntentFilter intentFilter;
        Application application;
        Application application2;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        setFinishOnTouchOutside(false);
        this.f = System.currentTimeMillis();
        this.v = false;
        String str = "Oncreate";
        this.b = new Handler(Looper.getMainLooper());
        try {
            Intent intent = getIntent();
            this.k = intent.getBooleanExtra("needUT", false);
            this.l = intent.getBooleanExtra("isSample", false);
            this.c = intent.getLongExtra(INoCaptchaComponent.sessionId, 0L);
            this.g = intent.getStringExtra("pluginVersion");
            this.h = intent.getStringExtra("bxUUID");
            this.m = intent.getBooleanExtra("hideCloseBtn", false);
            this.A = intent.getIntExtra("apiTimeOut", 0);
            this.y = intent.getFloatExtra("windowHeight", 1.0f);
            this.w = intent.getIntExtra("closeOverLaySw", 0);
            float floatExtra = intent.getFloatExtra("windowHeightNew", 1.0f);
            this.z = floatExtra;
            boolean z = floatExtra > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && floatExtra < 1.0f;
            this.x = z;
            if (!z) {
                floatExtra = this.y;
            }
            this.y = floatExtra;
            try {
                Window window = getWindow();
                if (this.x) {
                    window.getDecorView().setBackgroundDrawable(getResources().getDrawable(2131233964));
                    int iA = a(12);
                    window.getDecorView().setPadding(iA, iA, iA, iA);
                } else {
                    window.getDecorView().setPadding(0, 0, 0, 0);
                }
                a(window);
            } catch (Exception e) {
                b(true, 2306, InitSecurityBridge.BLANK_STRING, 0L, e.getMessage(), InitSecurityBridge.BLANK_STRING);
            }
            String[] strArrSplit = intent.getStringExtra("downloadConfig").split("\\|", -1);
            if (strArrSplit.length >= 7) {
                this.n = Integer.valueOf(strArrSplit[0]).intValue() > 0;
                this.o = Integer.valueOf(strArrSplit[1]).intValue() > 0;
                this.p = Integer.valueOf(strArrSplit[2]).intValue() > 0;
                this.q = Integer.valueOf(strArrSplit[3]).intValue() > 0;
                this.r = Integer.valueOf(strArrSplit[4]).intValue() > 0;
                this.u = Integer.valueOf(strArrSplit[5]).intValue() > 0;
                this.s = Integer.valueOf(strArrSplit[6]).intValue() > 0;
            }
            if (strArrSplit.length >= 8) {
                this.t = Integer.valueOf(strArrSplit[7]).intValue() > 0;
            }
            strA = a(intent.getStringExtra("location"));
            try {
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                setContentView(linearLayout);
                if (this.x) {
                    overridePendingTransition(2130772152, 2130772153);
                }
                try {
                    String str2 = WVUCWebView.WINDVANE;
                    bXWebview = new BXWVWebview(this, strA);
                } catch (Exception unused) {
                    bXWebview = new BXWebview(this, strA);
                }
                this.a = bXWebview;
                if (this.x) {
                    ((View) this.a).setVerticalScrollBarEnabled(false);
                }
                linearLayout.addView((View) this.a, new ViewGroup.LayoutParams(-1, -1));
                if (!this.J) {
                    this.F = new DownloadCompleteReceiver();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                    if (Build.VERSION.SDK_INT < 34 || MidBridge.getAndroid14Switch() <= 0) {
                        application = getApplication();
                        application.registerReceiver(this.F, intentFilter);
                    } else {
                        application2 = getApplication();
                        application2.registerReceiver(this.F, intentFilter, 4);
                    }
                } else if (this.p) {
                    this.F = new DownloadCompleteReceiver();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                    if (Build.VERSION.SDK_INT < 34 || MidBridge.getAndroid14Switch() <= 0) {
                        application = getApplication();
                        application.registerReceiver(this.F, intentFilter);
                    } else {
                        application2 = getApplication();
                        application2.registerReceiver(this.F, intentFilter, 4);
                    }
                }
                this.a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.1
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
                    
                        if (r11.equalsIgnoreCase(r10.a.d + r10.a.e) != false) goto L16;
                     */
                    @Override // com.alibaba.wireless.security.open.middletier.fc.ui.IUrlVerifyCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public boolean shouldOverrideUrlLoading(java.lang.String r11) {
                        /*
                            r10 = this;
                            boolean r0 = android.text.TextUtils.isEmpty(r11)
                            r1 = 0
                            if (r0 != 0) goto L18
                            int r0 = r11.length()
                            r2 = 1000(0x3e8, float:1.401E-42)
                            if (r0 <= r2) goto L18
                            java.lang.String r0 = r11.substring(r1, r2)     // Catch: java.lang.Exception -> L15
                        L13:
                            r6 = r0
                            goto L19
                        L15:
                            java.lang.String r0 = ""
                            goto L13
                        L18:
                            r6 = r11
                        L19:
                            boolean r0 = android.text.TextUtils.isEmpty(r11)
                            if (r0 != 0) goto L83
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r0 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            java.lang.String r0 = r0.d
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 != 0) goto L46
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            r0.<init>()
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            java.lang.String r2 = r2.d
                            r0.append(r2)
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            java.lang.String r2 = r2.e
                            r0.append(r2)
                            java.lang.String r0 = r0.toString()
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 == 0) goto L83
                        L46:
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r0 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            java.lang.String r0 = r0.d
                            boolean r11 = r11.equalsIgnoreCase(r0)
                            r0 = 1
                            if (r11 == 0) goto L5b
                            java.lang.String r11 = "Shouldoverrideurlloading|Uisuccess"
                            r1 = 15
                            r5 = r11
                            r11 = 1
                            r9 = 15
                            goto L64
                        L5b:
                            r11 = 4
                            java.lang.String r1 = "Shouldoverrideurlloading|UICloseAction"
                            r2 = 16
                            r5 = r1
                            r9 = 16
                        L64:
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            r1.E = r0
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.d(r1)
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            long r2 = r1.c
                            java.lang.String r4 = "com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323"
                            r1.a(r2, r4, r11)
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            boolean r8 = r2.k
                            java.lang.String r4 = ""
                            r7 = 0
                            r3 = 0
                            r2.a(r3, r4, r5, r6, r7, r8, r9)
                            return r0
                        L83:
                            com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.this
                            boolean r8 = r2.k
                            r7 = 0
                            r9 = 17
                            r3 = 0
                            java.lang.String r4 = ""
                            java.lang.String r5 = "Shouldoverrideurlloading|Uifail"
                            r2.a(r3, r4, r5, r6, r7, r8, r9)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.AnonymousClass1.shouldOverrideUrlLoading(java.lang.String):boolean");
                    }
                }, new DownloadSerice());
                this.a.bxLoadUrl(strA);
                try {
                    a(0, InitSecurityBridge.BLANK_STRING, "Oncreate|Loadurl", strA, false, this.k, 11);
                    if (this.A > 0) {
                        this.b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.2
                            @Override // java.lang.Runnable
                            public void run() {
                                Ext2ContainerActivity ext2ContainerActivity = Ext2ContainerActivity.this;
                                if (ext2ContainerActivity.v) {
                                    return;
                                }
                                ext2ContainerActivity.E = 3;
                                Ext2ContainerActivity.this.a();
                                Ext2ContainerActivity ext2ContainerActivity2 = Ext2ContainerActivity.this;
                                ext2ContainerActivity2.m = false;
                                ext2ContainerActivity2.a(ext2ContainerActivity2.c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                                Ext2ContainerActivity ext2ContainerActivity3 = Ext2ContainerActivity.this;
                                ext2ContainerActivity3.a(0, InitSecurityBridge.BLANK_STRING, "Apitimeout", "onCreate", false, ext2ContainerActivity3.k, 18);
                            }
                        }, this.A);
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = "Oncreate|Loadurl";
                    this.k = true;
                    a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, d.a(e, new StringBuilder(InitSecurityBridge.BLANK_STRING)), str.concat("|Exception"), strA, false, this.k, 12);
                    this.E = 2;
                    a();
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            strA = InitSecurityBridge.BLANK_STRING;
            this.k = true;
            a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, d.a(e, new StringBuilder(InitSecurityBridge.BLANK_STRING)), str.concat("|Exception"), strA, false, this.k, 12);
            this.E = 2;
            a();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Application application;
        this.v = true;
        super.onDestroy();
        IBXWebview iBXWebview = this.a;
        if (iBXWebview != null) {
            try {
                iBXWebview.bxDestroy();
                this.a = null;
            } catch (Exception unused) {
            }
        }
        try {
            if (this.J) {
                if (this.p && this.t && this.F != null) {
                    application = getApplication();
                    application.unregisterReceiver(this.F);
                }
            } else if (this.t && this.F != null) {
                application = getApplication();
                application.unregisterReceiver(this.F);
            }
        } catch (Exception unused2) {
        }
        if (this.x && this.K && this.E == 0) {
            this.E = 6;
            a(this.c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        }
        a(0, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Ondestroy" + this.E, this.E == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a(0, InitSecurityBridge.BLANK_STRING, "onPause", "onPause", false, this.k, 14);
        if ((this.w & 1) == 1) {
            return;
        }
        this.b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.Ext2ContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                Ext2ContainerActivity ext2ContainerActivity = Ext2ContainerActivity.this;
                if (!ext2ContainerActivity.v && Ext2ContainerActivity.b((Context) ext2ContainerActivity)) {
                    Ext2ContainerActivity.this.E = 5;
                    Ext2ContainerActivity ext2ContainerActivity2 = Ext2ContainerActivity.this;
                    ext2ContainerActivity2.a(ext2ContainerActivity2.c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    Ext2ContainerActivity.this.b();
                    Ext2ContainerActivity ext2ContainerActivity3 = Ext2ContainerActivity.this;
                    ext2ContainerActivity3.a(0, InitSecurityBridge.BLANK_STRING, "onPause", InitSecurityBridge.BLANK_STRING, false, ext2ContainerActivity3.k, 20);
                }
            }
        }, 1000L);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2;
        if (i == 1139) {
            if (iArr.length > 0 && iArr[0] == 0) {
                b(this.i, this.j);
                i2 = 1;
            } else if (b.f(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create().show();
                i2 = 2;
            } else {
                new AlertDialog.Builder(this).setMessage("应用更新需要授予存储权限，请到设置中开启存储权限").setPositiveButton("确定", (DialogInterface.OnClickListener) null).create().show();
                i2 = 3;
            }
            a(this.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "onRequestPermissionsResult", c.a(i2, InitSecurityBridge.BLANK_STRING));
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        a(0, InitSecurityBridge.BLANK_STRING, "onRestart", "onRestart", false, this.k, 25);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (((this.w >> 1) & 1) != 1) {
            a(this.c, IUIBridge.INTENT_ACTIVITY_CREATE, 1);
        }
        a(0, InitSecurityBridge.BLANK_STRING, "onResume", "onResume", false, this.k, 13);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        a(0, InitSecurityBridge.BLANK_STRING, "onStart", "onStart", false, this.k, 24);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        a(0, InitSecurityBridge.BLANK_STRING, "onStop", "onStop", false, this.k, 26);
    }

    private long b(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setVisibleInDownloadsUi(true);
        request.setAllowedOverRoaming(true);
        request.setAllowedNetworkTypes(2);
        request.setDestinationInExternalPublicDir(this.J ? Environment.DIRECTORY_DOWNLOADS : this.I, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService("download");
        if (this.q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.G = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (isFinishing()) {
            return;
        }
        a(0, InitSecurityBridge.BLANK_STRING, "finishCurrentActivity", InitSecurityBridge.BLANK_STRING, false, this.k, 23);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str, String str2) {
        boolean z = this.J;
        if ((!z || Build.VERSION.SDK_INT >= 29) && (z || this.H >= 33)) {
            b(str, str2);
            return 1;
        }
        if (ContextCompat.a(getApplication(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            b(str, str2);
            return 1;
        }
        if (this.s) {
            b.e(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1139);
            return 2;
        }
        new AlertDialog.Builder(this).setMessage(2131890729).setPositiveButton(2131890725, (DialogInterface.OnClickListener) null).create().show();
        return 3;
    }

    public void b(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100169), i, 7, this.g, j, str, str2, str3, InitSecurityBridge.BLANK_STRING + this.c, this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context) {
        try {
            if (L == null) {
                L = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = L;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentNameA = com.alibaba.aliexpresshd.home.ui.c.a(runningTasks.get(0));
                    if (packageName.equals(componentNameA.getPackageName()) && context.getPackageManager().getActivityInfo(componentNameA, 0).processName.equals(context.getApplicationInfo().processName) && !Ext2ContainerActivity.class.getName().equals(componentNameA.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private String a(String str) throws MalformedURLException {
        String query = new URL(str).getQuery();
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(query)) {
            sb.append(str);
            if (!str.endsWith("?")) {
                sb.append("?");
            }
            sb.append("tmd_nc=1");
            if (this.x) {
                sb.append("&new_ui=1");
            }
            return sb.toString();
        }
        String str2 = null;
        for (String str3 : query.split("&")) {
            if (str3.startsWith("http_referer=")) {
                this.d = str3.substring(13);
                str2 = str3;
            } else if (!str3.equalsIgnoreCase("native=1")) {
                sb.append(str3);
                sb.append("&");
            }
        }
        sb.append("tmd_nc=1");
        if (str2 != null) {
            sb.append("&");
            sb.append(str2);
        }
        if (this.x) {
            sb.append("&new_ui=1");
        }
        return str.replace(query, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.v = true;
        if (isFinishing()) {
            return;
        }
        a(0, InitSecurityBridge.BLANK_STRING, "finishActivity", InitSecurityBridge.BLANK_STRING, false, this.k, 23);
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    public void a(int i, String str, String str2, String str3, boolean z, boolean z2, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        if (z2) {
            a(z2, 0, str, jCurrentTimeMillis, str2, str3);
        }
        StringBuilder sbB = s.b(i, "{mn:100155,ec:", ",msg:", str, ",tc:");
        sbB.append(jCurrentTimeMillis);
        sbB.append(",cp:");
        sbB.append(str2);
        ah0.a.a(",ext:", str3, ",sid:", sbB);
        sbB.append(this.c);
        sbB.append(",bxuid:");
        String strB = a0.b(sbB, this.h, "}");
        Intent intent = new Intent(IUIBridge.INTENT_SEND_LOG);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_UI_LOG, strB);
        intent.putExtra(IUIBridge.KEY_UI_LOG_WAY, 6);
        intent.putExtra(IUIBridge.KEY_UI_LOG_SEND, z);
        intent.putExtra(IUIBridge.KEY_UI_INFO, i2 + "&" + this.h);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    public void a(long j, String str, int i) {
        Intent intent = new Intent(str);
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra(IUIBridge.KEY_SESSION_ID, j);
        intent.putExtra(IUIBridge.KEY_UI_RESULT, i);
        intent.putExtra(IUIBridge.KEY_IS_SAMPLE, this.l);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    private void a(Window window) {
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int height = (int) (defaultDisplay.getHeight() * this.y);
        attributes.width = -1;
        attributes.gravity = 80;
        if (attributes.height != height) {
            attributes.height = height;
            window.setAttributes(attributes);
        }
    }

    public void a(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100155), i, 7, this.g, j, str, str2, str3, InitSecurityBridge.BLANK_STRING + this.c, this.h);
        }
    }
}
