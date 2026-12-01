package sh0;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68238b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f68239c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f68240d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f68241e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f68242f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f68243g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f68244h = 30;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f68245i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f68246j = 300;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f68247k = {PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, 480, 720, 960};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int[] f68248l = {272, 650, 840, 10000};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static float f68249m = 4.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f68250a;

    @Override // sh0.a
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-300494126") ? (String) iSurgeon.surgeon$dispatch("-300494126", new Object[]{this}) : "ae_android_new_painter_config";
    }

    @Override // sh0.a
    public final void b(String str, Map<String, String> map) {
        Long lValueOf;
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-478973369")) {
            iSurgeon.surgeon$dispatch("-478973369", new Object[]{this, str, map});
            return;
        }
        if (map == null || this.f68250a == null) {
            return;
        }
        Float fValueOf = null;
        try {
            String str2 = map.get("gifDisCacheSize");
            lValueOf = !TextUtils.isEmpty(str2) ? Long.valueOf(Long.parseLong(str2)) : null;
            try {
                String str3 = map.get("fadeInDuration");
                numValueOf = !TextUtils.isEmpty(str3) ? Integer.valueOf(Integer.parseInt(str3)) : null;
                try {
                    String str4 = map.get("ratioThreshold");
                    if (!TextUtils.isEmpty(str4)) {
                        fValueOf = Float.valueOf(Float.parseFloat(str4));
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                numValueOf = null;
            }
        } catch (Exception unused3) {
            lValueOf = null;
            numValueOf = null;
        }
        SharedPreferences.Editor editorPutBoolean = this.f68250a.edit().putBoolean("notMakerAPM", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("notMakerAPM"))).putBoolean("remTransform", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("remTransform"))).putBoolean("urlCacheEnable", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("urlCacheEnable"))).putBoolean("moreLevelMemoryRead2", !TextUtils.equals("false", map.get("moreLevelMemoryRead2"))).putString("cdnConfig", map.get("cdnConfig")).putString("cdnConfigNew", map.get("cdnConfigNew")).putBoolean("gifDisCacheEnable", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("gifDisCacheEnable"))).putBoolean("threadPerformance", true ^ TextUtils.equals("false", map.get("threadPerformance"))).putBoolean("urlFailureCache", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("urlFailureCache"))).putBoolean("kfPathCheckEnable", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("kfPathCheckEnable"))).putBoolean("netWorkChangeEnable", TextUtils.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, map.get("netWorkChangeEnable")));
        if (lValueOf != null) {
            editorPutBoolean.putLong("gifDisCacheSize", lValueOf.longValue());
        }
        if (numValueOf != null) {
            editorPutBoolean.putInt("fadeInDuration", numValueOf.intValue());
        }
        if (fValueOf != null) {
            editorPutBoolean.putFloat("ratioThreshold", fValueOf.floatValue());
        }
        editorPutBoolean.apply();
    }

    @Override // sh0.a
    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444658051")) {
            iSurgeon.surgeon$dispatch("-444658051", new Object[]{this, application});
            return;
        }
        if (application != null) {
            this.f68250a = application.getSharedPreferences("Painter_Orange_init_Config", 0);
        }
        SharedPreferences sharedPreferences = this.f68250a;
        if (sharedPreferences == null) {
            return;
        }
        f68238b = sharedPreferences.getBoolean("notMakerAPM", false);
        this.f68250a.getBoolean("remTransform", false);
        this.f68250a.getBoolean("moreLevelMemoryRead2", true);
        f68240d = this.f68250a.getBoolean("threadPerformance", true);
        f68241e = this.f68250a.getBoolean("urlCacheEnable", false);
        f68242f = this.f68250a.getBoolean("urlFailureCache", false);
        f68243g = this.f68250a.getBoolean("kfPathCheckEnable", false);
        f68239c = this.f68250a.getBoolean("netWorkChangeEnable", false);
        f68245i = this.f68250a.getBoolean("gifDisCacheEnable", false);
        f68244h = this.f68250a.getLong("gifDisCacheSize", 30L);
        f68246j = this.f68250a.getInt("fadeInDuration", 300);
        f68249m = this.f68250a.getFloat("ratioThreshold", 4.0f);
        try {
            d(this.f68250a.getString("cdnConfigNew", null));
        } catch (Exception unused) {
        }
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441703417")) {
            iSurgeon.surgeon$dispatch("441703417", new Object[]{this, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length > 0) {
            f68247k = new int[strArrSplit.length];
            f68248l = new int[strArrSplit.length];
        }
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            String[] strArrSplit2 = strArrSplit[i12].split(Constants.Symbol.COLON);
            f68247k[i12] = Integer.parseInt(strArrSplit2[0]);
            f68248l[i12] = Integer.parseInt(strArrSplit2[1]);
        }
        Arrays.toString(f68247k);
        Arrays.toString(f68248l);
    }
}
