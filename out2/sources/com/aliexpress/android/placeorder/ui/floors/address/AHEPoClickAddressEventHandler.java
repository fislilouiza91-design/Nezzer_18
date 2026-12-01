package com.aliexpress.android.placeorder.ui.floors.address;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.address.AddressTipBarVO;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import g80.a;
import h80.b;
import kotlin.Metadata;
import kotlin.collections.o;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/address/AHEPoClickAddressEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPoClickAddressEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_ADDRESS = 1126611867746920277L;

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        MailingAddressView mailingAddressViewA1;
        AddressTipBarVO addressTipBarVO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890132471")) {
            iSurgeon.surgeon$dispatch("1890132471", new Object[]{this, event, args, runtimeContext});
            return;
        }
        r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
        a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
        i iVarA = aVar != null ? aVar.a() : null;
        b bVar = iVarA instanceof b ? (b) iVarA : null;
        if (bVar == null) {
            return;
        }
        Object objP = args != null ? o.p(0, args) : null;
        String str = objP instanceof String ? (String) objP : null;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1311594016) {
                if (!str.equals("tipView") || (mailingAddressViewA1 = bVar.a1()) == null || (addressTipBarVO = mailingAddressViewA1.tip) == null) {
                    return;
                }
                bVar.f1(addressTipBarVO);
                return;
            }
            if (iHashCode == -756063912) {
                if (str.equals("addAddressView")) {
                    bVar.e1();
                }
            } else if (iHashCode == -8376322 && str.equals("mainView")) {
                bVar.g1();
            }
        }
    }
}
