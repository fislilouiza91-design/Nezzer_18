package com.aliexpress.app.optimize.startup.tasks;

import android.app.Application;
import android.content.Context;
import com.alibaba.global.payment.cards.BindCardVerifyHelper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitNetWorkUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.tasks.InitPainterExtra;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import ef.a;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ke.e;
import ke.i;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/app/optimize/startup/tasks/InitPainterExtra;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "param", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitPainterExtra extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitPainterExtra";

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final ExecutorService a = Executors.newSingleThreadExecutor();

        public static void d(String str, HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-314099882")) {
                iSurgeon.surgeon$dispatch("-314099882", new Object[]{str, map});
            } else {
                i.u(str, map);
            }
        }

        public static void e(HashMap map, HashMap map2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1022293350")) {
                iSurgeon.surgeon$dispatch("-1022293350", new Object[]{"painter", "dns", map, map2});
            } else {
                hb0.b.a("painter", "dns", map, map2);
            }
        }

        public final void a(String str, HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1112574894")) {
                iSurgeon.surgeon$dispatch("1112574894", new Object[]{this, str, map});
            } else {
                this.a.execute(new b30.b(str, map));
            }
        }

        public final void b(final HashMap map, final HashMap map2) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "269937505")) {
                iSurgeon.surgeon$dispatch("269937505", new Object[]{this, "painter", "dns", map, map2});
            } else {
                this.a.execute(new Runnable() { // from class: ca0.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                InitPainterExtra.b.e((HashMap) map, (HashMap) map2);
                                break;
                            default:
                                BindCardVerifyHelper.a((BindCardVerifyHelper) map, map2);
                                break;
                        }
                    }
                });
            }
        }

        public final String c(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1776852889")) {
                return (String) iSurgeon.surgeon$dispatch("1776852889", new Object[]{this, context});
            }
            return context instanceof e ? ((e) context).getPage() : context.getClass().getSimpleName();
        }
    }

    public InitPainterExtra() {
        super(TAG);
        shouldRunImmediately(true);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050629144")) {
            iSurgeon.surgeon$dispatch("-2050629144", new Object[]{this, app, param});
        } else {
            g.n().F(new b());
            new InitNetWorkUtil().run(app, param);
        }
    }
}
