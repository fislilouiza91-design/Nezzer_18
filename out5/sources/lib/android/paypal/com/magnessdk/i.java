package lib.android.paypal.com.magnessdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.core.view.a2;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.pexode.mimetype.MimeTypeCheckUtil;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.export.extension.UCCore;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Properties;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i extends g {
    public JSONObject A;
    public JSONObject B;
    public JSONObject C;
    public JSONArray D;
    public JSONObject E;
    public JSONArray F;
    public f G;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public int p;
    public boolean q;
    public boolean r;
    public String s;
    public boolean t;
    public String u;
    public long v = -1;
    public long w = -1;
    public long x = -1;
    public JSONObject y;
    public JSONObject z;

    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[lib.android.paypal.com.magnessdk.c.k.b.values().length];
            a = iArr;
            try {
                iArr[lib.android.paypal.com.magnessdk.c.k.b.IS_TEST_KEYS_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.IS_SU_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.IS_SUPER_USER_APK_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.DETECT_ROOT_MANAGEMENT_APPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.CHECK_FOR_BINARY_SU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.CHECK_FOR_BINARY_BUSYBOX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[lib.android.paypal.com.magnessdk.c.k.b.CHECK_FOR_BINARY_MAGISK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class c {
        public static Boolean[] a;

        /* JADX WARN: Code duplicated, block: B:16:0x001d  */
        public static String a(Context context) {
            if (a == null) {
                a = new Boolean[5];
                for (int i = 0; i < 5; i++) {
                    boolean zC = true;
                    if (i == 0) {
                        String str = Build.MANUFACTURER;
                        if (!str.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.UNKNOWN.toString())) {
                            lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.GENY_MOTION;
                            if (!str.equals(enumC0118c.toString())) {
                                lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c2 = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.ANDY_OS;
                                if (!str.contains(enumC0118c2.toString())) {
                                    String str2 = Build.BRAND;
                                    lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c3 = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.GENERIC;
                                    if (!str2.equals(enumC0118c3.toString())) {
                                        lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c4 = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.GENERIC_X86;
                                        if (!str2.equals(enumC0118c4.toString()) && !str2.equals("Android") && !str2.equals(enumC0118c2.toString())) {
                                            String str3 = Build.DEVICE;
                                            lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c5 = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.ANDY_OSX;
                                            if (!str3.equals(enumC0118c5.toString()) && !str3.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.DROID_4X.toString()) && !str3.equals(enumC0118c3.toString()) && !str3.equals(enumC0118c4.toString())) {
                                                lib.android.paypal.com.magnessdk.c.d.EnumC0118c enumC0118c6 = lib.android.paypal.com.magnessdk.c.d.EnumC0118c.VBOX_86P;
                                                if (!str3.equals(enumC0118c6.toString())) {
                                                    String str4 = Build.HARDWARE;
                                                    if (!str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.GOLDFISH.toString()) && !str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.VBOX_86.toString()) && !str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.ANDY.toString()) && !str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.RANCHU.toString()) && !str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.TTVM_X86.toString()) && !str4.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.ANDROID_X86.toString())) {
                                                        String str5 = Build.MODEL;
                                                        if (!str5.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.SDK.toString()) && !str5.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.GOODLE_SDK.toString()) && !str5.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.ANDROID_SDK_BUILD_FOR_X86.toString()) && !Build.FINGERPRINT.startsWith(enumC0118c3.toString())) {
                                                            String str6 = Build.PRODUCT;
                                                            if (!str6.matches(".*_?sdk_?.*") && !str6.equals(enumC0118c6.toString()) && !str6.equals(enumC0118c.toString()) && !str6.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.DRIOD_4X.toString()) && !str6.equals(enumC0118c5.toString()) && !str6.equals(lib.android.paypal.com.magnessdk.c.d.EnumC0118c.REMIXEMU.toString())) {
                                                                zC = false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (i == 1) {
                        String[] strArr = lib.android.paypal.com.magnessdk.d.f;
                        StringBuilder sb = new StringBuilder();
                        sb.append(android.os.Environment.getExternalStorageDirectory().toString());
                        char c = File.separatorChar;
                        sb.append(c);
                        sb.append("windows");
                        sb.append(c);
                        sb.append("BstSharedFolder");
                        if (!new File(sb.toString()).exists() && !bx1.a.c("", strArr)) {
                            zC = false;
                        }
                    } else if (i == 2) {
                        zC = bx1.a.c("", lib.android.paypal.com.magnessdk.d.b);
                    } else if (i == 3) {
                        zC = bx1.b.a(context, new ArrayList(Arrays.asList(lib.android.paypal.com.magnessdk.d.a)));
                    } else if (i != 4 || (!bx1.a.c("", lib.android.paypal.com.magnessdk.d.d) && !bx1.a.c("", lib.android.paypal.com.magnessdk.d.e) && !bx1.a.c("", lib.android.paypal.com.magnessdk.d.c))) {
                        zC = false;
                    }
                    a[i] = Boolean.valueOf(zC);
                }
            }
            return h.c(a);
        }
    }

    public static final class d {
        public static final int a = lib.android.paypal.com.magnessdk.c.k.b.NUMBER_OF_ROOTED_FLAGS.a();
        public static Boolean[] b = null;

        public static String a(Context context) {
            boolean zExists;
            if (b == null) {
                int i = a;
                b = new Boolean[i];
                for (int i2 = 0; i2 < i; i2++) {
                    lib.android.paypal.com.magnessdk.c.k.b bVarA = lib.android.paypal.com.magnessdk.c.k.b.a(i2);
                    if (bVarA == null) {
                        return null;
                    }
                    switch (b.a[bVarA.ordinal()]) {
                        case 1:
                            String str = Build.TAGS;
                            if (str != null && str.contains("test-keys")) {
                                zExists = true;
                            }
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 2:
                            try {
                                zExists = new File(b("suFileName")).exists();
                                continue;
                            } catch (Exception e) {
                                lib.android.paypal.com.magnessdk.log.a.a(d.class, e);
                                zExists = false;
                            }
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 3:
                            try {
                                zExists = new File(b("superUserApk")).exists();
                                continue;
                            } catch (Exception e2) {
                                lib.android.paypal.com.magnessdk.log.a.a(d.class, e2);
                                zExists = false;
                            }
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 4:
                            zExists = bx1.b.a(context, new ArrayList(Arrays.asList(lib.android.paypal.com.magnessdk.c.k.KNOWN_ROOT_APPS_PACKAGES.a())));
                            continue;
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 5:
                            zExists = bx1.a.c(lib.android.paypal.com.magnessdk.c.k.a.SU.toString(), lib.android.paypal.com.magnessdk.c.k.SU_PATHS.a());
                            continue;
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 6:
                            zExists = bx1.a.c(lib.android.paypal.com.magnessdk.c.k.a.BUSYBOX.toString(), lib.android.paypal.com.magnessdk.c.k.SU_PATHS.a());
                            continue;
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                        case 7:
                            zExists = bx1.a.c(lib.android.paypal.com.magnessdk.c.k.a.MAGISK.toString(), lib.android.paypal.com.magnessdk.c.k.SU_PATHS.a());
                            continue;
                            b[i2] = Boolean.valueOf(zExists);
                            break;
                    }
                    zExists = false;
                    b[i2] = Boolean.valueOf(zExists);
                }
            }
            return h.c(b);
        }

        public static String b(String str) throws IOException {
            Properties properties = new Properties();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("suFileName=/system/xbin/su\nsuperUserApk=/system/app/Superuser.apk\nemptyIp=0.0.0.0".getBytes("UTF-8"));
            try {
                try {
                    properties.load(byteArrayInputStream);
                } catch (Exception e) {
                    lib.android.paypal.com.magnessdk.log.a.a(d.class, e);
                }
                return properties.getProperty(str);
            } finally {
                byteArrayInputStream.close();
            }
        }
    }

    public static JSONArray i(i20.f fVar) {
        try {
            JSONArray jSONArray = new JSONArray();
            SensorManager sensorManager = (SensorManager) ((Context) fVar.d).getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            Sensor defaultSensor2 = sensorManager.getDefaultSensor(4);
            Sensor defaultSensor3 = sensorManager.getDefaultSensor(2);
            if (defaultSensor != null) {
                JSONObject jSONObjectD = h.d(defaultSensor);
                jSONObjectD.put(lib.android.paypal.com.magnessdk.c.a.SENSOR_TYPE.toString(), lib.android.paypal.com.magnessdk.c.l.AC.toString());
                jSONArray.put(jSONObjectD);
            }
            if (defaultSensor2 != null) {
                JSONObject jSONObjectD2 = h.d(defaultSensor2);
                jSONObjectD2.put(lib.android.paypal.com.magnessdk.c.a.SENSOR_TYPE.toString(), lib.android.paypal.com.magnessdk.c.l.GY.toString());
                jSONArray.put(jSONObjectD2);
            }
            if (defaultSensor3 != null) {
                JSONObject jSONObjectD3 = h.d(defaultSensor3);
                jSONObjectD3.put(lib.android.paypal.com.magnessdk.c.a.SENSOR_TYPE.toString(), lib.android.paypal.com.magnessdk.c.l.MG.toString());
                jSONArray.put(jSONObjectD3);
            }
            return jSONArray;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    public static int m(int i) throws Throwable {
        int length;
        int i2;
        File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
        if (fileArrListFiles == null) {
            length = 12345;
        } else if (i == 3) {
            length = fileArrListFiles.length;
        } else {
            int i3 = 0;
            if (i == 2) {
                int length2 = fileArrListFiles.length;
                i2 = Integer.MAX_VALUE;
                while (true) {
                    if (i3 < length2) {
                        String strE = bx1.a.e(new File(fileArrListFiles[i3].getPath() + "/cpufreq/cpuinfo_min_freq"));
                        if (strE == null || strE.equals("-403")) {
                            length = -403;
                        } else {
                            int i4 = Integer.parseInt(strE);
                            if (i4 < i2) {
                                i2 = i4;
                            }
                            i3++;
                        }
                    } else {
                        length = i2;
                    }
                }
            } else if (i == 1) {
                int length3 = fileArrListFiles.length;
                i2 = 0;
                while (true) {
                    if (i3 < length3) {
                        File file = new File(fileArrListFiles[i3].getPath() + "/cpufreq/cpuinfo_max_freq");
                        String strE2 = bx1.a.e(file);
                        if (strE2 == null || strE2.equals("-403")) {
                            length = -403;
                        } else {
                            int i5 = Integer.parseInt(bx1.a.e(file));
                            if (i5 > i2) {
                                i2 = i5;
                            }
                            i3++;
                        }
                    } else {
                        length = i2;
                    }
                }
            } else {
                length = 12345;
            }
        }
        if (length == 0 || length == Integer.MAX_VALUE) {
            return 12345;
        }
        return length;
    }

    public static JSONObject n() throws Throwable {
        JSONObject jSONObject = new JSONObject();
        try {
            int iM = m(3);
            int iM2 = m(2);
            int iM3 = m(1);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.a.MIN_FREQUENCY.toString(), g.b(Integer.valueOf(iM2)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.a.MAX_FREQUENCY.toString(), g.b(Integer.valueOf(iM3)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.a.CORES.toString(), g.b(Integer.valueOf(iM)));
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return jSONObject;
        }
    }

    public static JSONObject p() {
        JSONObject jSONObject = new JSONObject();
        try {
            String property = System.getProperty("os.name");
            String property2 = System.getProperty("os.version");
            if (TextUtils.isEmpty(property)) {
                property = "";
            }
            if (TextUtils.isEmpty(property2)) {
                property2 = "";
            }
            String str = property + " " + property2;
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.VERSION.toString(), g.b(str.trim()));
            }
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.BOARD.toString(), g.b(Build.BOARD));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.BOOTLOADER.toString(), g.b(Build.BOOTLOADER));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.CPU_ABI1.toString(), g.b(Build.SUPPORTED_ABIS[0]));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.DISPLAY.toString(), g.b(Build.DISPLAY));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.RADIO.toString(), g.b(Build.getRadioVersion()));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.FINGERPRINT.toString(), g.b(Build.FINGERPRINT));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.HARDWARE.toString(), g.b(Build.HARDWARE));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.MANUFACTURER.toString(), g.b(Build.MANUFACTURER));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.PRODUCT.toString(), g.b(Build.PRODUCT));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.TIME.toString(), g.b(Long.valueOf(Build.TIME)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.f.SYSTEM_TYPE.toString(), g.b(System.getProperty("os.arch")));
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return jSONObject;
        }
    }

    public static JSONObject r(Context context) {
        int iHeight;
        float f;
        float f2;
        int iWidth;
        int i;
        float f3;
        float f4;
        JSONObject jSONObject = new JSONObject();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                Rect rectB = androidx.core.os.a.b(a2.b(windowManager));
                iWidth = rectB.width();
                iHeight = rectB.height();
            } else {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                int i2 = point.x;
                int i3 = point.y;
                iWidth = i2;
                iHeight = i3;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f = displayMetrics.density;
            i = displayMetrics.densityDpi;
            f3 = displayMetrics.scaledDensity;
            f4 = displayMetrics.xdpi;
            f2 = displayMetrics.ydpi;
        } else {
            iHeight = 12345;
            f = 12345.0f;
            f2 = 12345.0f;
            iWidth = 12345;
            i = 12345;
            f3 = 12345.0f;
            f4 = 12345.0f;
        }
        try {
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.WIDTH.toString(), g.b(Integer.valueOf(iWidth)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.HEIGHT.toString(), g.b(Integer.valueOf(iHeight)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.DENSITY.toString(), g.b(Float.valueOf(f)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.DENSITY_DPI.toString(), g.b(Integer.valueOf(i)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.SCALE.toString(), g.b(Float.valueOf(f3)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.X_DPI.toString(), g.b(Float.valueOf(f4)));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EnumC0119d.Y_DPI.toString(), g.b(Float.valueOf(f2)));
            return jSONObject;
        } catch (Exception e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return jSONObject;
        }
    }

    public final JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.APP_GUID.toString(), this.c);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.APP_ID.toString(), this.d);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.ANDROID_ID.toString(), this.i);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.APP_VERSION.toString(), this.e);
            String string = lib.android.paypal.com.magnessdk.c.d.APP_FIRST_INSTALL_TIME.toString();
            long j = this.w;
            Long lValueOf = null;
            jSONObject.put(string, j == -1 ? null : Long.valueOf(j));
            String string2 = lib.android.paypal.com.magnessdk.c.d.APP_LAST_UPDATE_TIME.toString();
            long j2 = this.x;
            jSONObject.put(string2, j2 == -1 ? null : Long.valueOf(j2));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.CONF_URL.toString(), this.n);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.COMP_VERSION.toString(), this.o);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.DEVICE_MODEL.toString(), this.f);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.DEVICE_NAME.toString(), this.g);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.GSF_ID.toString(), this.j);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.IS_EMULATOR.toString(), this.r);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.EMULATOR_FLAGS.toString(), this.s);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.IS_ROOTED.toString(), this.t);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.ROOTED_FLAGS.toString(), this.u);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.OS_TYPE.toString(), "Android");
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.OS_VERSION.toString(), this.h);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.PAYLOAD_TYPE.toString(), this.l);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.SMS_ENABLED.toString(), this.q);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.MAC_ADDRS.toString(), this.k);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.MAGNES_GUID.toString(), this.y);
            String string3 = lib.android.paypal.com.magnessdk.c.d.MAGNES_SOURCE.toString();
            int i = this.p;
            jSONObject.put(string3, i == 0 ? null : Integer.valueOf(i));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.NOTIF_TOKEN.toString(), (Object) null);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.SOURCE_APP_VERSION.toString(), this.m);
            String string4 = lib.android.paypal.com.magnessdk.c.d.TOTAL_STORAGE_SPACE.toString();
            long j3 = this.v;
            if (j3 != -1) {
                lValueOf = Long.valueOf(j3);
            }
            jSONObject.put(string4, lValueOf);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.NOT_COLLECTIBLE_LIST.toString(), this.D);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.SENSOR_METADATA.toString(), this.F);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.SCREEN.toString(), this.z);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.CPU.toString(), this.A);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.DISK.toString(), this.B);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.SYSTEM.toString(), this.C);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.USER_AGENT.toString(), this.E);
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.IN_TREATMENT.toString(), g.a);
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return jSONObject;
        }
    }

    public final void k(int i, i20.f fVar) {
        try {
            Context context = (Context) fVar.d;
            boolean z = true;
            switch (i) {
                case 1:
                    String strB = fVar.b;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerAG", 0);
                    String string = sharedPreferences.getString("RiskManagerAG", "");
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    if (strB == null || strB.equals(string)) {
                        if (string.equals("")) {
                            strB = h.b(true);
                            editorEdit.putString("RiskManagerAG", strB);
                        } else {
                            strB = string;
                        }
                        this.c = strB;
                        return;
                    }
                    editorEdit.putString("RiskManagerAG", strB);
                    editorEdit.apply();
                    this.c = strB;
                    return;
                case 2:
                    this.d = context.getPackageName();
                    return;
                case 3:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.e = h.a(context);
                        return;
                    }
                    return;
                case 8:
                    this.o = "5.5.1.release";
                    return;
                case 9:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.n = lib.android.paypal.com.magnessdk.c.h.d.REMOTE_CONFIG_URL.toString();
                        return;
                    }
                    return;
                case 14:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.f = Build.MODEL;
                        return;
                    }
                    return;
                case 15:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.g = Build.DEVICE;
                        return;
                    }
                    return;
                case 32:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                        boolean zD = d(context, "android.permission.ACCESS_WIFI_STATE");
                        String macAddress = null;
                        WifiInfo connectionInfo = zD ? wifiManager.getConnectionInfo() : null;
                        if (connectionInfo != null) {
                            macAddress = connectionInfo.getMacAddress();
                        }
                        this.k = macAddress;
                        return;
                    }
                    return;
                case 34:
                    this.G.getClass();
                    f.b.get(i);
                    return;
                case MimeTypeCheckUtil.APNG_ACTL_OFFSET /* 37 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.h = Build.VERSION.RELEASE;
                        return;
                    }
                    return;
                case 38:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.l = "full";
                        return;
                    }
                    return;
                case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.q = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
                        return;
                    }
                    return;
                case 52:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        StatFs statFs = new StatFs(android.os.Environment.getExternalStorageDirectory().getPath());
                        this.v = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
                        return;
                    }
                    return;
                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        String strA = c.a(context);
                        if (strA == null || !strA.contains("1")) {
                            z = false;
                        }
                        this.r = z;
                        return;
                    }
                    return;
                case 60:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        String strA2 = d.a(context);
                        this.t = strA2 != null ? strA2.contains("1") : false;
                        return;
                    }
                    return;
                case 62:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.p = fVar.a;
                        return;
                    }
                    return;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.m = h.a(context);
                        return;
                    }
                    return;
                case 65:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.w = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
                        return;
                    }
                    return;
                case 66:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.x = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
                        return;
                    }
                    return;
                case 69:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.i = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        return;
                    }
                    return;
                case 70:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.j = q(context);
                        return;
                    }
                    return;
                case 86:
                    JSONObject jSONObjectH = g.h(context);
                    this.y = jSONObjectH;
                    g.b = jSONObjectH.optString("id");
                    return;
                case 88:
                    this.G.getClass();
                    if (f.c) {
                        this.G.getClass();
                        this.D = f.d;
                        return;
                    }
                    return;
                case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.A = n();
                        return;
                    }
                    return;
                case EventCenter.EVENT_POWER_DISCONNECTED /* 91 */:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.z = r(context);
                        return;
                    }
                    return;
                case 93:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.B = o();
                        return;
                    }
                    return;
                case 94:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.C = p();
                        return;
                    }
                    return;
                case 95:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("dua", g.b(WebSettings.getDefaultUserAgent(context)));
                            break;
                        } catch (Exception e) {
                            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
                        }
                        this.E = jSONObject;
                        return;
                    }
                    return;
                case 100:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.u = d.a(context);
                        return;
                    }
                    return;
                case 101:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.F = i(fVar);
                        return;
                    }
                    return;
                case 103:
                    this.G.getClass();
                    if (f.b.get(i)) {
                        this.s = c.a(context);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (Exception e2) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e2);
        }
        lib.android.paypal.com.magnessdk.log.a.a(i.class, e2);
    }

    public final void l(i20.f fVar, e eVar, f fVar2) {
        this.G = fVar2;
        boolean z = lib.android.paypal.com.magnessdk.log.a.a;
        k(1, fVar);
        k(2, fVar);
        k(3, fVar);
        k(65, fVar);
        k(66, fVar);
        k(69, fVar);
        k(8, fVar);
        k(9, fVar);
        k(14, fVar);
        k(15, fVar);
        k(70, fVar);
        k(59, fVar);
        k(103, fVar);
        k(60, fVar);
        k(100, fVar);
        k(32, fVar);
        k(86, fVar);
        k(62, fVar);
        k(34, fVar);
        k(37, fVar);
        k(38, fVar);
        k(63, fVar);
        k(47, fVar);
        k(52, fVar);
        k(88, fVar);
        g.a = false;
        if (f(eVar, fVar.a, g.b, "hw", (Context) fVar.d)) {
            k(91, fVar);
            k(90, fVar);
            k(93, fVar);
            k(94, fVar);
            k(95, fVar);
            k(101, fVar);
        }
        j();
    }

    public final JSONObject o() {
        JSONObject jSONObject = new JSONObject();
        StatFs statFs = new StatFs(android.os.Environment.getDataDirectory().getPath());
        long blockSize = ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount());
        try {
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.b.TOTAL_SD.toString(), g.b(Long.valueOf(a(601))));
            jSONObject.put(lib.android.paypal.com.magnessdk.c.d.b.TOTAL_UD.toString(), g.b(Long.valueOf(blockSize)));
            return jSONObject;
        } catch (JSONException e) {
            lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
            return jSONObject;
        }
    }

    public final String q(Context context) {
        Uri uri;
        try {
            uri = Uri.parse("content://com.google.android.gsf.gservices");
        } catch (Exception unused) {
            uri = null;
        }
        if (uri != null && d(context, "com.google.android.providers.gsf.permission.READ_GSERVICES")) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, new String[]{"android_id"}, null);
            try {
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && cursorQuery.getColumnCount() >= 2) {
                            return Long.toHexString(Long.parseLong(cursorQuery.getString(1)));
                        }
                        return null;
                    } catch (NumberFormatException e) {
                        lib.android.paypal.com.magnessdk.log.a.a(i.class, e);
                        return null;
                    }
                }
            } finally {
                cursorQuery.close();
            }
        }
        return null;
    }
}
