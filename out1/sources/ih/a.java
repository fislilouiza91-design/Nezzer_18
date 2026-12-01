package ih;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.appupdate.h;
import com.ut.device.UTDevice;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import kh.e;
import ph.c;
import ph.i;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f14041a;

    /* JADX WARN: Code duplicated, block: B:111:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:98:0x017a  */
    public static h a(Context context) {
        SharedPreferences sharedPreferences;
        String string;
        String string2;
        h hVar;
        String strD;
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = null;
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("Alvin3", 0);
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("UTCommon", 0);
        if (sharedPreferences3 != null && sharedPreferences2 != null) {
            String string3 = sharedPreferences2.getString("EI", null);
            String string4 = sharedPreferences2.getString("SI", null);
            if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
                String string5 = sharedPreferences3.getString("EI", null);
                String string6 = sharedPreferences3.getString("SI", null);
                if (!string3.equals(string5)) {
                    SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                    editorEdit.putString("EI", string3);
                    editorEdit.commit();
                }
                if (!string4.equals(string6)) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences3.edit();
                    editorEdit2.putString("SI", string4);
                    editorEdit2.commit();
                }
            }
        }
        int i10 = b.f14042a;
        SharedPreferences sharedPreferences4 = context.getSharedPreferences("UTCommon", 0);
        String str6 = CodeInputView.EMPTY_TEXT;
        if (sharedPreferences4 != null) {
            String string7 = sharedPreferences4.getString("EI", CodeInputView.EMPTY_TEXT);
            if (!m.e(string7)) {
                str6 = string7;
            }
        }
        String str7 = CodeInputView.EMPTY_TEXT;
        if (sharedPreferences4 != null) {
            String string8 = sharedPreferences4.getString("SI", CodeInputView.EMPTY_TEXT);
            if (!m.e(string8)) {
                str7 = string8;
            }
        }
        if (m.e(str6) || m.e(str7) || m.e(str6)) {
            int i11 = b.f14042a;
            sharedPreferences = context.getSharedPreferences("Alvin3", 0);
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("EI", CodeInputView.EMPTY_TEXT);
                if (m.e(string)) {
                    string = CodeInputView.EMPTY_TEXT;
                }
            } else {
                string = CodeInputView.EMPTY_TEXT;
            }
            if (sharedPreferences != null) {
                string2 = sharedPreferences.getString("SI", CodeInputView.EMPTY_TEXT);
                if (m.e(string2)) {
                    string2 = CodeInputView.EMPTY_TEXT;
                }
            } else {
                string2 = CodeInputView.EMPTY_TEXT;
            }
            if (sharedPreferences != null) {
                m.e(sharedPreferences.getString("DID", CodeInputView.EMPTY_TEXT));
            }
            if (!m.e(string) || m.e(string2)) {
                hVar = new h();
                Random random = i.f15328a;
                synchronized (i.class) {
                    strD = i.f15329b;
                }
                if (m.e(strD)) {
                    strD = n.a.d();
                }
                String strC = n.a.c();
                hVar.a = strD;
                hVar.b = strC;
                c(context, strD, strC);
            } else {
                try {
                    str = new String(c.a(string.getBytes("UTF-8")), "UTF-8");
                    try {
                        str5 = new String(c.a(string2.getBytes("UTF-8")), "UTF-8");
                    } catch (UnsupportedEncodingException e10) {
                        e = e10;
                        e.printStackTrace();
                    } catch (IOException e11) {
                        e = e11;
                        e.printStackTrace();
                    }
                } catch (UnsupportedEncodingException e12) {
                    e = e12;
                    str = null;
                } catch (IOException e13) {
                    e = e13;
                    str = null;
                }
                h hVar2 = new h();
                hVar2.a = string;
                hVar2.b = string2;
                c(context, str, str5);
                hVar = hVar2;
            }
        } else {
            try {
                str2 = new String(c.a(str6.getBytes("UTF-8")), "UTF-8");
                try {
                    str3 = new String(c.a(str7.getBytes("UTF-8")), "UTF-8");
                    try {
                        str4 = new String(c.a(str6.getBytes("UTF-8")), "UTF-8");
                    } catch (UnsupportedEncodingException e14) {
                        e = e14;
                        e.printStackTrace();
                        str4 = null;
                    } catch (IOException e15) {
                        e = e15;
                        e.printStackTrace();
                        str4 = null;
                    }
                } catch (UnsupportedEncodingException e16) {
                    e = e16;
                    str3 = null;
                } catch (IOException e17) {
                    e = e17;
                    str3 = null;
                }
            } catch (UnsupportedEncodingException e18) {
                e = e18;
                str2 = null;
                str3 = null;
            } catch (IOException e19) {
                e = e19;
                str2 = null;
                str3 = null;
            }
            if (m.e(str2) || m.e(str3) || m.e(str4)) {
                int i12 = b.f14042a;
                sharedPreferences = context.getSharedPreferences("Alvin3", 0);
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString("EI", CodeInputView.EMPTY_TEXT);
                    if (m.e(string)) {
                        string = CodeInputView.EMPTY_TEXT;
                    }
                } else {
                    string = CodeInputView.EMPTY_TEXT;
                }
                if (sharedPreferences != null) {
                    string2 = sharedPreferences.getString("SI", CodeInputView.EMPTY_TEXT);
                    if (m.e(string2)) {
                        string2 = CodeInputView.EMPTY_TEXT;
                    }
                } else {
                    string2 = CodeInputView.EMPTY_TEXT;
                }
                if (sharedPreferences != null) {
                    m.e(sharedPreferences.getString("DID", CodeInputView.EMPTY_TEXT));
                }
                if (m.e(string)) {
                    hVar = new h();
                    Random random2 = i.f15328a;
                    synchronized (i.class) {
                        strD = i.f15329b;
                        if (m.e(strD)) {
                            strD = n.a.d();
                        }
                        String strC2 = n.a.c();
                        hVar.a = strD;
                        hVar.b = strC2;
                        c(context, strD, strC2);
                    }
                } else {
                    hVar = new h();
                    Random random3 = i.f15328a;
                    synchronized (i.class) {
                        strD = i.f15329b;
                        if (m.e(strD)) {
                            strD = n.a.d();
                        }
                        String strC3 = n.a.c();
                        hVar.a = strD;
                        hVar.b = strC3;
                        c(context, strD, strC3);
                    }
                }
            } else {
                hVar = new h();
                hVar.a = str2;
                hVar.b = str3;
            }
        }
        UTDevice.getUtdid(context);
        if (m.e((String) hVar.a)) {
            hVar.a = n.a.b();
        }
        if (m.e((String) hVar.b)) {
            hVar.b = n.a.c();
        }
        return hVar;
    }

    public static synchronized h b(Context context) {
        TimeZone timeZone;
        h hVar = f14041a;
        if (hVar != null) {
            return hVar;
        }
        if (context == null) {
            return null;
        }
        h hVarA = a(context);
        if (hVarA != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return null;
                }
                String str = Build.MODEL;
                try {
                    hVarA.c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Exception unused) {
                    hVarA.c = "Unknown";
                }
                String str2 = Build.BRAND;
                String property = System.getProperty("java.vm.name");
                if (property == null || !property.toLowerCase().contains("lemur")) {
                    System.getProperty("ro.yunos.version");
                }
                String str3 = Build.VERSION.RELEASE;
                Configuration configuration = new Configuration();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                Locale locale = configuration.locale;
                if (locale != null) {
                    locale.getCountry();
                    configuration.locale.toString();
                    Calendar calendar = Calendar.getInstance(configuration.locale);
                    if (calendar != null && (timeZone = calendar.getTimeZone()) != null) {
                        timeZone.getRawOffset();
                    }
                }
                try {
                    ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(new DisplayMetrics());
                } catch (Exception unused2) {
                }
                e.a(context);
                e.a(context);
                telephonyManager.getNetworkOperatorName();
            } catch (Exception unused3) {
                return null;
            }
        }
        f14041a = hVarA;
        return hVarA;
    }

    public static void c(Context context, String str, String str2) {
        String strC;
        String strC2;
        if (context == null || m.e(str) || m.e(str2)) {
            return;
        }
        int i10 = b.f14042a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("UTCommon", 0);
        try {
            strC = c.c(str.getBytes("UTF-8"));
            try {
                strC2 = c.c(str2.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                e = e10;
                e.printStackTrace();
                strC2 = null;
            }
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            strC = null;
        }
        if (m.e(strC) || m.e(strC2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.putString("EI", strC);
        }
        if (editorEdit == null && sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
        }
        if (editorEdit != null) {
            editorEdit.putString("SI", strC2);
        }
        if (editorEdit != null) {
            editorEdit.apply();
        }
        if (sharedPreferences != null) {
            context.getSharedPreferences("UTCommon", 0);
        }
    }
}
