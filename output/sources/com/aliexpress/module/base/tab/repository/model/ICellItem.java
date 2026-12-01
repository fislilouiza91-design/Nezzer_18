package com.aliexpress.module.base.tab.repository.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.constants.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/ICellItem;", "", "", "getRenderType", "()Ljava/lang/String;", "getRenderData", "()Ljava/lang/Object;", "data", "Lkotlin/l;", "setRenderData", "(Ljava/lang/Object;)V", "", "getRealPos", "()I", Constants.PARAM_POS, "setRealPos", "(I)V", "", "isFullSpan", "()Z", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public interface ICellItem {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public static final class DefaultImpls {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean isFullSpan(@NotNull ICellItem iCellItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "863591147")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("863591147", new Object[]{iCellItem})).booleanValue();
            }
            return false;
        }
    }

    int getRealPos();

    @Nullable
    Object getRenderData();

    @NotNull
    String getRenderType();

    boolean isFullSpan();

    void setRealPos(int pos);

    void setRenderData(@Nullable Object data);
}
