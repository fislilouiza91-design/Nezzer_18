package com.aliexpress.adc.sdk.network;

import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import anet.channel.strategy.n;
import anet.channel.strategy.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.e;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.NetWorkUtil;
import da0.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class NetWorkStatus {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean b = true;

    @NotNull
    public static final NetWorkStatus a = new NetWorkStatus();

    @NotNull
    public static MobileNetworkType c = MobileNetworkType.MOBILE_NETWORK_TYPE_5G;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/adc/sdk/network/NetWorkStatus$MobileNetworkType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "MOBILE_NETWORK_TYPE_2G", "MOBILE_NETWORK_TYPE_3G", "MOBILE_NETWORK_TYPE_4G", "MOBILE_NETWORK_TYPE_5G", "MOBILE_NETWORK_TYPE_OTHER", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum MobileNetworkType {
        MOBILE_NETWORK_TYPE_2G,
        MOBILE_NETWORK_TYPE_3G,
        MOBILE_NETWORK_TYPE_4G,
        MOBILE_NETWORK_TYPE_5G,
        MOBILE_NETWORK_TYPE_OTHER
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[NetWorkUtil.MobileNetworkType.values().length];
            try {
                iArr[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[MobileNetworkType.values().length];
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_5G.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[MobileNetworkType.MOBILE_NETWORK_TYPE_OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    public static void a(final AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705643971")) {
            iSurgeon.surgeon$dispatch("-705643971", new Object[]{aEApp});
            return;
        }
        try {
            NetWorkUtil.b(new NetWorkUtil.f() { // from class: or.f
                public final void a(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
                    NetWorkStatus.c(aEApp, connectType, mobileNetworkType);
                }
            });
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public static void b(AEApp aEApp, NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
        Object obj;
        MobileNetworkType mobileNetworkType2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458479381")) {
            iSurgeon.surgeon$dispatch("-1458479381", new Object[]{aEApp, connectType, mobileNetworkType});
            return;
        }
        NetWorkStatus netWorkStatus = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1537450040")) {
            iSurgeon2.surgeon$dispatch("-1537450040", new Object[]{netWorkStatus, aEApp, connectType, mobileNetworkType});
            return;
        }
        try {
            b = connectType == NetWorkUtil.ConnectType.CONNECT_TYPE_WIFI;
            if (mobileNetworkType == NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN) {
                mobileNetworkType2 = netWorkStatus.g(aEApp) ? MobileNetworkType.MOBILE_NETWORK_TYPE_5G : MobileNetworkType.MOBILE_NETWORK_TYPE_OTHER;
            } else {
                int i = mobileNetworkType == null ? -1 : a.a[mobileNetworkType.ordinal()];
                if (i == 1) {
                    mobileNetworkType2 = MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
                } else if (i != 2) {
                    mobileNetworkType2 = i != 3 ? MobileNetworkType.MOBILE_NETWORK_TYPE_OTHER : MobileNetworkType.MOBILE_NETWORK_TYPE_2G;
                } else {
                    mobileNetworkType2 = MobileNetworkType.MOBILE_NETWORK_TYPE_3G;
                }
            }
            c = mobileNetworkType2;
            com.aliexpress.service.utils.l.a("==NetWorkStatus", "isWifi = " + b + " , currentNetWorkType = " + c, new Object[0]);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            d.j("NetWorkStatus#onNetWorkTypeChanged", th2);
        }
    }

    public static void c(final AEApp aEApp, final NetWorkUtil.ConnectType connectType, final NetWorkUtil.MobileNetworkType mobileNetworkType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220301478")) {
            iSurgeon.surgeon$dispatch("220301478", new Object[]{aEApp, connectType, mobileNetworkType});
        } else {
            TaskUtil.h(new Runnable() { // from class: or.g
                @Override // java.lang.Runnable
                public final void run() {
                    NetWorkStatus.b(aEApp, connectType, mobileNetworkType);
                }
            }, "NetWorkStatus#onChanged");
        }
    }

    @JvmStatic
    public static final void f(@Nullable AEApp aEApp) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241360029")) {
            iSurgeon.surgeon$dispatch("-241360029", new Object[]{aEApp});
        } else {
            TaskUtil.h(new c(aEApp, i), "NetWorkStatus#init");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String d() throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341220681")) {
            return (String) iSurgeon.surgeon$dispatch("1341220681", new Object[]{this});
        }
        if (b) {
            return "WIFI";
        }
        int i = a.b[c.ordinal()];
        if (i == 1) {
            return "2G";
        }
        if (i == 2) {
            return "3G";
        }
        if (i == 3) {
            return "4G";
        }
        if (i == 4) {
            return "5G";
        }
        if (i == 5) {
            return "OTHER";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264149979")) {
            return ((Double) iSurgeon.surgeon$dispatch("-264149979", new Object[]{this})).doubleValue();
        }
        try {
            AtomicBoolean atomicBoolean = b4.a.a;
            j3.c.b.a.getClass();
            double d = j3.c.l;
            d.e("getRealNetSpeed: netSpeedValue = " + d);
            return d;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return Double.MAX_VALUE;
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
    public final boolean g(AEApp aEApp) {
        PackageManager packageManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200604237")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-200604237", new Object[]{this, aEApp})).booleanValue();
        }
        if (aEApp != 0) {
            try {
                if (Build.VERSION.SDK_INT >= 29 && (packageManager = aEApp.getPackageManager()) != null && packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", aEApp.getPackageName()) == 0) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) aEApp.getSystemService("connectivity");
                    if (connectivityManager == null) {
                        Result.constructor-impl(l.a);
                        return true;
                    }
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || activeNetworkInfo.getType() != 0 || !activeNetworkInfo.isConnected() || activeNetworkInfo.getSubtype() != 20) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return true;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "849818197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("849818197", new Object[]{this})).booleanValue();
        }
        try {
            p pVarA = n.a();
            if (pVarA == null || !(pVarA instanceof p)) {
                Result.constructor-impl(l.a);
                return false;
            }
            boolean zV = pVarA.v((String) null);
            d.e("isBadNetByAMDC = " + zV);
            return zV;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438787477")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-438787477", new Object[]{this})).booleanValue();
        }
        try {
            double dE = a.e();
            int iE = e.d.e(40, "real_bad_net_speed_value");
            d.e("isBadNetBySpeed: netSpeedValue = " + dE + " , configSpeedValue = " + iE);
            if (dE < iE) {
                return true;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        return false;
    }
}
