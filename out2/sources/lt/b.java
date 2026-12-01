package lt;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final AHETemplateItem a(@NotNull DynamicTemplate dynamicTemplate) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097539543")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-2097539543", new Object[]{this, dynamicTemplate});
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = f.a(dynamicTemplate);
        String str = dynamicTemplate.version;
        long jLongValue = -1;
        if (str != null && (lI = s.i(str)) != null) {
            jLongValue = lI.longValue();
        }
        aHETemplateItem.version = jLongValue;
        aHETemplateItem.templateUrl = dynamicTemplate.url;
        return aHETemplateItem;
    }
}
