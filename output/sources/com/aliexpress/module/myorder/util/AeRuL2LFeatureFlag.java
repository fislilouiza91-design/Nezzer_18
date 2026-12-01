package com.aliexpress.module.myorder.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/myorder/util/AeRuL2LFeatureFlag;", "Ljava/io/Serializable;", "()V", "CONFIG_KEY_L2L_TRACKING", "", "CONFIG_NAMESPACE", "isEnabled", "", "isNotEnabled", "module-myorder_release"}, k = 1, mv = {1, 4, 1})
public final class AeRuL2LFeatureFlag implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String CONFIG_KEY_L2L_TRACKING = "is_allowed_using_trackingURL";
    private static final String CONFIG_NAMESPACE = "ae_android_ru_l2l_order_tracking";

    @NotNull
    public static final AeRuL2LFeatureFlag INSTANCE = new AeRuL2LFeatureFlag();

    private AeRuL2LFeatureFlag() {
    }

    public final boolean isEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-833329597")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-833329597", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig(CONFIG_NAMESPACE, CONFIG_KEY_L2L_TRACKING, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return !TextUtils.isEmpty(config) && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(config);
    }

    public final boolean isNotEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "825264704") ? ((Boolean) iSurgeon.surgeon$dispatch("825264704", new Object[]{this})).booleanValue() : true ^ isEnabled();
    }
}
