package com.aliexpress.module.shippingaddress.form.component.utils;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/component/utils/TextAlignmentStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "LEFT", "CENTER", "RIGHT", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public enum TextAlignmentStyle {
    LEFT,
    CENTER,
    RIGHT;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.module.shippingaddress.form.component.utils.TextAlignmentStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextAlignmentStyle a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1875382485")) {
                return (TextAlignmentStyle) iSurgeon.surgeon$dispatch("-1875382485", new Object[]{this, str});
            }
            if (str == null) {
                return TextAlignmentStyle.LEFT;
            }
            Locale locale = Locale.ROOT;
            i.e(locale, "Locale.ROOT");
            String lowerCase = str.toLowerCase(locale);
            i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1364013995) {
                if (iHashCode != 3317767) {
                    if (iHashCode == 108511772 && lowerCase.equals(Constants.Event.PARAM_DIRECTION_RIGHT)) {
                        return TextAlignmentStyle.RIGHT;
                    }
                } else if (lowerCase.equals(Constants.Event.PARAM_DIRECTION_LEFT)) {
                    return TextAlignmentStyle.LEFT;
                }
            } else if (lowerCase.equals("center")) {
                return TextAlignmentStyle.CENTER;
            }
            return TextAlignmentStyle.LEFT;
        }
    }
}
