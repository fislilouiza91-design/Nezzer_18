package cf0;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.navigation.service.pojo.WeexUrlConvertRule;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class c extends cf0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f6690a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a(@NotNull DMComponent dMComponent) {
            Object objM197constructorimpl;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-528131350")) {
                return (String) iSurgeon.surgeon$dispatch("-528131350", new Object[]{this, dMComponent});
            }
            String type = dMComponent.getType();
            i.e(type, "data.type");
            if (w.C(type, WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, 0, false, 6) == -1) {
                String type2 = dMComponent.getType();
                i.e(type2, "data.type");
                return type2;
            }
            try {
                String type3 = dMComponent.getType();
                i.e(type3, "data.type");
                String type4 = dMComponent.getType();
                i.e(type4, "data.type");
                String strSubstring = type3.substring(0, w.C(type4, WeexUrlConvertRule.KEY_QUERY_PATH_VALUE, 0, false, 6));
                i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                objM197constructorimpl = Result.m197constructorimpl(strSubstring);
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
            if (Result.m203isFailureimpl(objM197constructorimpl)) {
                objM197constructorimpl = "";
            }
            return (String) objM197constructorimpl;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(@NotNull DMComponent dMComponent) {
        String containerType = dMComponent.getContainerType();
        i.e(containerType, "data.containerType");
        super(dMComponent, containerType, f6690a.a(dMComponent));
    }

    @Override // lt.d, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    @NotNull
    public final String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86541828")) {
            return (String) iSurgeon.surgeon$dispatch("-86541828", new Object[]{this});
        }
        String key = getData().getKey();
        return key != null ? key : "";
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a, wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858141324")) {
            return (String) iSurgeon.surgeon$dispatch("-1858141324", new Object[]{this});
        }
        return getFloorType() + ':' + getFloorName();
    }

    public final void setDataRoot(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792358334")) {
            iSurgeon.surgeon$dispatch("-792358334", new Object[]{this, jSONObject});
        }
    }
}
