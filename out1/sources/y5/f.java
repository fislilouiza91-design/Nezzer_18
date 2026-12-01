package y5;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.view.AHERootNativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Map<String, List<Class<? extends AHEWidgetNode>>> f17101a;

    public f(@NonNull Map<String, List<Class<? extends AHEWidgetNode>>> map) {
        this.f17101a = map;
    }

    public final View a(View view, Class<?>[] clsArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622123764")) {
            return (View) iSurgeon.surgeon$dispatch("-1622123764", new Object[]{this, view, clsArr});
        }
        for (Class<?> cls : clsArr) {
            if (cls.isInstance(view)) {
                return view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View viewA = a(viewGroup.getChildAt(i10), clsArr);
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    public final List<z5.a> b(@NonNull AHEWidgetNode aHEWidgetNode, @NonNull String str) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709239942")) {
            return (List) iSurgeon.surgeon$dispatch("-1709239942", new Object[]{this, aHEWidgetNode, str});
        }
        ArrayList arrayList = new ArrayList();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "1011672176")) {
            List<Class<? extends AHEWidgetNode>> list = this.f17101a.get(str);
            if (!(aHEWidgetNode instanceof z5.a) || list == null) {
                zBooleanValue = false;
                break;
            }
            Iterator<Class<? extends AHEWidgetNode>> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    zBooleanValue = false;
                    break;
                }
            } while (!it.next().isInstance(aHEWidgetNode));
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1011672176", new Object[]{this, aHEWidgetNode, str})).booleanValue();
        }
        if (zBooleanValue) {
            if (aHEWidgetNode.isFlatten()) {
                u referenceNode = aHEWidgetNode.getReferenceNode();
                if (referenceNode != null) {
                    arrayList.add((z5.a) referenceNode);
                }
            } else {
                arrayList.add((z5.a) aHEWidgetNode);
            }
        }
        List<AHEWidgetNode> children = aHEWidgetNode.getChildren();
        if (children != null) {
            Iterator<AHEWidgetNode> it2 = children.iterator();
            while (it2.hasNext()) {
                arrayList.addAll(b(it2.next(), str));
            }
        }
        return arrayList;
    }

    @Nullable
    public final List c(@NonNull Object obj, @NonNull String str) {
        View viewA;
        AHEWidgetNode flattenWidgetNode;
        w5.c cVar = (w5.c) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056062505")) {
            return (List) iSurgeon.surgeon$dispatch("-1056062505", new Object[]{this, cVar, str});
        }
        View viewC = cVar.c();
        if (viewC != null && (viewA = a(viewC, new Class[]{AHERootView.class, AHERootNativeFrameLayout.class})) != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-984954340")) {
                flattenWidgetNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("-984954340", new Object[]{this, viewA});
            } else if (viewA instanceof AHERootView) {
                flattenWidgetNode = ((AHERootView) viewA).getFlattenWidgetNode();
            } else {
                Object tag = viewA.getTag(AHEWidgetNode.TAG_WIDGET_NODE);
                flattenWidgetNode = tag instanceof AHEWidgetNode ? (AHEWidgetNode) tag : null;
            }
            if (flattenWidgetNode != null) {
                return b(flattenWidgetNode, str);
            }
        }
        return null;
    }

    public final Collection<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1079675618") ? (Collection) iSurgeon.surgeon$dispatch("-1079675618", new Object[]{this}) : this.f17101a.keySet();
    }
}
