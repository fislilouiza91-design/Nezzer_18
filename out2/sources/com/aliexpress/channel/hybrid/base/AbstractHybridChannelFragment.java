package com.aliexpress.channel.hybrid.base;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.base.BaseChannelFragment;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import uj0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/channel/hybrid/base/AbstractHybridChannelFragment;", "Lcom/aliexpress/module/base/BaseChannelFragment;", "<init>", "()V", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public abstract class AbstractHybridChannelFragment extends BaseChannelFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final JSONObject U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082889915")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2082889915", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final Map<String, String> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220285944")) {
            return (Map) iSurgeon.surgeon$dispatch("1220285944", new Object[]{this});
        }
        return null;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178583447")) {
            iSurgeon.surgeon$dispatch("178583447", new Object[]{this});
        }
    }

    @Nullable
    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097169989")) {
            return (a) iSurgeon.surgeon$dispatch("-2097169989", new Object[]{this});
        }
        return null;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
