package com.alibaba.aliexpresshd.util.sensitivity;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class UserActionCollector {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f8841a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e<UserActionCollector> f8842b = f.b(new kv1.a<UserActionCollector>() { // from class: com.alibaba.aliexpresshd.util.sensitivity.UserActionCollector$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final UserActionCollector m191invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1895081377") ? (UserActionCollector) iSurgeon.surgeon$dispatch("1895081377", new Object[]{this}) : UserActionCollector.b.f8843a.a();
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UserActionCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1285932055") ? (UserActionCollector) iSurgeon.surgeon$dispatch("1285932055", new Object[]{this}) : (UserActionCollector) UserActionCollector.f8842b.getValue();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f8843a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final UserActionCollector f8844b = new UserActionCollector();

        @NotNull
        public final UserActionCollector a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1015835940") ? (UserActionCollector) iSurgeon.surgeon$dispatch("1015835940", new Object[]{this}) : f8844b;
        }
    }

    @NotNull
    public final HashMap<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227810224")) {
            return (HashMap) iSurgeon.surgeon$dispatch("227810224", new Object[]{this});
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("totalOpenPermissionSettingCount", String.valueOf(b()));
            return map;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return new HashMap<>();
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "906330077") ? ((Integer) iSurgeon.surgeon$dispatch("906330077", new Object[]{this})).intValue() : xf.b.b(0, "total_open_permission_setting_count");
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878489313")) {
            iSurgeon.surgeon$dispatch("1878489313", new Object[]{this});
            return;
        }
        int iB = b() + 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1892139109")) {
            iSurgeon2.surgeon$dispatch("1892139109", new Object[]{this, Integer.valueOf(iB)});
        } else {
            xf.b.g("total_open_permission_setting_count", iB);
        }
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712723783")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-712723783", new Object[]{this})).intValue();
        }
        if (b() < 5) {
            b();
        }
        return 0;
    }
}
