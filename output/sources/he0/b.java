package he0;

import android.view.View;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    void a(boolean z12);

    void b(@Nullable SelectedShippingInfo selectedShippingInfo, @Nullable JSONObject jSONObject, @Nullable AHETemplateItem aHETemplateItem);

    void c(@Nullable SelectedShippingInfo selectedShippingInfo, @Nullable JSONObject jSONObject);

    void d(@Nullable SelectedShippingInfo selectedShippingInfo);

    @Nullable
    View e();
}
