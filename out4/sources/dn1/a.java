package dn1;

import android.text.TextUtils;
import android.view.ViewGroup;
import cn1.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.mtop.pojo.CMDFloatData;
import en1.b;
import en1.c;
import en1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends k.a<k.b<?>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    @Override // cn1.k.a
    public final k.b<?> c(ViewGroup viewGroup, String str) {
        byte b = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-290683730")) {
            return (k.b) iSurgeon.surgeon$dispatch("-290683730", new Object[]{this, viewGroup, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1335224239:
                if (!str.equals(CMDFloatData.FLOAT_TYPE_DETAIL)) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1299166187:
                if (!str.equals(CMDFloatData.FLOAT_TYPE_VACATION_NOTICE)) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1161340261:
                if (!str.equals(CMDFloatData.FLOAT_TYPE_OFFLINE_NOTICE)) {
                    b = -1;
                }
                break;
            case 1012657931:
                if (!str.equals(CMDFloatData.FLOAT_TYPE_ONLINE_NOTICE)) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return new en1.a(viewGroup);
            case 1:
                return new d(viewGroup);
            case 2:
                return new b(viewGroup);
            case 3:
                return new c(viewGroup);
            default:
                return null;
        }
    }
}
