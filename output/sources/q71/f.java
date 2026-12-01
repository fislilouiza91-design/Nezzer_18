package q71;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliexpress.service.utils.l;
import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;
import com.aliexpress.turtle.base.pojo.ActivityStackStrategy;
import com.aliexpress.turtle.base.pojo.AopStrategy;
import com.aliexpress.turtle.base.pojo.CrashStrategy;
import com.aliexpress.turtle.base.pojo.EmasStatStrategy;
import com.aliexpress.turtle.base.pojo.LperfStatStrategy;
import com.aliexpress.turtle.base.pojo.MemoryStrategy;
import com.aliexpress.turtle.base.pojo.ThreadExceptionStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategy;
import com.aliexpress.turtle.base.pojo.VersionStrategyInfo;
import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;
import com.google.android.play.core.splitinstall.internal.i0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile f f66296k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LperfStatStrategy f66297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EmasStatStrategy f66298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ThreadExceptionStrategy f66299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AopStrategy f66300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ActivityStackStrategy f66301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActivityManagerFixStrategy f66302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WindowCallbackFixStrategy f66303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MemoryStrategy f66304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CrashStrategy f66305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f66306j = new Handler(Looper.getMainLooper());

    public static EmasStatStrategy d() {
        String strB = i.a().b("emasStatStrategyV2");
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            EmasStatStrategy emasStatStrategy = new EmasStatStrategy();
            emasStatStrategy.enabled = true;
            VersionStrategy versionStrategy = new VersionStrategy();
            versionStrategy.versionName = "*";
            versionStrategy.enabled = true;
            for (String str : strB.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split("\\$");
                    if (strArrSplit.length == 2) {
                        String str2 = strArrSplit[0];
                        String[] strArrSplit2 = strArrSplit[1].split(",");
                        if ("whitePageList".equals(str2)) {
                            versionStrategy.whitePageList = Arrays.asList(strArrSplit2);
                        } else if ("blackPageList".equals(str2)) {
                            versionStrategy.blackPageList = Arrays.asList(strArrSplit2);
                        } else if ("calculateBlackList".equals(str2)) {
                            versionStrategy.calculateBlackList = Arrays.asList(strArrSplit2);
                        }
                    }
                }
            }
            VersionStrategyInfo versionStrategyInfo = new VersionStrategyInfo();
            emasStatStrategy.versionStrategy = versionStrategyInfo;
            versionStrategyInfo.enabled = true;
            versionStrategyInfo.versions = new ArrayList();
            emasStatStrategy.versionStrategy.versions.add(versionStrategy);
            return emasStatStrategy;
        } catch (Exception unused) {
            return null;
        }
    }

    public static f f() {
        if (f66296k == null) {
            synchronized (f.class) {
                try {
                    if (f66296k == null) {
                        f66296k = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66296k;
    }

    public final AopStrategy a() {
        AopStrategy aopStrategy = this.f66300d;
        if (aopStrategy != null) {
            return aopStrategy;
        }
        try {
            if (!i0.f46276d) {
                String strB = i.a().b("aopStrategy");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i12 = ie.a.f55925a;
                        this.f66300d = (AopStrategy) JSON.parseObject(strB, AopStrategy.class);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return this.f66300d;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:5:0x0005, B:7:0x0009, B:12:0x0027, B:15:0x002d, B:17:0x0031, B:9:0x0019), top: B:24:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #0 {Exception -> 0x002b, blocks: (B:5:0x0005, B:7:0x0009, B:12:0x0027, B:15:0x002d, B:17:0x0031, B:9:0x0019), top: B:24:0x0005, inners: #1 }] */
    public final CrashStrategy b() {
        CrashStrategy crashStrategy = this.f66305i;
        if (crashStrategy != null) {
            return crashStrategy;
        }
        try {
            if (!i0.f46281i) {
                String strB = i.a().b("exceptionStrategy");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i12 = ie.a.f55925a;
                        this.f66305i = (CrashStrategy) JSON.parseObject(strB, CrashStrategy.class);
                    } catch (Throwable th2) {
                        th2.toString();
                    }
                    if (this.f66305i == null) {
                        CrashStrategy crashStrategy2 = new CrashStrategy();
                        crashStrategy2.setEnabled(true);
                        crashStrategy2.setStatUCCrashInfo(false);
                        crashStrategy2.setStatMotuCrashInfo(false);
                        crashStrategy2.setIgnoreUnexpType(true);
                        crashStrategy2.setEnabledControl(true);
                        crashStrategy2.setMotuLogCount(5);
                        this.f66305i = crashStrategy2;
                    }
                } else if (this.f66305i == null) {
                    CrashStrategy crashStrategy3 = new CrashStrategy();
                    crashStrategy3.setEnabled(true);
                    crashStrategy3.setStatUCCrashInfo(false);
                    crashStrategy3.setStatMotuCrashInfo(false);
                    crashStrategy3.setIgnoreUnexpType(true);
                    crashStrategy3.setEnabledControl(true);
                    crashStrategy3.setMotuLogCount(5);
                    this.f66305i = crashStrategy3;
                }
            } else if (this.f66305i == null) {
                CrashStrategy crashStrategy4 = new CrashStrategy();
                crashStrategy4.setEnabled(true);
                crashStrategy4.setStatUCCrashInfo(false);
                crashStrategy4.setStatMotuCrashInfo(false);
                crashStrategy4.setIgnoreUnexpType(true);
                crashStrategy4.setEnabledControl(true);
                crashStrategy4.setMotuLogCount(5);
                this.f66305i = crashStrategy4;
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        CrashStrategy crashStrategy5 = this.f66305i;
        return crashStrategy5 == null ? CrashStrategy.buildDefaultCrashStrategy() : crashStrategy5;
    }

    public final EmasStatStrategy c() {
        EmasStatStrategy emasStatStrategy = this.f66298b;
        if (emasStatStrategy != null) {
            return emasStatStrategy;
        }
        try {
            if (!i0.f46273a) {
                EmasStatStrategy emasStatStrategyD = d();
                this.f66298b = emasStatStrategyD;
                if (emasStatStrategyD == null) {
                    String strB = i.a().b("emasStatStrategy");
                    if (!TextUtils.isEmpty(strB)) {
                        try {
                            int i12 = ie.a.f55925a;
                            this.f66298b = (EmasStatStrategy) JSON.parseObject(strB, EmasStatStrategy.class);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return this.f66298b;
    }

    public final LperfStatStrategy e() {
        LperfStatStrategy lperfStatStrategy = this.f66297a;
        if (lperfStatStrategy != null) {
            return lperfStatStrategy;
        }
        try {
            if (!i0.f46274b) {
                String strB = i.a().b("hookStrategy");
                l.e("StrategyManager", "hookInstrumentation hookStrategy: " + strB, new Object[0]);
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        int i12 = ie.a.f55925a;
                        this.f66297a = (LperfStatStrategy) JSON.parseObject(strB, LperfStatStrategy.class);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return this.f66297a;
    }
}
