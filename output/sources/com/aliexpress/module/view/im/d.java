package com.aliexpress.module.view.im;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImChatSettingFragment f38889a;

    public d(ImChatSettingFragment imChatSettingFragment) {
        this.f38889a = imChatSettingFragment;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404622894")) {
            iSurgeon.surgeon$dispatch("-404622894", new Object[]{this, str});
            return;
        }
        ImChatSettingFragment imChatSettingFragment = this.f38889a;
        imChatSettingFragment.f38746e.setTag(Boolean.FALSE);
        boolean zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str);
        imChatSettingFragment.f38746e.setChecked(true ^ zEqualsIgnoreCase);
        imChatSettingFragment.f38746e.setTag(Boolean.TRUE);
        SharedPreferencesUtil.addBooleanSharedPreference("mute_message_" + imChatSettingFragment.f38747f, zEqualsIgnoreCase);
    }
}
