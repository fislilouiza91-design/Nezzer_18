package com.uc.webview.internal.stats;

import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends com.uc.webview.base.task.i {
    public final String f;
    public final e g;
    public boolean h = true;
    public f i = null;

    public h(String str, e eVar) {
        this.f = str;
        this.g = eVar;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        f fVar;
        if (this.h) {
            i iVar = new i(this.i);
            if (iVar.b == null) {
                Log.w("u4perf", "no start time");
                fVar = null;
            } else {
                iVar.a(StartupTimingKeys.IS_REUSED);
                iVar.a(StartupTimingKeys.IS_FIRST_USED);
                iVar.a(StartupTimingKeys.NEED_VERIFY);
                iVar.a(StartupTimingKeys.CHECK_LIB_VALIDITY_QUICK);
                iVar.a(StartupTimingKeys.INTEGRATION_TYPE);
                iVar.a(StartupTimingKeys.CAPABILITY_TYPE);
                iVar.a(StartupTimingKeys.DECIDE_RCI_REASON);
                iVar.a(StartupTimingKeys.INIT_FAILED_CODE);
                iVar.a(StartupTimingKeys.INIT_FAILED_MESSAGE);
                iVar.a(StartupTimingKeys.RE_EXTRACT_COUNT);
                iVar.a(StartupTimingKeys.UPDATE_FAILED_CODE);
                iVar.a(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE);
                iVar.a(StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED);
                iVar.a(StartupTimingKeys.USE_PRELOAD_CORE_DEX);
                iVar.a(StartupTimingKeys.USE_PRELOAD_CORE_SO);
                iVar.a(StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
                iVar.a(StartupTimingKeys.INITIALIZER, true);
                iVar.a(StartupTimingKeys.CREATE_RUNNING_CORE_INFO, true);
                iVar.a(StartupTimingKeys.UPDATE_START, false);
                iVar.a(StartupTimingKeys.UPDATE_HEAD_VALIDITY, false);
                iVar.a(StartupTimingKeys.UPDATE_EXISTS, false);
                iVar.a(StartupTimingKeys.UPDATE_SUCCESS, false);
                iVar.a(StartupTimingKeys.EXTRACTOR_START, false);
                iVar.a(StartupTimingKeys.EXTRACTOR_EXISTS, false);
                iVar.a(StartupTimingKeys.EXTRACTOR_SUCCESS, false);
                iVar.a(StartupTimingKeys.CONTINUE_INIT_LIBS, false);
                iVar.a(StartupTimingKeys.LOAD_DEX, true);
                iVar.a(StartupTimingKeys.INIT_FINISHED, false);
                iVar.a(StartupTimingKeys.INIT_CORE_FACTORY, true);
                iVar.a(StartupTimingKeys.LOAD_SO, true);
                iVar.a(StartupTimingKeys.INIT_CORE_ENGINE, true);
                iVar.a(StartupTimingKeys.FIRST_AOSP_WEBVIEW, true);
                iVar.a(StartupTimingKeys.CONTROLLER_CREATE, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_STATIC, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_INITIALIZE, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_INIT_CONTEXT, true);
                iVar.a(StartupTimingKeys.INIT_NATIVE_LIBRARIES, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_INIT_CMPROVIDER, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_PRE_INIT_CMPROVIDER, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_INIT_LOADER, true);
                iVar.a(StartupTimingKeys.CONTROLLER_INIT_CORE_ENGINE, true);
                iVar.a(StartupTimingKeys.SETUP_INIT_CORE_ENGINE, true);
                iVar.a(StartupTimingKeys.PRELOAD_CLASS, true);
                iVar.a(StartupTimingKeys.PRELOAD_CORE_CLASS, true);
                iVar.a(StartupTimingKeys.WEBVIEW_FACTORY_PROVIDER_INIT, true);
                iVar.a(StartupTimingKeys.AW_LOAD_LIBRARY, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_APP_STATUS, true);
                iVar.a(StartupTimingKeys.WV_ENGINE_THREADUTILS, true);
                iVar.a(StartupTimingKeys.ADD_CRASH_HEADER, true);
                iVar.a(StartupTimingKeys.CHECK_COMPATIBLE, true);
                iVar.a(StartupTimingKeys.CONFIRM_RESULT, true);
                iVar.a(StartupTimingKeys.CHECK_LIB_VALIDITY, true);
                iVar.a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW, true);
                iVar.a(StartupTimingKeys.FIRST_EXPORT_WEBVIEW_WAIT, true);
                iVar.a(StartupTimingKeys.FIRST_AOSP_WEBVIEW, true);
                iVar.a(StartupTimingKeys.FIRST_AOSP_WEBVIEW, true);
                iVar.a(StartupTimingKeys.FLUSH_UNFINISHED_TASKS, true);
                iVar.a(StartupTimingKeys.SYNC_START_CHROMIUM_LOCKED, true);
                iVar.a(StartupTimingKeys.CREATE_STARTUP_TASKS, true);
                iVar.a(StartupTimingKeys.PRE_CREATE_THREADS, true);
                iVar.a(StartupTimingKeys.CREATE_THREADS, true);
                iVar.a(StartupTimingKeys.POST_CREATE_THREADS, true);
                iVar.a(StartupTimingKeys.PRE_MAIN_MESSAGE_LOOP_RUN, true);
                iVar.a(StartupTimingKeys.CREATE_PROFILE, true);
                iVar.a(StartupTimingKeys.SETUP_NATIVE_UI, true);
                iVar.a(StartupTimingKeys.POST_INITIALIZER, true);
                iVar.a(StartupTimingKeys.POST_CONTINUE_INIT_LIBS, true);
                iVar.a(StartupTimingKeys.POST_UPDATE_START, false);
                iVar.a(StartupTimingKeys.POST_UPDATE_SUCCESS, false);
                g gVarA = iVar.a.a();
                iVar.a.a.put("s0", String.valueOf(gVarA.v));
                iVar.a.a.put("s1", String.valueOf(gVarA.w));
                iVar.a.a.put("s32", String.valueOf(gVarA.w));
                iVar.a.a.put("s36", String.valueOf(gVarA.a0));
                iVar.a.a.put("s35", String.valueOf(gVarA.b0));
                iVar.a.a.put("ws0", String.valueOf(gVarA.O0));
                iVar.a.a.put("ws1", String.valueOf(gVarA.P0));
                if (gVarA.F > 0) {
                    iVar.a.a.put("sp4", String.valueOf(1L));
                    iVar.a.a.put("s10", String.valueOf(gVarA.D));
                    iVar.a.a.put("s11", String.valueOf(gVarA.F));
                }
                fVar = iVar.a;
            }
        } else {
            fVar = this.i;
        }
        e eVar = this.g;
        if (eVar != null) {
            eVar.a(fVar);
        }
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return this.f;
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }
}
