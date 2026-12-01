package com.aliexpress.android.aeaicart.types.scene;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\t\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "rawValue", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "Companion", "ChoicePdp", "ChoiceTab", "a", "Default", "FilterItem", "FusionBar", "Island", "Null", OrderSearchActivity.CLICK_CONTROL, "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$ChoicePdp;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$ChoiceTab;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Default;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$FilterItem;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$FusionBar;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Island;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Null;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Search;", "Lcom/aliexpress/android/aeaicart/types/scene/FilterItemSubScene;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CartScene implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String ALIAS_ISLAND_PDP = "islandPdp";

    @NotNull
    private static final String FILTER_ITEM_PREFIX = "filterItem_";

    @NotNull
    private final String rawValue;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final ConcurrentHashMap<String, FilterItemSubScene> subSceneCache = new ConcurrentHashMap<>();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$ChoicePdp;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ChoicePdp extends CartScene {

        @NotNull
        public static final ChoicePdp INSTANCE = new ChoicePdp();

        private ChoicePdp() {
            super("choicePdp", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$ChoiceTab;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ChoiceTab extends CartScene {

        @NotNull
        public static final ChoiceTab INSTANCE = new ChoiceTab();

        private ChoiceTab() {
            super("choiceTab", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Default;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Default extends CartScene {

        @NotNull
        public static final Default INSTANCE = new Default();

        private Default() {
            super(ManifestProperty.FetchType.DEFAULT, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$FilterItem;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FilterItem extends CartScene {

        @NotNull
        public static final FilterItem INSTANCE = new FilterItem();

        private FilterItem() {
            super(CartScene.FILTER_ITEM_PREFIX, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$FusionBar;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FusionBar extends CartScene {

        @NotNull
        public static final FusionBar INSTANCE = new FusionBar();

        private FusionBar() {
            super("fusionBar", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Island;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Island extends CartScene {

        @NotNull
        public static final Island INSTANCE = new Island();

        private Island() {
            super("island", null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Null;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Null extends CartScene {

        @NotNull
        public static final Null INSTANCE = new Null();

        private Null() {
            super(InitSecurityBridge.BLANK_STRING, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/scene/CartScene$Search;", "Lcom/aliexpress/android/aeaicart/types/scene/CartScene;", "()V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Search extends CartScene {

        @NotNull
        public static final Search INSTANCE = new Search();

        private Search() {
            super(OrderSearchActivity.CLICK_CONTROL_SPM, null);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.scene.CartScene$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CartScene a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1038639140")) {
                return (CartScene) iSurgeon.surgeon$dispatch("-1038639140", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                return Null.INSTANCE;
            }
            if (str.equals(CartScene.ALIAS_ISLAND_PDP)) {
                return Island.INSTANCE;
            }
            Default r3 = Default.INSTANCE;
            if (str.equals(r3.getRawValue())) {
                return r3;
            }
            ChoiceTab choiceTab = ChoiceTab.INSTANCE;
            if (str.equals(choiceTab.getRawValue())) {
                return choiceTab;
            }
            ChoicePdp choicePdp = ChoicePdp.INSTANCE;
            if (str.equals(choicePdp.getRawValue())) {
                return choicePdp;
            }
            Island island = Island.INSTANCE;
            if (str.equals(island.getRawValue())) {
                return island;
            }
            FusionBar fusionBar = FusionBar.INSTANCE;
            if (str.equals(fusionBar.getRawValue())) {
                return fusionBar;
            }
            Search search = Search.INSTANCE;
            if (str.equals(search.getRawValue())) {
                return search;
            }
            FilterItem filterItem = FilterItem.INSTANCE;
            if (str.equals(filterItem.getRawValue())) {
                return filterItem;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1638776664")) {
                return (CartScene) iSurgeon2.surgeon$dispatch("-1638776664", new Object[]{this, str});
            }
            if (!t.t(str, CartScene.FILTER_ITEM_PREFIX, false) || str.length() <= 11) {
                return Null.INSTANCE;
            }
            FilterItemSubScene filterItemSubScene = (FilterItemSubScene) CartScene.subSceneCache.get(str);
            if (filterItemSubScene != null) {
                return filterItemSubScene;
            }
            FilterItemSubScene filterItemSubScene2 = new FilterItemSubScene(str);
            FilterItemSubScene filterItemSubScene3 = (FilterItemSubScene) CartScene.subSceneCache.putIfAbsent(str, filterItemSubScene2);
            return filterItemSubScene3 == null ? filterItemSubScene2 : filterItemSubScene3;
        }
    }

    public /* synthetic */ CartScene(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getRawValue() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1308556328") ? (String) iSurgeon.surgeon$dispatch("-1308556328", new Object[]{this}) : this.rawValue;
    }

    private CartScene(String str) {
        this.rawValue = str;
    }
}
