package g30;

import aj1.j;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.info.prevent.pojo.PreventPop;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a b = new a();
    public static final HashMap<String, PreventPop> a = new HashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959056851")) {
            iSurgeon.surgeon$dispatch("-1959056851", new Object[]{this, "com.alibaba.aliexpresshd.home.ui.MainActivity.HomeFragment", "poplayer", "splashHomeFloorAnim"});
        } else {
            a.put("com.alibaba.aliexpresshd.home.ui.MainActivity.HomeFragment", new PreventPop("com.alibaba.aliexpresshd.home.ui.MainActivity.HomeFragment", "poplayer", "splashHomeFloorAnim"));
        }
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062971190")) {
            iSurgeon.surgeon$dispatch("1062971190", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            a.remove(str);
        }
    }

    public final boolean c(@NotNull BaseConfigItem baseConfigItem, @NotNull Event event) {
        String[] strArr;
        String uri;
        String source;
        String type;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161089955")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1161089955", new Object[]{this, event, baseConfigItem})).booleanValue();
        }
        i.g(event, "event");
        HashMap<String, PreventPop> map = a;
        if (!map.isEmpty() && (strArr = baseConfigItem.uris) != null) {
            for (String str : strArr) {
                if (i.a(event.curPage, str) && map.containsKey(str)) {
                    PreventPop preventPop = map.get(str);
                    String type2 = preventPop != null ? preventPop.getType() : null;
                    BaseConfigItem.GlobalExtension globalExtension = baseConfigItem.globalExtension;
                    if (i.a(type2, globalExtension != null ? globalExtension.interactionType : null)) {
                        PreventPop preventPop2 = map.get(str);
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1726666409")) {
                            iSurgeon2.surgeon$dispatch("-1726666409", new Object[]{this, preventPop2});
                        } else {
                            HashMap mapB = k.b("popTrackTag", "true");
                            String str2 = InitSecurityBridge.BLANK_STRING;
                            if (preventPop2 == null || (uri = preventPop2.getUri()) == null) {
                                uri = InitSecurityBridge.BLANK_STRING;
                            }
                            mapB.put("uri", uri);
                            if (preventPop2 == null || (source = preventPop2.getSource()) == null) {
                                source = InitSecurityBridge.BLANK_STRING;
                            }
                            mapB.put("source", source);
                            if (preventPop2 != null && (type = preventPop2.getType()) != null) {
                                str2 = type;
                            }
                            mapB.put("type", str2);
                            mapB.put("reason", "prevent_pop_rule_matched");
                            j.e("Prevent_Pop_Show", mapB);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
