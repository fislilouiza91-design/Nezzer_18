package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitGdmRefreshToken;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "param", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitGdmRefreshToken extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "initRefreshToken";

    @SourceDebugExtension({"SMAP\nInitGdmRefreshToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitGdmRefreshToken.kt\ncom/aliexpress/app/init/tasks/InitGdmRefreshToken$onExcute$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
    public static final class b implements zl.g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;

        public b(Application application) {
            this.a = application;
        }

        @Override // zl.g
        public final void a(RefreshTokenInfo refreshTokenInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-686293985")) {
                iSurgeon.surgeon$dispatch("-686293985", new Object[]{this, refreshTokenInfo});
            } else {
                GdmNetConfig.p(this.a, refreshTokenInfo.accessToken, refreshTokenInfo.memberSeq, refreshTokenInfo.aliId);
            }
        }

        @Override // zl.g
        public final void b(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-930981126")) {
                iSurgeon.surgeon$dispatch("-930981126", new Object[]{this, Integer.valueOf(i), str});
            }
        }
    }

    public static final class c implements rc.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-362259742")) {
                iSurgeon.surgeon$dispatch("-362259742", new Object[]{this, ManifestProperty.FetchType.NETWORK, "resultError", str, str2, str3});
            } else {
                AppMonitor.Alarm.commitFail(ManifestProperty.FetchType.NETWORK, "resultError", str, str2, str3);
            }
        }

        public final void b(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1139950519")) {
                iSurgeon.surgeon$dispatch("1139950519", new Object[]{this, ManifestProperty.FetchType.NETWORK, "resultError", str});
            } else {
                AppMonitor.Alarm.commitSuccess(ManifestProperty.FetchType.NETWORK, "resultError", str);
            }
        }

        public final void c(rc.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1419418399")) {
                iSurgeon.surgeon$dispatch("1419418399", new Object[]{this, dVar});
            } else {
                hb0.b.a.a(dVar);
            }
        }
    }

    public InitGdmRefreshToken() {
        super(TAG);
        shouldRunImmediately(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onExcute$lambda$0(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "824166723") ? ((Boolean) iSurgeon.surgeon$dispatch("824166723", new Object[]{application})).booleanValue() : j61.a.b().o(new b(application));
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
    public void onExcute(@Nullable final Application app, @Nullable HashMap<String, Object> param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312492775")) {
            iSurgeon.surgeon$dispatch("1312492775", new Object[]{this, app, param});
            return;
        }
        ic.a.c().j(new ic.a.a() { // from class: com.aliexpress.app.init.tasks.c
            public final boolean a() {
                return InitGdmRefreshToken.onExcute$lambda$0(app);
            }
        });
        ic.a aVarC = ic.a.c();
        AEApp aEApp = app instanceof AEApp ? (AEApp) app : null;
        aVarC.h(aEApp != null ? aEApp.getRequestIntercept() : null);
        ic.a.c().k(new c());
    }
}
