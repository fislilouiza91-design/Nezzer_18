package com.aliexpress.module.shippingaddress.form.component.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/GroupPositionStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "TOP", "MIDDLE", "BOTTOM", "SINGLE", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public enum GroupPositionStyle {
    TOP,
    MIDDLE,
    BOTTOM,
    SINGLE;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.form.component.utils.GroupPositionStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final GroupPositionStyle a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-690675377")) {
                return (GroupPositionStyle) iSurgeon.surgeon$dispatch("-690675377", new Object[]{this, str});
            }
            if (str == null) {
                return GroupPositionStyle.MIDDLE;
            }
            String lowerCase = str.toLowerCase();
            i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            switch (lowerCase.hashCode()) {
                case -1383228885:
                    if (lowerCase.equals(ProtocolConst.VAL_CORNER_TYPE_BOTTOM)) {
                        return GroupPositionStyle.BOTTOM;
                    }
                    break;
                case -1074341483:
                    if (lowerCase.equals("middle")) {
                        return GroupPositionStyle.MIDDLE;
                    }
                    break;
                case -902265784:
                    if (lowerCase.equals("single")) {
                        return GroupPositionStyle.SINGLE;
                    }
                    break;
                case 115029:
                    if (lowerCase.equals(ProtocolConst.VAL_CORNER_TYPE_TOP)) {
                        return GroupPositionStyle.TOP;
                    }
                    break;
            }
            return GroupPositionStyle.MIDDLE;
        }
    }
}
