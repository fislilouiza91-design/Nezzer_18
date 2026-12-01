package com.aliexpress.android.globalhouyiadapter.provider;

import com.alibaba.aliexpress.masonry.track.visibility.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.GlobalHouyiFragmentConfiguration;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.x;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/provider/VisibilityCallBack;", "Lcom/alibaba/aliexpress/masonry/track/visibility/a;", "<init>", "()V", "Lle/a;", "p0", "Lkotlin/l;", "onInVisible", "(Lle/a;)V", "lifecycleOwner", "onVisible", "Companion", "global-houyi-adapter_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class VisibilityCallBack extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "VisibilityCallBack";

    public void onInVisible(@Nullable le.a p0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493139135")) {
            iSurgeon.surgeon$dispatch("-493139135", new Object[]{this, p0});
        }
    }

    public void onVisible(@Nullable le.a lifecycleOwner) {
        String strParams;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1541028740")) {
            iSurgeon.surgeon$dispatch("-1541028740", new Object[]{this, lifecycleOwner});
            return;
        }
        AEBasicFragment aEBasicFragment = lifecycleOwner instanceof AEBasicFragment ? (AEBasicFragment) lifecycleOwner : null;
        LogUtil.i(TAG, i.l(aEBasicFragment, "onVisible, fragment: "), new Object[0]);
        if (aEBasicFragment == null) {
            return;
        }
        GlobalHouyiFragmentConfiguration globalHouyiFragmentConfiguration = (GlobalHouyiFragmentConfiguration) aEBasicFragment.getClass().getAnnotation(GlobalHouyiFragmentConfiguration.class);
        String fragmentName = (globalHouyiFragmentConfiguration == null || x.c(globalHouyiFragmentConfiguration.fragmentName())) ? aEBasicFragment.getFragmentName() : globalHouyiFragmentConfiguration.fragmentName();
        boolean zUseActivityParams = globalHouyiFragmentConfiguration != null ? globalHouyiFragmentConfiguration.useActivityParams() : false;
        String str = InitSecurityBridge.BLANK_STRING;
        if (globalHouyiFragmentConfiguration != null && (strParams = globalHouyiFragmentConfiguration.params()) != null) {
            str = strParams;
        }
        AEHouyiProcessor.s().W(aEBasicFragment, str, fragmentName, zUseActivityParams);
    }
}
