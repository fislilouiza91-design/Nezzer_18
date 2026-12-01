package com.aliexpress.module.launcher.biz.util;

import android.app.Application;
import com.alibaba.aliexpresshd.push.p;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph0.e;
import rh0.b;
import sh0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class OPainterConfigManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f32193a = new Companion();

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(a aVar, String str, Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1263293918")) {
                iSurgeon.surgeon$dispatch("1263293918", new Object[]{aVar, str, map});
                return;
            }
            try {
                aVar.b(str, map);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }

        public static void b() {
            String strA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1430889509")) {
                iSurgeon.surgeon$dispatch("1430889509", new Object[0]);
                return;
            }
            ArrayList<a> arrayList = e.f65733a;
            if (arrayList == null) {
                return;
            }
            for (a aVar : arrayList) {
                if (aVar != null && (strA = aVar.a()) != null) {
                    aVar.b(strA, zg0.a.b(strA));
                    zg0.a.c(strA, new p(aVar, 4));
                }
            }
        }

        public final void c(@Nullable Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-661697200")) {
                iSurgeon.surgeon$dispatch("-661697200", new Object[]{this, application});
                return;
            }
            ArrayList<a> arrayList = e.f65733a;
            if (arrayList != null) {
                for (a aVar : arrayList) {
                    if (aVar != null) {
                        try {
                            aVar.c(application);
                            Result.m197constructorimpl(l.f58020a);
                        } catch (Throwable th2) {
                            Result.m197constructorimpl(g.a(th2));
                        }
                    }
                }
            }
            AeTaggedTask.INSTANCE.a().postDelayed(new tr0.g(), 5000L);
            b.f67446a.a(OPainterConfigManager$Companion$checkOrangeConfig$3.INSTANCE);
        }
    }
}
