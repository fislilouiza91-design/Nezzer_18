package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.facebook.login.widget.LoginButton;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitPainterListener;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "param", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitPainterListener extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "PainterListener";

    public static final class b implements ef.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final ExecutorService a = Executors.newSingleThreadExecutor();

        public static void d(HashMap map, HashMap map2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "952644716")) {
                iSurgeon.surgeon$dispatch("952644716", new Object[]{"painter", "dns", map, map2});
            } else {
                hb0.b.a("painter", "dns", map, map2);
            }
        }

        public static void e(String str, HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "281274052")) {
                iSurgeon.surgeon$dispatch("281274052", new Object[]{str, map});
            } else {
                ke.i.u(str, map);
            }
        }

        public final void a(final String str, final HashMap map) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "522332288")) {
                iSurgeon.surgeon$dispatch("522332288", new Object[]{this, str, map});
            } else {
                this.a.execute(new Runnable() { // from class: com.aliexpress.app.init.tasks.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.facebook.internal.o oVar;
                        Object obj = map;
                        Object obj2 = str;
                        switch (i) {
                            case 0:
                                InitPainterListener.b.e((String) obj2, (HashMap) obj);
                                break;
                            default:
                                LoginButton.a aVar = LoginButton.Companion;
                                LoginButton loginButton = (LoginButton) obj2;
                                kotlin.jvm.internal.i.f(loginButton, "this$0");
                                if (!dh1.a.b(loginButton) && (oVar = (com.facebook.internal.o) obj) != null) {
                                    try {
                                        if (oVar.c && loginButton.getVisibility() == 0) {
                                            loginButton.f(oVar.b);
                                            break;
                                        }
                                    } catch (Throwable th) {
                                        dh1.a.a(loginButton, th);
                                    }
                                }
                                break;
                        }
                    }
                });
            }
        }

        public final void b(HashMap map, HashMap map2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1680077489")) {
                iSurgeon.surgeon$dispatch("-1680077489", new Object[]{this, "painter", "dns", map, map2});
            } else {
                this.a.execute(new com.aliexpress.adc.prefetch.html.a(map, map2, 1));
            }
        }

        public final String c(Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "503730823")) {
                return (String) iSurgeon.surgeon$dispatch("503730823", new Object[]{this, context});
            }
            if (context instanceof ke.e) {
                try {
                    return ((ke.e) context).getPage();
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            return context.getClass().getSimpleName();
        }
    }

    public InitPainterListener() {
        super(TAG);
        shouldRunImmediately(true);
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> param) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115373526")) {
            iSurgeon.surgeon$dispatch("2115373526", new Object[]{this, app, param});
        } else {
            te.g.n().F(new b());
        }
    }
}
