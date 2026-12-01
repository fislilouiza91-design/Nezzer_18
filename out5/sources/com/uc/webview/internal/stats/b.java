package com.uc.webview.internal.stats;

import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements e {
    @Override // com.uc.webview.internal.stats.e
    public final void a(f fVar) {
        g gVarA = fVar.a();
        if (gVarA == null) {
            Log.w("u4perf", "no startup stats");
            return;
        }
        int i = Log.c;
        if (com.uc.webview.base.klog.c.a) {
            StringBuilder sb = new StringBuilder("sdk_init=");
            sb.append(gVarA.N - gVarA.v);
            sb.append(", all_init=");
            sb.append(gVarA.b1 - gVarA.v);
            sb.append(", first_create_webview=");
            sb.append(gVarA.P0 - gVarA.O0);
            sb.append(", setup_native_ui=");
            sb.append(gVarA.q1 - gVarA.p1);
            sb.append(", sync_start_chromium_locked=");
            sb.append(gVarA.b1 - gVarA.a1);
            sb.append(", flush_unfinished_tasks=");
            sb.append(gVarA.X0 - gVarA.W0);
            sb.append(", create_startup_tasks=");
            sb.append(gVarA.e1);
            sb.append(", pre_create_threads=");
            sb.append(gVarA.g1 - gVarA.f1);
            sb.append(", create_threads=");
            sb.append(gVarA.i1 - gVarA.h1);
            sb.append(", post_create_threads=");
            sb.append(gVarA.k1 - gVarA.j1);
            sb.append(", pre_main_message_loop_run=");
            sb.append(gVarA.m1 - gVarA.l1);
            sb.append(", create_profile=");
            sb.append(gVarA.o1 - gVarA.n1);
            sb.append(", create_core_info=");
            sb.append(gVarA.y - gVarA.x);
            sb.append(", start_init_core=");
            sb.append(gVarA.G - gVarA.v);
            sb.append(", load_dex=");
            sb.append(gVarA.I - gVarA.H);
            sb.append(", load_so=");
            sb.append(gVarA.b0 - gVarA.a0);
            sb.append(", init_native=");
            sb.append(gVarA.K - gVarA.J);
            sb.append(", init_core_engine=");
            sb.append(gVarA.R - gVarA.Q);
            sb.append(", create_runing_core_info_s=");
            sb.append(gVarA.x - gVarA.v);
            sb.append(", create_runing_core_info_dur=");
            sb.append(gVarA.y - gVarA.x);
            sb.append(", continue_init_libs=");
            sb.append(gVarA.G - gVarA.v);
            sb.append(", load_dex_s=");
            sb.append(gVarA.H - gVarA.v);
            sb.append(", load_dex_dur=");
            sb.append(gVarA.I - gVarA.H);
            sb.append(", init_core_engine_s=");
            sb.append(gVarA.Q - gVarA.v);
            sb.append(", setup_start_init_core_s=");
            sb.append(gVarA.e0 - gVarA.v);
            sb.append(", setup_start_init_core_s_dur=");
            sb.append(gVarA.f0 - gVarA.v);
            sb.append(", sc_start_init_core_s=");
            sb.append(gVarA.g0 - gVarA.v);
            sb.append(", wv_engine_init_context_s=");
            sb.append(gVarA.m0 - gVarA.v);
            sb.append(", wv_engine_init_context_dur=");
            sb.append(gVarA.n0 - gVarA.m0);
            sb.append(", thread_utils_s =");
            sb.append(gVarA.E0 - gVarA.v);
            sb.append(", thread_utils_dur=");
            sb.append(gVarA.F0 - gVarA.E0);
            sb.append(", app_status_s =");
            sb.append(gVarA.C0 - gVarA.v);
            sb.append(", app_status_dur=");
            sb.append(gVarA.D0 - gVarA.C0);
            sb.append(", init_native_library_s=");
            sb.append(gVarA.a0 - gVarA.v);
            sb.append(", load_so_s =");
            sb.append(gVarA.J - gVarA.v);
            sb.append(", load_so_dur=");
            sb.append(gVarA.K - gVarA.J);
            sb.append(", init_native_library_dur=");
            sb.append(gVarA.b0 - gVarA.a0);
            sb.append(", wv_engine_init_provider_s=");
            sb.append(gVarA.o0 - gVarA.v);
            sb.append(", wv_engine_init_provider_dur=");
            sb.append(gVarA.p0 - gVarA.o0);
            sb.append(", pre_wv_engine_init_provider_s=");
            sb.append(gVarA.q0 - gVarA.v);
            sb.append(", pre_wv_engine_init_provider_dur=");
            sb.append(gVarA.r0 - gVarA.q0);
            sb.append(", wv_engine_init_lloader_s=");
            sb.append(gVarA.s0 - gVarA.v);
            sb.append(", wv_engine_init_lloader_dur=");
            sb.append(gVarA.t0 - gVarA.s0);
            sb.append(", webview_factory_provider_init_s=");
            sb.append(gVarA.y0 - gVarA.v);
            sb.append(", webview_factory_provider_init_dur=");
            sb.append(gVarA.z0 - gVarA.y0);
            sb.append(", aw_load_library_s=");
            sb.append(gVarA.A0 - gVarA.v);
            sb.append(", aw_load_library_dur=");
            sb.append(gVarA.B0 - gVarA.A0);
            sb.append(", sc_start_init_core_dur=");
            sb.append(gVarA.h0 - gVarA.g0);
            sb.append(", init_core_engine_dur=");
            sb.append(gVarA.R - gVarA.Q);
            sb.append(", preload_class_s=");
            sb.append(gVarA.w0 - gVarA.v);
            sb.append(", preload_class_dur=");
            sb.append(gVarA.x0 - gVarA.w0);
            sb.append(", preload_core_class_dur=");
            sb.append(gVarA.v0 - gVarA.u0);
            if (gVarA.F > 0) {
                sb.append(", extract=");
                sb.append(gVarA.F - gVarA.D);
            }
            if (gVarA.C > 0) {
                sb.append(", download=");
                sb.append(gVarA.C - gVarA.z);
            }
            if (gVarA.u > 0) {
                sb.append(", start_to_init=");
                sb.append(gVarA.u);
            }
            Log.rInfo("u4perf.startup_stats", sb.toString());
            Log.rInfo("u4perf.startup_stats", "statFields: {null\n}");
        }
        gVarA.a();
    }
}
