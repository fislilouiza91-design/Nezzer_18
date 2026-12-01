package com.aliexpress.module.placeorder.biz.ui.one_click;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.engine.data.CheckoutData;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData;", "Ljava/io/Serializable;", "<init>", "()V", "ExtraInfo", "a", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OneClickCheckoutData implements Serializable {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData$ExtraInfo;", "Lcom/aliexpress/module/placeorder/engine/data/CheckoutData$ExtraInfo;", "<init>", "()V", "Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData$a;", "oneClickPayData", "Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData$a;", "getOneClickPayData", "()Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData$a;", "setOneClickPayData", "(Lcom/aliexpress/module/placeorder/biz/ui/one_click/OneClickCheckoutData$a;)V", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class ExtraInfo extends CheckoutData.ExtraInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private a oneClickPayData;

        @Nullable
        public final a getOneClickPayData() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-546272830") ? (a) iSurgeon.surgeon$dispatch("-546272830", new Object[]{this}) : this.oneClickPayData;
        }

        public final void setOneClickPayData(@Nullable a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2034507680")) {
                iSurgeon.surgeon$dispatch("-2034507680", new Object[]{this, aVar});
            } else {
                this.oneClickPayData = aVar;
            }
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1366601947")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1366601947", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Nullable
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "562367093")) {
                return (String) iSurgeon.surgeon$dispatch("562367093", new Object[]{this});
            }
            return null;
        }
    }
}
