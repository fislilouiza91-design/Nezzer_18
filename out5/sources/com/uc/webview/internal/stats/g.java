package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.stats.j1;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends j1 {
    public HashMap y1;

    public g(f fVar) {
        int i;
        try {
            String stringValue = GlobalSettings.getStringValue(247);
            if (!TextUtils.isEmpty(stringValue)) {
                long jLongValue = Long.valueOf(stringValue).longValue();
                com.uc.webview.base.timing.c cVar = (com.uc.webview.base.timing.c) com.uc.webview.base.timing.d.a(StartupTimingKeys.START);
                if (cVar != null) {
                    long j = cVar.a.a - jLongValue;
                    if (j > 0) {
                        this.u = j;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.b = fVar.c(StartupTimingKeys.IS_REUSED);
        this.c = fVar.c(StartupTimingKeys.IS_FIRST_USED);
        this.d = fVar.c(StartupTimingKeys.NEED_VERIFY);
        this.e = fVar.c(StartupTimingKeys.CHECK_LIB_VALIDITY_QUICK);
        this.f = fVar.c(StartupTimingKeys.INTEGRATION_TYPE);
        this.g = fVar.c(StartupTimingKeys.CAPABILITY_TYPE);
        this.h = fVar.c(StartupTimingKeys.DECIDE_RCI_REASON);
        this.i = fVar.c(StartupTimingKeys.INIT_FAILED_CODE);
        this.j = fVar.c(StartupTimingKeys.INIT_FAILED_MESSAGE);
        this.k = fVar.c(StartupTimingKeys.RE_EXTRACT_COUNT);
        this.l = fVar.c(StartupTimingKeys.UPDATE_FAILED_CODE);
        this.m = fVar.c(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE);
        this.n = fVar.c(StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED);
        this.o = fVar.c(StartupTimingKeys.USE_PRELOAD_CORE_DEX);
        this.p = fVar.c(StartupTimingKeys.USE_PRELOAD_CORE_SO);
        this.q = fVar.c(StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
        this.v = fVar.b(StartupTimingKeys.INITIALIZER);
        this.w = fVar.a(StartupTimingKeys.INITIALIZER);
        this.x = fVar.b(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
        this.y = fVar.a(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
        this.z = fVar.b(StartupTimingKeys.UPDATE_START);
        this.A = fVar.b(StartupTimingKeys.UPDATE_HEAD_VALIDITY);
        this.B = fVar.b(StartupTimingKeys.UPDATE_EXISTS);
        this.C = fVar.b(StartupTimingKeys.UPDATE_SUCCESS);
        this.D = fVar.b(StartupTimingKeys.EXTRACTOR_START);
        this.E = fVar.b(StartupTimingKeys.EXTRACTOR_EXISTS);
        this.F = fVar.b(StartupTimingKeys.EXTRACTOR_SUCCESS);
        this.G = fVar.b(StartupTimingKeys.CONTINUE_INIT_LIBS);
        this.H = fVar.b(StartupTimingKeys.LOAD_DEX);
        this.I = fVar.a(StartupTimingKeys.LOAD_DEX);
        this.J = fVar.b(StartupTimingKeys.LOAD_SO);
        this.K = fVar.a(StartupTimingKeys.LOAD_SO);
        this.G0 = fVar.b(StartupTimingKeys.WV_CMDLINE_SWITCH);
        this.H0 = fVar.a(StartupTimingKeys.WV_CMDLINE_SWITCH);
        this.L = fVar.b(StartupTimingKeys.INIT_NOTIFY_SUCCESS);
        this.M = fVar.a(StartupTimingKeys.INIT_NOTIFY_SUCCESS);
        this.I0 = fVar.b(StartupTimingKeys.WV_NATIVE_READY);
        this.J0 = fVar.a(StartupTimingKeys.WV_NATIVE_READY);
        this.K0 = fVar.b(StartupTimingKeys.WV_ENGINE_WAIT_ROVIDER);
        this.L0 = fVar.a(StartupTimingKeys.WV_ENGINE_WAIT_ROVIDER);
        this.N = fVar.b(StartupTimingKeys.INIT_FINISHED);
        this.O = fVar.b(StartupTimingKeys.INIT_CORE_FACTORY);
        this.P = fVar.a(StartupTimingKeys.INIT_CORE_FACTORY);
        this.Q = fVar.b(StartupTimingKeys.INIT_CORE_ENGINE);
        this.R = fVar.a(StartupTimingKeys.INIT_CORE_ENGINE);
        this.c0 = fVar.b(StartupTimingKeys.CONTROLLER_CREATE);
        this.d0 = fVar.a(StartupTimingKeys.CONTROLLER_CREATE);
        this.g0 = fVar.b(StartupTimingKeys.CONTROLLER_INIT_CORE_ENGINE);
        this.h0 = fVar.a(StartupTimingKeys.CONTROLLER_INIT_CORE_ENGINE);
        this.e0 = fVar.b(StartupTimingKeys.SETUP_INIT_CORE_ENGINE);
        this.f0 = fVar.a(StartupTimingKeys.SETUP_INIT_CORE_ENGINE);
        this.S = fVar.b(StartupTimingKeys.ADD_CRASH_HEADER);
        this.T = fVar.a(StartupTimingKeys.ADD_CRASH_HEADER);
        this.U = fVar.b(StartupTimingKeys.CHECK_COMPATIBLE);
        this.V = fVar.a(StartupTimingKeys.CHECK_COMPATIBLE);
        this.Y = fVar.b(StartupTimingKeys.CHECK_LIB_VALIDITY);
        this.Z = fVar.a(StartupTimingKeys.CHECK_LIB_VALIDITY);
        this.W = fVar.b(StartupTimingKeys.CONFIRM_RESULT);
        this.X = fVar.a(StartupTimingKeys.CONFIRM_RESULT);
        this.i0 = fVar.b(StartupTimingKeys.WV_ENGINE_STATIC);
        this.j0 = fVar.a(StartupTimingKeys.WV_ENGINE_STATIC);
        this.k0 = fVar.b(StartupTimingKeys.WV_ENGINE_INITIALIZE);
        this.l0 = fVar.a(StartupTimingKeys.WV_ENGINE_INITIALIZE);
        this.m0 = fVar.b(StartupTimingKeys.WV_ENGINE_INIT_CONTEXT);
        this.n0 = fVar.a(StartupTimingKeys.WV_ENGINE_INIT_CONTEXT);
        this.E0 = fVar.b(StartupTimingKeys.WV_ENGINE_THREADUTILS);
        this.F0 = fVar.a(StartupTimingKeys.WV_ENGINE_THREADUTILS);
        this.C0 = fVar.b(StartupTimingKeys.WV_ENGINE_APP_STATUS);
        this.D0 = fVar.a(StartupTimingKeys.WV_ENGINE_APP_STATUS);
        this.a0 = fVar.b(StartupTimingKeys.INIT_NATIVE_LIBRARIES);
        this.b0 = fVar.a(StartupTimingKeys.INIT_NATIVE_LIBRARIES);
        this.o0 = fVar.b(StartupTimingKeys.WV_ENGINE_INIT_CMPROVIDER);
        this.p0 = fVar.a(StartupTimingKeys.WV_ENGINE_INIT_CMPROVIDER);
        this.q0 = fVar.b(StartupTimingKeys.WV_ENGINE_PRE_INIT_CMPROVIDER);
        this.r0 = fVar.a(StartupTimingKeys.WV_ENGINE_PRE_INIT_CMPROVIDER);
        this.s0 = fVar.b(StartupTimingKeys.WV_ENGINE_INIT_LOADER);
        this.t0 = fVar.a(StartupTimingKeys.WV_ENGINE_INIT_LOADER);
        this.u0 = fVar.b(StartupTimingKeys.PRELOAD_CLASS);
        this.v0 = fVar.a(StartupTimingKeys.PRELOAD_CLASS);
        this.w0 = fVar.b(StartupTimingKeys.PRELOAD_CORE_CLASS);
        this.x0 = fVar.a(StartupTimingKeys.PRELOAD_CORE_CLASS);
        this.y0 = fVar.b(StartupTimingKeys.WEBVIEW_FACTORY_PROVIDER_INIT);
        this.z0 = fVar.a(StartupTimingKeys.WEBVIEW_FACTORY_PROVIDER_INIT);
        this.A0 = fVar.b(StartupTimingKeys.AW_LOAD_LIBRARY);
        this.B0 = fVar.a(StartupTimingKeys.AW_LOAD_LIBRARY);
        this.O0 = fVar.b(StartupTimingKeys.FIRST_EXPORT_WEBVIEW);
        this.P0 = fVar.a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW);
        this.Q0 = fVar.b(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
        this.R0 = fVar.a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT);
        this.S0 = fVar.b(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
        this.T0 = fVar.a(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
        this.U0 = fVar.b(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
        this.V0 = fVar.a(StartupTimingKeys.FIRST_AOSP_WEBVIEW);
        this.r1 = fVar.b(StartupTimingKeys.POST_INITIALIZER);
        this.s1 = fVar.a(StartupTimingKeys.POST_INITIALIZER);
        this.t1 = fVar.b(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
        this.u1 = fVar.a(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
        this.v1 = fVar.b(StartupTimingKeys.POST_UPDATE_START);
        this.w1 = fVar.b(StartupTimingKeys.POST_UPDATE_SUCCESS);
        this.W0 = fVar.b(StartupTimingKeys.FLUSH_UNFINISHED_TASKS);
        this.X0 = fVar.a(StartupTimingKeys.FLUSH_UNFINISHED_TASKS);
        this.Y0 = fVar.b(StartupTimingKeys.START_CHROMIUM_LOCKED);
        this.Z0 = fVar.a(StartupTimingKeys.START_CHROMIUM_LOCKED);
        this.a1 = fVar.b(StartupTimingKeys.SYNC_START_CHROMIUM_LOCKED);
        this.b1 = fVar.a(StartupTimingKeys.SYNC_START_CHROMIUM_LOCKED);
        this.c1 = fVar.b(StartupTimingKeys.CHROME_BROWSER_STARTUP);
        this.d1 = fVar.a(StartupTimingKeys.CHROME_BROWSER_STARTUP);
        this.p1 = fVar.b(StartupTimingKeys.SETUP_NATIVE_UI);
        this.q1 = fVar.a(StartupTimingKeys.SETUP_NATIVE_UI);
        this.e1 = fVar.b(StartupTimingKeys.CREATE_STARTUP_TASKS);
        this.f1 = fVar.b(StartupTimingKeys.PRE_CREATE_THREADS);
        this.g1 = fVar.a(StartupTimingKeys.PRE_CREATE_THREADS);
        this.h1 = fVar.b(StartupTimingKeys.CREATE_THREADS);
        this.i1 = fVar.a(StartupTimingKeys.CREATE_THREADS);
        this.j1 = fVar.b(StartupTimingKeys.POST_CREATE_THREADS);
        this.k1 = fVar.a(StartupTimingKeys.POST_CREATE_THREADS);
        this.l1 = fVar.b(StartupTimingKeys.PRE_MAIN_MESSAGE_LOOP_RUN);
        this.m1 = fVar.a(StartupTimingKeys.PRE_MAIN_MESSAGE_LOOP_RUN);
        this.n1 = fVar.b(StartupTimingKeys.CREATE_PROFILE);
        this.o1 = fVar.a(StartupTimingKeys.CREATE_PROFILE);
        int iB = -1;
        try {
            File fileA = PathUtils.a(EnvInfo.getContext());
            i = 0;
            try {
                iB = (((int) com.uc.webview.base.io.h.b(fileA)) / 1024) / 1024;
                File[] fileArrListFiles = fileA.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file != null && file.isDirectory()) {
                            i++;
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            i = -1;
        }
        this.r = iB;
        this.s = i;
    }
}
