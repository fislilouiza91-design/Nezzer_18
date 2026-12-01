package v30;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.pojo.ActionBean;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // v30.a
    public final void a(@NotNull ActionBean actionBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657515404")) {
            iSurgeon.surgeon$dispatch("-1657515404", new Object[]{this, actionBean});
            return;
        }
        String string = new JSONObject(actionBean.params).getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ToastUtil.g(com.aidc.immortal.a.a, string, ToastUtil.ToastType.INFO);
    }
}
