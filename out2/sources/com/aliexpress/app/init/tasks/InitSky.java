package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.orange.OrangeConfig;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJA\u0010\u0013\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062&\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u0001`\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitSky;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Lkotlin/l;", "registerOrangeListener", "Landroid/app/Application;", "app", "syncMemberSeqIfNeed", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "initFirebase", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "b", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitSky extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "Sky";

    @NotNull
    private static final String group = "ae_member";

    @NotNull
    private static final String needSyncMemberSeqId = "needSyncMemberSeqId";

    @NotNull
    private static final AtomicBoolean isSyncMemberSeqId = new AtomicBoolean(false);

    public static final class a implements gm.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Application a;

        public a(@NotNull Application application) {
            kotlin.jvm.internal.i.f(application, "context");
            this.a = application;
        }

        @Override // gm.b
        @Nullable
        public final String getValue(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1297882279")) {
                return (String) iSurgeon.surgeon$dispatch("-1297882279", new Object[]{this, str});
            }
            return str.equals("instagramRedirectUrl") ? "https://snsauth.aliexpress.com/ins-auth2-callback" : SecurityGuardManager.getInstance(this.a).getStaticDataStoreComp().getExtraData(str);
        }
    }

    public static final class c extends q61.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;

        public c(Application application) {
            this.a = application;
        }

        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "283469635") ? (Map) iSurgeon.surgeon$dispatch("283469635", new Object[]{this}) : tg0.e.q().r(this.a);
        }

        public final String b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1776469500")) {
                return (String) iSurgeon.surgeon$dispatch("1776469500", new Object[]{this, str});
            }
            String strN = tg0.e.q().n(com.aidc.immortal.a.a, str);
            return strN == null ? InitSecurityBridge.BLANK_STRING : strN;
        }

        public final int c(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1599268853") ? ((Integer) iSurgeon.surgeon$dispatch("-1599268853", new Object[]{this, str})).intValue() : ug0.h.a(this.a, str);
        }

        public final void d(SkyBaseTrackFragment skyBaseTrackFragment, int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1579070789")) {
                iSurgeon.surgeon$dispatch("-1579070789", new Object[]{this, skyBaseTrackFragment, Integer.valueOf(i), str, null});
                return;
            }
            Context context = skyBaseTrackFragment.getContext();
            if (context != null) {
                com.aliexpress.component.countrypicker.b bVar = new com.aliexpress.component.countrypicker.b();
                bVar.d(str);
                if (!TextUtils.isEmpty(null)) {
                    bVar.j(null);
                }
                bVar.k(com.aidc.immortal.a.a.getResources().getString(2131887373));
                bVar.h(false);
                bVar.c(false);
                Intent intentB = bVar.b(context);
                kotlin.jvm.internal.i.e(intentB, "intentBuilder(...)");
                skyBaseTrackFragment.startActivityForResult(intentB, i);
            }
        }

        public final boolean e(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "815267765")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("815267765", new Object[]{this, str})).booleanValue();
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return tg0.e.q().C(str);
        }

        public final CountryInfo f(int i, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-648744292")) {
                return (CountryInfo) iSurgeon.surgeon$dispatch("-648744292", new Object[]{this, Integer.valueOf(i), intent});
            }
            if (i != 1 || intent == null || intent.getExtras() == null) {
                return null;
            }
            String stringExtra = intent.getStringExtra("country_name");
            String stringExtra2 = intent.getStringExtra("country_code");
            if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2)) {
                return null;
            }
            kotlin.jvm.internal.i.c(stringExtra2);
            kotlin.jvm.internal.i.c(stringExtra);
            return new CountryInfo(stringExtra2, stringExtra, ug0.h.a(com.aidc.immortal.a.a, stringExtra2));
        }
    }

    public static final class d implements zl.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // zl.c
        public final void a(Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon, "1124777198");
            Integer numValueOf = Integer.valueOf(SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR);
            if (zSupport) {
                iSurgeon.surgeon$dispatch("1124777198", new Object[]{this, numValueOf, InitSecurityBridge.BLANK_STRING, serializable});
                return;
            }
            try {
                Properties properties = new Properties();
                properties.put("err_code", numValueOf);
                properties.put("err_msg", InitSecurityBridge.BLANK_STRING);
                ke.i.d("SYNC_MEMBER_SEQ_FAILED", properties);
            } catch (Throwable unused) {
            }
        }

        @Override // zl.c
        public final void b(UserInfo userInfo, Serializable serializable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1255161430")) {
                iSurgeon.surgeon$dispatch("1255161430", new Object[]{this, userInfo, serializable});
                return;
            }
            try {
                Properties properties = new Properties();
                properties.put("memberSeq", Long.valueOf(userInfo.memberSeq));
                ke.i.d("SYNC_MEMBER_SEQ_SUCCESS", properties);
            } catch (Throwable unused) {
            }
        }
    }

    public InitSky() {
        super(TAG);
        shouldRunImmediately(true);
    }

    private final void initFirebase(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527289142")) {
            iSurgeon.surgeon$dispatch("-1527289142", new Object[]{this, context});
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new com.alibaba.aliexpresshd.home.ui.x(context, 2), 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initFirebase$lambda$3(Context context) {
        LoginInfo loginInfoC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-272443722")) {
            iSurgeon.surgeon$dispatch("-272443722", new Object[]{context});
            return;
        }
        try {
            FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
            kotlin.jvm.internal.i.e(firebaseAnalytics, "getInstance(...)");
            if (j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null) {
                long j = loginInfoC.memberSeq;
                if (j != 0) {
                    com.alibaba.sky.util.c.b(firebaseAnalytics, String.valueOf(j));
                }
            }
            com.alibaba.sky.util.c.c(firebaseAnalytics);
        } catch (Throwable th) {
            com.aliexpress.service.utils.l.b(TAG, th.getMessage(), th, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onExcute$lambda$0(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1503480113") ? (String) iSurgeon.surgeon$dispatch("-1503480113", new Object[]{str, str2, str3}) : OrangeConfig.getInstance().getConfig(str, str2, str3);
    }

    private final void registerOrangeListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1015179088")) {
            iSurgeon.surgeon$dispatch("-1015179088", new Object[]{this});
        } else {
            OrangeConfig.getInstance().registerListener(new String[]{group}, new q(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerOrangeListener$lambda$1(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479504345")) {
            iSurgeon.surgeon$dispatch("1479504345", new Object[]{str, map});
        } else {
            ib0.a.c().u(needSyncMemberSeqId, "true".equalsIgnoreCase(OrangeConfig.getInstance().getConfig(group, needSyncMemberSeqId, "true")));
        }
    }

    private final void syncMemberSeqIfNeed(Application app) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1464409191")) {
            iSurgeon.surgeon$dispatch("1464409191", new Object[]{this, app});
        } else {
            if (isSyncMemberSeqId.getAndSet(true) || !com.aliexpress.service.utils.u.a(app)) {
                return;
            }
            registerOrangeListener();
            new Handler(Looper.getMainLooper()).postDelayed(new o(i), 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncMemberSeqIfNeed$lambda$2() {
        LoginInfo loginInfoC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885801607")) {
            iSurgeon.surgeon$dispatch("-1885801607", new Object[0]);
            return;
        }
        if (ib0.a.c().a(needSyncMemberSeqId, true) && j61.a.b().k() && (loginInfoC = j61.a.b().c()) != null) {
            if (loginInfoC.memberSeq == 0 || TextUtils.isEmpty(loginInfoC.adminSeq)) {
                j61.a.b().f(loginInfoC, new d());
            }
        }
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647134261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("647134261", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011086508")) {
            iSurgeon.surgeon$dispatch("-2011086508", new Object[]{this, app, params});
            return;
        }
        kotlin.jvm.internal.i.d(app, "null cannot be cast to non-null type android.content.Context");
        gm.c.b(new a(app));
        c cVar = new c(app);
        c0.g().p(cVar);
        c0.g().q(cVar);
        c0.g().t(new p());
        j61.a.h(app, new s90.k());
        syncMemberSeqIfNeed(app);
        initFirebase(app);
    }
}
