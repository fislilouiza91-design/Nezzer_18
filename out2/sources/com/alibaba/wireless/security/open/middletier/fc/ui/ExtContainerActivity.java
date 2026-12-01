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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.launcher.biz.task.s;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ExtContainerActivity extends Activity {
    private static ActivityManager J;
    private boolean H;
    private boolean I;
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
    float x = 1.0f;
    int y = 0;
    volatile int z = 0;
    volatile int A = 0;
    volatile int B = 0;
    volatile int C = 0;
    private DownloadCompleteReceiver D = null;
    private long E = -1;
    private int F = 0;
    private String G = null;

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
                    if (longExtra == ExtContainerActivity.this.E && "android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction())) {
                        ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                        if (extContainerActivity.r) {
                            extContainerActivity.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                        } else if (extContainerActivity.u) {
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
                                ExtContainerActivity.this.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                                uriFromFile = null;
                            }
                            if (uriFromFile != null) {
                                intent2.setDataAndType(uriFromFile, mimeTypeForDownloadedFile);
                                ExtContainerActivity.this.startActivity(intent2);
                            }
                        }
                    }
                } catch (Exception e) {
                    ExtContainerActivity.this.a(true, 2305, InitSecurityBridge.BLANK_STRING, 0L, e.getMessage(), InitSecurityBridge.BLANK_STRING);
                }
            }
            ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
            extContainerActivity2.a(extContainerActivity2.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "onReceive", InitSecurityBridge.BLANK_STRING + ExtContainerActivity.this.E);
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
            ExtContainerActivity extContainerActivity;
            int i = 0;
            try {
                Context applicationContext = ExtContainerActivity.this.getApplicationContext();
                ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                extContainerActivity2.i = str;
                extContainerActivity2.j = str2;
                if (!extContainerActivity2.H) {
                    ExtContainerActivity.this.F = applicationContext.getApplicationInfo().targetSdkVersion;
                    if (ExtContainerActivity.this.F < 33) {
                        extContainerActivity = ExtContainerActivity.this;
                        absolutePath = Environment.DIRECTORY_DOWNLOADS;
                    } else {
                        File externalCacheDir = applicationContext.getExternalCacheDir();
                        ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                        absolutePath = externalCacheDir.getAbsolutePath();
                        extContainerActivity = extContainerActivity3;
                    }
                    extContainerActivity.G = absolutePath;
                }
                ExtContainerActivity extContainerActivity4 = ExtContainerActivity.this;
                if (!extContainerActivity4.n) {
                    if (!extContainerActivity4.o) {
                        if (extContainerActivity4.p) {
                            size = 0;
                        }
                        ExtContainerActivity extContainerActivity5 = ExtContainerActivity.this;
                        extContainerActivity5.a(extContainerActivity5.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", ExtContainerActivity.this.E + "|" + i + "|" + iA + "|" + ExtContainerActivity.this.n + "|" + ExtContainerActivity.this.o + "|" + ExtContainerActivity.this.p);
                        return ExtContainerActivity.this.E;
                    }
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addCategory("android.intent.category.BROWSABLE");
                    intent.setData(Uri.parse(str));
                    ExtContainerActivity.this.startActivity(intent);
                    iA = 0;
                    ExtContainerActivity extContainerActivity6 = ExtContainerActivity.this;
                    extContainerActivity6.a(extContainerActivity6.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", ExtContainerActivity.this.E + "|" + i + "|" + iA + "|" + ExtContainerActivity.this.n + "|" + ExtContainerActivity.this.o + "|" + ExtContainerActivity.this.p);
                    return ExtContainerActivity.this.E;
                }
                final HashMap<String, String> installedMarketPackageName = AppStoreUtils.getInstalledMarketPackageName(extContainerActivity4);
                size = installedMarketPackageName.size();
                try {
                    if (installedMarketPackageName.size() <= 1) {
                        if (installedMarketPackageName.size() == 1) {
                            ExtContainerActivity extContainerActivity7 = ExtContainerActivity.this;
                            AppStoreUtils.toMarket(extContainerActivity7, ExtContainerActivity.getPackageNameWrapper(extContainerActivity7), installedMarketPackageName.get(installedMarketPackageName.keySet().iterator().next()));
                        } else {
                            extContainerActivity4 = ExtContainerActivity.this;
                            if (!extContainerActivity4.p) {
                                positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setMessage(2131890720).setPositiveButton(2131890725, (DialogInterface.OnClickListener) null);
                            }
                        }
                        i = size;
                        iA = 0;
                        ExtContainerActivity extContainerActivity8 = ExtContainerActivity.this;
                        extContainerActivity8.a(extContainerActivity8.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", ExtContainerActivity.this.E + "|" + i + "|" + iA + "|" + ExtContainerActivity.this.n + "|" + ExtContainerActivity.this.o + "|" + ExtContainerActivity.this.p);
                        return ExtContainerActivity.this.E;
                    }
                    final String[] strArr = new String[installedMarketPackageName.size()];
                    Iterator<String> it = installedMarketPackageName.keySet().iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        strArr[i2] = it.next();
                        i2++;
                    }
                    positiveButton = new AlertDialog.Builder(ExtContainerActivity.this).setTitle(2131890721).setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.DownloadSerice.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            ExtContainerActivity extContainerActivity9 = ExtContainerActivity.this;
                            AppStoreUtils.toMarket(extContainerActivity9, ExtContainerActivity.getPackageNameWrapper(extContainerActivity9), (String) installedMarketPackageName.get(strArr[i3]));
                        }
                    });
                    positiveButton.create().show();
                } catch (Exception e) {
                    exc = e;
                    ExtContainerActivity.this.a(true, SecExceptionCode.SEC_ERROR_MIDDLE_TIER_UNSUPPORT_BINARY_DATA_YET, InitSecurityBridge.BLANK_STRING, 0L, exc.getMessage(), InitSecurityBridge.BLANK_STRING);
                }
                i = size;
                iA = 0;
                ExtContainerActivity extContainerActivity9 = ExtContainerActivity.this;
                extContainerActivity9.a(extContainerActivity9.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", ExtContainerActivity.this.E + "|" + i + "|" + iA + "|" + ExtContainerActivity.this.n + "|" + ExtContainerActivity.this.o + "|" + ExtContainerActivity.this.p);
                return ExtContainerActivity.this.E;
                iA = extContainerActivity4.a(str, str2);
                i = size;
            } catch (Exception e2) {
                exc = e2;
                size = 0;
            }
            ExtContainerActivity extContainerActivity10 = ExtContainerActivity.this;
            extContainerActivity10.a(extContainerActivity10.k, 0, InitSecurityBridge.BLANK_STRING, 0L, "startDownload", ExtContainerActivity.this.E + "|" + i + "|" + iA + "|" + ExtContainerActivity.this.n + "|" + ExtContainerActivity.this.o + "|" + ExtContainerActivity.this.p);
            return ExtContainerActivity.this.E;
        }
    }

    public ExtContainerActivity() {
        this.H = MidBridge.getWvmlfcdmSwitch() > 0;
        this.I = MidBridge.getFcdfcSwitch() > 0;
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
        if (this.l && this.A == 0) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2 && this.B == 0) {
                        this.B = 1;
                    }
                } else if (this.A == 0) {
                    this.A = 1;
                    a(0, InitSecurityBridge.BLANK_STRING, "Dispatchtouchevent", InitSecurityBridge.BLANK_STRING + this.z + InitSecurityBridge.BLANK_STRING + this.B + InitSecurityBridge.BLANK_STRING + this.A, false, true, 21);
                }
            } else if (this.z == 0) {
                this.z = 1;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.m) {
            return;
        }
        super.onBackPressed();
        this.C = 4;
        a();
        a(this.c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        a(0, InitSecurityBridge.BLANK_STRING, "Onbackpressed", InitSecurityBridge.BLANK_STRING + this.m, false, this.k, 19);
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
            this.y = intent.getIntExtra("apiTimeOut", 0);
            this.x = intent.getFloatExtra("windowHeight", 1.0f);
            this.w = intent.getIntExtra("closeOverLaySw", 0);
            try {
                Display defaultDisplay = getWindowManager().getDefaultDisplay();
                Window window = getWindow();
                window.getDecorView().setPadding(0, 0, 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = (int) (defaultDisplay.getHeight() * this.x);
                attributes.gravity = 80;
                window.setAttributes(attributes);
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
                try {
                    String str2 = WVUCWebView.WINDVANE;
                    bXWebview = new BXWVWebview(this, strA);
                } catch (Exception unused) {
                    bXWebview = new BXWebview(this, strA);
                }
                this.a = bXWebview;
                linearLayout.addView((View) this.a, new ViewGroup.LayoutParams(-1, -1));
                if (!this.H) {
                    this.D = new DownloadCompleteReceiver();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                    if (Build.VERSION.SDK_INT < 34 || MidBridge.getAndroid14Switch() <= 0) {
                        application = getApplication();
                        application.registerReceiver(this.D, intentFilter);
                    } else {
                        application2 = getApplication();
                        application2.registerReceiver(this.D, intentFilter, 4);
                    }
                } else if (this.p) {
                    this.D = new DownloadCompleteReceiver();
                    intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                    if (Build.VERSION.SDK_INT < 34 || MidBridge.getAndroid14Switch() <= 0) {
                        application = getApplication();
                        application.registerReceiver(this.D, intentFilter);
                    } else {
                        application2 = getApplication();
                        application2.registerReceiver(this.D, intentFilter, 4);
                    }
                }
                this.a.bxSetUp(this, new IUrlVerifyCallback() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.1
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
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r0 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            java.lang.String r0 = r0.d
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 != 0) goto L46
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            r0.<init>()
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            java.lang.String r2 = r2.d
                            r0.append(r2)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            java.lang.String r2 = r2.e
                            r0.append(r2)
                            java.lang.String r0 = r0.toString()
                            boolean r0 = r11.equalsIgnoreCase(r0)
                            if (r0 == 0) goto L83
                        L46:
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r0 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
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
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            r1.C = r0
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.d(r1)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r1 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            long r2 = r1.c
                            java.lang.String r4 = "com.alibaba.wireless.security.open.middletier.fc.ui.BXIntentResult4323"
                            r1.a(r2, r4, r11)
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            boolean r8 = r2.k
                            java.lang.String r4 = ""
                            r7 = 0
                            r3 = 0
                            r2.a(r3, r4, r5, r6, r7, r8, r9)
                            return r0
                        L83:
                            com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity r2 = com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.this
                            boolean r8 = r2.k
                            r7 = 0
                            r9 = 17
                            r3 = 0
                            java.lang.String r4 = ""
                            java.lang.String r5 = "Shouldoverrideurlloading|Uifail"
                            r2.a(r3, r4, r5, r6, r7, r8, r9)
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.AnonymousClass1.shouldOverrideUrlLoading(java.lang.String):boolean");
                    }
                }, new DownloadSerice());
                this.a.bxLoadUrl(strA);
                try {
                    a(0, InitSecurityBridge.BLANK_STRING, "Oncreate|Loadurl", strA, false, this.k, 11);
                    if (this.y > 0) {
                        this.b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                                if (extContainerActivity.v) {
                                    return;
                                }
                                extContainerActivity.C = 3;
                                ExtContainerActivity.this.a();
                                ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                                extContainerActivity2.m = false;
                                extContainerActivity2.a(extContainerActivity2.c, IUIBridge.INTENT_ACTIVITY_RESULT, 8);
                                ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                                extContainerActivity3.a(0, InitSecurityBridge.BLANK_STRING, "Apitimeout", "onCreate", false, extContainerActivity3.k, 18);
                            }
                        }, this.y);
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = "Oncreate|Loadurl";
                    this.k = true;
                    a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, d.a(e, new StringBuilder(InitSecurityBridge.BLANK_STRING)), str.concat("|Exception"), strA, false, this.k, 12);
                    this.C = 2;
                    a();
                }
            } catch (Exception e3) {
                e = e3;
                this.k = true;
                a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, d.a(e, new StringBuilder(InitSecurityBridge.BLANK_STRING)), str.concat("|Exception"), strA, false, this.k, 12);
                this.C = 2;
                a();
            }
        } catch (Exception e4) {
            e = e4;
            strA = InitSecurityBridge.BLANK_STRING;
            this.k = true;
            a(SecExceptionCode.SEC_ERROR_MIDDLE_TIER_INIT_FAILED, d.a(e, new StringBuilder(InitSecurityBridge.BLANK_STRING)), str.concat("|Exception"), strA, false, this.k, 12);
            this.C = 2;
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
            if (this.H) {
                if (this.p && this.t && this.D != null) {
                    application = getApplication();
                    application.unregisterReceiver(this.D);
                }
            } else if (this.t && this.D != null) {
                application = getApplication();
                application.unregisterReceiver(this.D);
            }
        } catch (Exception unused2) {
        }
        if (this.I && this.C == 0) {
            this.C = 6;
            a(this.c, IUIBridge.INTENT_ACTIVITY_RESULT, 4);
        }
        a(0, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Ondestroy" + this.C, this.C == 0, true, 22);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a(0, InitSecurityBridge.BLANK_STRING, "onPause", "onPause", false, this.k, 14);
        if ((this.w & 1) == 1) {
            return;
        }
        this.b.postDelayed(new Runnable() { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.ExtContainerActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ExtContainerActivity extContainerActivity = ExtContainerActivity.this;
                if (!extContainerActivity.v && ExtContainerActivity.b((Context) extContainerActivity)) {
                    ExtContainerActivity.this.C = 5;
                    ExtContainerActivity extContainerActivity2 = ExtContainerActivity.this;
                    extContainerActivity2.a(extContainerActivity2.c, IUIBridge.INTENT_ACTIVITY_RESULT, 1);
                    ExtContainerActivity.this.b();
                    ExtContainerActivity extContainerActivity3 = ExtContainerActivity.this;
                    extContainerActivity3.a(0, InitSecurityBridge.BLANK_STRING, "onPause", InitSecurityBridge.BLANK_STRING, false, extContainerActivity3.k, 20);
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
        request.setDestinationInExternalPublicDir(this.H ? Environment.DIRECTORY_DOWNLOADS : this.G, URLUtil.guessFileName(str, str2, getMIMEType(str)));
        DownloadManager downloadManager = (DownloadManager) getSystemService("download");
        if (this.q) {
            Toast.makeText(this, "开始下载更新包", 0).show();
        }
        long jEnqueue = downloadManager.enqueue(request);
        this.E = jEnqueue;
        return jEnqueue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(String str, String str2) {
        boolean z = this.H;
        if ((!z || Build.VERSION.SDK_INT >= 29) && (z || this.F >= 33)) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    public void b(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100169), i, 7, this.g, j, str, str2, str3, InitSecurityBridge.BLANK_STRING + this.c, this.h);
        }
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
        return str.replace(query, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context) {
        try {
            if (J == null) {
                J = (ActivityManager) context.getSystemService("activity");
            }
            ActivityManager activityManager = J;
            if (activityManager != null) {
                String packageName = context.getPackageName();
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
                if (runningTasks != null && runningTasks.size() > 0) {
                    ComponentName componentNameA = com.alibaba.aliexpresshd.home.ui.c.a(runningTasks.get(0));
                    if (packageName.equals(componentNameA.getPackageName()) && context.getPackageManager().getActivityInfo(componentNameA, 0).processName.equals(context.getApplicationInfo().processName) && !ExtContainerActivity.class.getName().equals(componentNameA.getClassName())) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.v = true;
        if (isFinishing()) {
            return;
        }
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

    public void a(boolean z, int i, String str, long j, String str2, String str3) {
        if (z) {
            UserTrackMethodJniBridge.addUtRecord(Integer.toString(100155), i, 7, this.g, j, str, str2, str3, InitSecurityBridge.BLANK_STRING + this.c, this.h);
        }
    }
}
