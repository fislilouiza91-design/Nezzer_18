package kz0;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.pojo.ShareParamsExternal;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(Activity activity, ShareParamsExternal shareParamsExternal, IShareCallback iShareCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1160795323")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1160795323", new Object[]{activity, shareParamsExternal, iShareCallback})).booleanValue();
        }
        if (activity != null && shareParamsExternal != null) {
            return false;
        }
        if (iShareCallback != null) {
            iShareCallback.onShareFailed(null, null, "-1", null);
        }
        return true;
    }

    public static boolean b(Activity activity, ShareMessage shareMessage, IShareCallback iShareCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "513135807")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("513135807", new Object[]{activity, shareMessage, iShareCallback})).booleanValue();
        }
        if (activity != null && shareMessage != null && shareMessage.isParamsValid()) {
            return false;
        }
        if (iShareCallback != null) {
            iShareCallback.onShareFailed(null, shareMessage, "-1", null);
        }
        return true;
    }

    public static boolean c(Activity activity, ShareMessage shareMessage, List<IShareUnit> list, IShareCallback iShareCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490497232")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1490497232", new Object[]{activity, shareMessage, list, iShareCallback})).booleanValue();
        }
        if (activity != null && !com.google.android.gms.maps.a.a(list) && shareMessage != null && shareMessage.isParamsValid()) {
            return false;
        }
        if (iShareCallback != null) {
            iShareCallback.onShareFailed(null, shareMessage, "-1", null);
        }
        return true;
    }
}
