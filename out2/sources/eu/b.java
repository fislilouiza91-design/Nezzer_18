package eu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.types.scene.FilterItemSubScene;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public static final Object b;

    static {
        CartScene.Default r5 = CartScene.Default.INSTANCE;
        CartScene.ChoiceTab choiceTab = CartScene.ChoiceTab.INSTANCE;
        CartScene.FilterItem filterItem = CartScene.FilterItem.INSTANCE;
        CartScene.Search search = CartScene.Search.INSTANCE;
        Pair pair = new Pair(r5, new a(true, r.g(new CartScene[]{choiceTab, filterItem, search}), null));
        Pair pair2 = new Pair(filterItem, new a(true, r.g(new CartScene[]{r5, choiceTab, filterItem, search}), null));
        Pair pair3 = new Pair(choiceTab, new a(true, r.g(new CartScene[]{r5, filterItem, search}), null));
        CartScene.ChoicePdp choicePdp = CartScene.ChoicePdp.INSTANCE;
        EmptyList emptyList = EmptyList.INSTANCE;
        b = i0.i(new Pair[]{pair, pair2, pair3, new Pair(choicePdp, new a(false, emptyList, r5)), new Pair(CartScene.Island.INSTANCE, new a(false, emptyList, r5)), new Pair(CartScene.FusionBar.INSTANCE, new a(false, emptyList, r5)), new Pair(search, new a(false, r.g(new CartScene[]{r5, filterItem, choiceTab}), null))});
    }

    @NotNull
    public final CartScene a(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560219047")) {
            return (CartScene) iSurgeon.surgeon$dispatch("1560219047", new Object[]{this, cartScene});
        }
        i.f(cartScene, "of");
        return ((cartScene instanceof FilterItemSubScene) || cartScene == CartScene.FilterItem.INSTANCE) ? CartScene.FilterItem.INSTANCE : cartScene;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final CartScene b(@NotNull CartScene cartScene) {
        CartScene cartSceneA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652570217")) {
            return (CartScene) iSurgeon.surgeon$dispatch("-652570217", new Object[]{this, cartScene});
        }
        i.f(cartScene, "of");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "361403291")) {
            cartSceneA = (CartScene) iSurgeon2.surgeon$dispatch("361403291", new Object[]{this, cartScene});
        } else {
            a aVar = (a) b.get(cartScene);
            cartSceneA = aVar != null ? aVar.a() : null;
        }
        return cartSceneA == null ? cartScene : cartSceneA;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final List<CartScene> c(@NotNull CartScene cartScene) {
        List<CartScene> listB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505934278")) {
            return (List) iSurgeon.surgeon$dispatch("505934278", new Object[]{this, cartScene});
        }
        i.f(cartScene, "scene");
        a aVar = (a) b.get(cartScene);
        return (aVar == null || (listB = aVar.b()) == null) ? EmptyList.INSTANCE : listB;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    public final boolean d(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-499236396")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-499236396", new Object[]{this, cartScene})).booleanValue();
        }
        i.f(cartScene, "scene");
        a aVar = (a) b.get(cartScene);
        if (aVar != null) {
            return aVar.c();
        }
        return false;
    }
}
