package com.aliexpress.adc.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.io.Serializable;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static float a = -1.0f;
    public static int b = -1;

    @SuppressLint({"SimpleDateFormat"})
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590008414")) {
            return (String) iSurgeon.surgeon$dispatch("-1590008414", new Object[]{str});
        }
        try {
            return t(MessageDigest.getInstance("MD5").digest(str.getBytes("utf-8")));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-548104462") ? ((Integer) iSurgeon.surgeon$dispatch("-548104462", new Object[]{Integer.valueOf(i)})).intValue() : Math.round(d() * i);
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900443474")) {
            return (String) iSurgeon.surgeon$dispatch("-1900443474", new Object[0]);
        }
        try {
            return c.format(new Date());
        } catch (Throwable th) {
            d.k(th);
            return null;
        }
    }

    public static float d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-977739242")) {
            return ((Float) iSurgeon.surgeon$dispatch("-977739242", new Object[0])).floatValue();
        }
        if (a < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            a = (InstrumentAPI.support(iSurgeon2, "72943515") ? (Context) iSurgeon2.surgeon$dispatch("72943515", new Object[0]) : ir.c.b()).getResources().getDisplayMetrics().density;
        }
        return a;
    }

    public static String e(Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999452174")) {
            return (String) iSurgeon.surgeon$dispatch("999452174", new Object[]{th});
        }
        StringBuilder sb = new StringBuilder();
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            StackTraceElement[] stackTrace = cause.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                sb.append("Caused By:\n");
                sb.append(cause.getClass() + ": " + cause.getMessage() + "\n");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb.append("at " + stackTraceElement + '\n');
                }
            }
        }
        String string = sb.toString();
        return TextUtils.isEmpty(string) ? th.toString() : string;
    }

    public static String f(String str, Serializable serializable) {
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-673509480")) {
            return (String) iSurgeon.surgeon$dispatch("-673509480", new Object[]{str, serializable, null});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-960165804")) {
            return (String) iSurgeon2.surgeon$dispatch("-960165804", new Object[]{str, serializable, null, Boolean.FALSE});
        }
        if (serializable == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (serializable instanceof String) {
            jSONString = a0.b(new StringBuilder("'"), (String) serializable, "'");
        } else {
            jSONString = serializable instanceof JSONObject ? ((JSONObject) serializable).toJSONString() : serializable.toString();
        }
        return android.taobao.windvane.extra.uc.m.a("(function(){var customEvent = new CustomEvent('", str, "', {'detail':", jSONString, "});customEvent.origin='null';dispatchEvent(customEvent);})()");
    }

    public static Fragment g(FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331618541")) {
            return (Fragment) iSurgeon.surgeon$dispatch("331618541", new Object[]{fragmentActivity});
        }
        try {
            List listF = fragmentActivity.getSupportFragmentManager().c.f();
            if (listF != null && !listF.isEmpty()) {
                for (int size = listF.size() - 1; size >= 0; size--) {
                    ke.f fVar = (Fragment) listF.get(size);
                    if ((fVar instanceof ke.f) && fVar.isVisible() && !TextUtils.isEmpty(fVar.getPage())) {
                        return fVar;
                    }
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            d.k(th);
        }
    }

    public static int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1922322652") ? ((Integer) iSurgeon.surgeon$dispatch("1922322652", new Object[0])).intValue() : ir.c.b().getResources().getDisplayMetrics().heightPixels;
    }

    public static int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1273087865") ? ((Integer) iSurgeon.surgeon$dispatch("-1273087865", new Object[0])).intValue() : ir.c.b().getResources().getDisplayMetrics().widthPixels;
    }

    public static int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916501177")) {
            return ((Integer) iSurgeon.surgeon$dispatch("916501177", new Object[0])).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        return k(InstrumentAPI.support(iSurgeon2, "72943515") ? (Context) iSurgeon2.surgeon$dispatch("72943515", new Object[0]) : ir.c.b());
    }

    public static int k(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980734539")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1980734539", new Object[]{context})).intValue();
        }
        try {
            int i = b;
            if (i != -1) {
                return i;
            }
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
            if (dimensionPixelSize == 0) {
                dimensionPixelSize = b(39);
            }
            b = dimensionPixelSize;
            return dimensionPixelSize;
        } catch (Throwable unused) {
            return b(39);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static boolean l(String str, String str2, @NonNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2037188100")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2037188100", new Object[]{str, str2, arrayList})).booleanValue();
        }
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Uri uri = Uri.parse(str);
                Uri uri2 = Uri.parse(str2);
                if (uri != null && uri2 != null && TextUtils.equals(uri.getHost(), uri2.getHost()) && TextUtils.equals(uri.getPath(), uri2.getPath())) {
                    for (String str3 : uri.getQueryParameterNames()) {
                        if (!arrayList.contains(str3) && !TextUtils.equals(uri.getQueryParameter(str3), uri2.getQueryParameter(str3))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            d.k(th);
            return false;
        }
    }

    public static boolean m(String str, String str2, @NonNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528096864")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1528096864", new Object[]{str, str2, arrayList})).booleanValue();
        }
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Uri uri = Uri.parse(str);
                Uri uri2 = Uri.parse(str2);
                if (uri != null && uri2 != null && TextUtils.equals(uri.getHost(), uri2.getHost()) && TextUtils.equals(uri.getPath(), uri2.getPath())) {
                    HashSet hashSet = new HashSet(arrayList);
                    HashSet<String> hashSet2 = new HashSet(uri.getQueryParameterNames());
                    HashSet hashSet3 = new HashSet(uri2.getQueryParameterNames());
                    hashSet2.removeAll(hashSet);
                    hashSet3.removeAll(hashSet);
                    if (hashSet2.equals(hashSet3)) {
                        for (String str3 : hashSet2) {
                            if (!uri.getQueryParameters(str3).equals(uri2.getQueryParameters(str3))) {
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            d.k(th);
            return false;
        }
    }

    public static Integer n(String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784624865")) {
            return (Integer) iSurgeon.surgeon$dispatch("1784624865", new Object[]{str});
        }
        if (TextUtils.isEmpty(str) || str.charAt(0) != '#') {
            return null;
        }
        if (str.length() == 7) {
            str2 = "#ff" + str.substring(1);
        } else {
            if (str.length() != 9) {
                return null;
            }
            str2 = "#" + str.substring(7) + str.substring(1, 7);
        }
        try {
            return Integer.valueOf((int) Long.parseLong(str2.substring(1), 16));
        } catch (Exception unused) {
            return null;
        }
    }

    public static int o(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1873307204") ? ((Integer) iSurgeon.surgeon$dispatch("-1873307204", new Object[]{Float.valueOf(f)})).intValue() : (int) ((f / d()) + 0.5f);
    }

    public static float p(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1061194656") ? ((Float) iSurgeon.surgeon$dispatch("-1061194656", new Object[]{Integer.valueOf(i)})).floatValue() : (i * 750.0f) / i();
    }

    public static int q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "434208769") ? ((Integer) iSurgeon.surgeon$dispatch("434208769", new Object[]{Integer.valueOf(i)})).intValue() : Math.round((i() * i) / 750.0f);
    }

    public static float r(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "605057268") ? ((Float) iSurgeon.surgeon$dispatch("605057268", new Object[]{Float.valueOf(f)})).floatValue() : f / 7.5f;
    }

    public static JSONObject s(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108922927")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2108922927", new Object[]{str});
        }
        try {
            return JSON.parseObject(str);
        } catch (Exception e) {
            d.k(e);
            return null;
        }
    }

    public static String t(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401448665")) {
            return (String) iSurgeon.surgeon$dispatch("-1401448665", new Object[]{bArr});
        }
        char[] charArray = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            sb.append(charArray[(bArr[i] >> 4) & 15]);
            sb.append(charArray[bArr[i] & 15]);
        }
        return sb.toString();
    }
}
