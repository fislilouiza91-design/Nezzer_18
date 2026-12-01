package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.utils.NetWorkUtil;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitNetWorkUtil;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", "", "", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Landroid/os/Handler;", "mHandler$delegate", "Lkotlin/e;", "getMHandler", "()Landroid/os/Handler;", "mHandler", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitNetWorkUtil extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "NetWorkUtil";

    /* JADX INFO: renamed from: mHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.e mHandler;

    public static final class b implements NetWorkUtil.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a<T> implements d61.f.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<T> f25137a = new a<>();

            @Override // d61.f.a
            public final Object run(d61.f.b bVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1658189604")) {
                    return (Void) iSurgeon.surgeon$dispatch("1658189604", new Object[]{this, bVar});
                }
                com.alibaba.aliexpress.painter.cache.dns.a.g().i();
                return null;
            }
        }

        @Override // com.aliexpress.service.utils.NetWorkUtil.f
        public final void a(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1956162766")) {
                iSurgeon.surgeon$dispatch("1956162766", new Object[]{this, connectType, mobileNetworkType});
            } else {
                com.alibaba.aliexpress.painter.cache.dns.a.g().a();
                d61.e.b().b(a.f25137a);
            }
        }
    }

    public InitNetWorkUtil() {
        super("NetWorkUtil");
        this.mHandler = kotlin.f.b(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mHandler_delegate$lambda$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "477753104") ? (Handler) iSurgeon.surgeon$dispatch("477753104", new Object[0]) : new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$1(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-163030466")) {
            iSurgeon.surgeon$dispatch("-163030466", new Object[]{application});
        } else {
            NetWorkUtil.i(application);
        }
    }

    @NotNull
    public final Handler getMHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "23475125") ? (Handler) iSurgeon.surgeon$dispatch("23475125", new Object[]{this}) : (Handler) this.mHandler.getValue();
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-323177499")) {
            iSurgeon.surgeon$dispatch("-323177499", new Object[]{this, app, params});
        } else {
            NetWorkUtil.b(new b());
            getMHandler().postDelayed(new ba0.b(app, i12), 6000L);
        }
    }
}
