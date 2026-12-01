package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "801456910") ? ((Boolean) iSurgeon.surgeon$dispatch("801456910", new Object[0])).booleanValue() : Boolean.parseBoolean(f0.a().b("im_auto_load_more_enabled", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "message_switch", "autoLoadMoreEnabled"));
    }

    @JvmStatic
    public static final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859680418") ? ((Boolean) iSurgeon.surgeon$dispatch("859680418", new Object[0])).booleanValue() : Boolean.parseBoolean(f0.a().b("im_burnable_time_enabled", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "message_switch", "burnableTimeEnabled"));
    }

    @JvmStatic
    public static final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1235951042") ? ((Boolean) iSurgeon.surgeon$dispatch("1235951042", new Object[0])).booleanValue() : Boolean.parseBoolean(f0.a().b("im_message_new_message_list_api", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "message_switch", "newMessageListApiEnabled"));
    }
}
