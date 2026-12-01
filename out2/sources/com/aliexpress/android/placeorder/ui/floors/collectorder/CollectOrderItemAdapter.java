package com.aliexpress.android.placeorder.ui.floors.collectorder;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.a1;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.collectorder.CollectOrderData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.collections.o;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004KLMNB#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b)\u0010*J5\u00102\u001a\u00020\u000e2\b\u0010,\u001a\u0004\u0018\u00010+2\u0010\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u00020.\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J+\u00104\u001a\u00020\u000e2\u0010\u0010/\u001a\f\u0012\u0006\b\u0001\u0012\u00020.\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00108R\u0018\u00109\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010;R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010<R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010=R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010H¨\u0006O"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$a;", "Lcom/ahe/android/hybridengine/a1;", "Lcom/aliexpress/android/placeorder/viewmodel/b;", "viewModel", "Lg80/a;", "userContext", "Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$c;", "onItemRemovedListener", "<init>", "(Lcom/aliexpress/android/placeorder/viewmodel/b;Lg80/a;Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$c;)V", InitSecurityBridge.BLANK_STRING, "position", "Lkotlin/l;", "removeItemAt", "(I)V", "Lcom/alibaba/fastjson/JSONArray;", "items", "Lcom/alibaba/fastjson/JSONObject;", "recommendGlobalData", "trace", "Lcom/aliexpress/android/placeorder/types/collectorder/CollectOrderData$DXTemplate;", AHEWrapperView.TEMPLATE, InitSecurityBridge.BLANK_STRING, "allItemDisable", "priceDisplay", "refresh", "(Lcom/alibaba/fastjson/JSONArray;Lcom/alibaba/fastjson/JSONObject;Lcom/alibaba/fastjson/JSONObject;Lcom/aliexpress/android/placeorder/types/collectorder/CollectOrderData$DXTemplate;Ljava/lang/String;Ljava/lang/Integer;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$a;", "getItemViewType", "(I)I", "holder", "onBindViewHolder", "(Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$a;I)V", "getItemCount", "()I", "getData", "()Lcom/alibaba/fastjson/JSONArray;", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "prepareBindEventWithArgs", "([Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Lcom/aliexpress/android/placeorder/viewmodel/b;", "Lg80/a;", "Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$c;", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONArray;", "Lcom/alibaba/fastjson/JSONObject;", "Lcom/aliexpress/android/placeorder/types/collectorder/CollectOrderData$DXTemplate;", "Ljava/lang/String;", "Ljava/lang/Integer;", "Lcom/ahe/android/hybridengine/x0;", "aheEngine$delegate", "Lkotlin/e;", "getAheEngine", "()Lcom/ahe/android/hybridengine/x0;", "aheEngine", "Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "aheTemplateItem$delegate", "getAheTemplateItem", "()Lcom/ahe/android/hybridengine/template/download/AHETemplateItem;", "aheTemplateItem", "Companion", "a", "b", "c", "POAddonItemClickHandler", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CollectOrderItemAdapter extends RecyclerView.Adapter<a> implements a1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_POADDONITEMCLICK = 120486660404567338L;
    public static final long AHE_EVENT_POADDONITEMCLICK_FUSION = -6344702848553634396L;
    public static final int AHE_HOLDER_TYPE = 1;

    /* JADX INFO: renamed from: aheEngine$delegate, reason: from kotlin metadata */
    @NotNull
    private final e aheEngine;

    /* JADX INFO: renamed from: aheTemplateItem$delegate, reason: from kotlin metadata */
    @NotNull
    private final e aheTemplateItem;

    @Nullable
    private String allItemDisable;

    @Nullable
    private JSONArray data;

    @Nullable
    private final c onItemRemovedListener;

    @Nullable
    private Integer priceDisplay;

    @Nullable
    private JSONObject recommendGlobalData;

    @Nullable
    private CollectOrderData.DXTemplate template;

    @Nullable
    private JSONObject trace;

    @NotNull
    private final g80.a userContext;

    @NotNull
    private final com.aliexpress.android.placeorder.viewmodel.b viewModel;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter$POAddonItemClickHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "(Lcom/aliexpress/android/placeorder/ui/floors/collectorder/CollectOrderItemAdapter;)V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class POAddonItemClickHandler extends AHEAbsEventHandler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public POAddonItemClickHandler() {
        }

        public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
            Integer integer;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-589155638")) {
                iSurgeon.surgeon$dispatch("-589155638", new Object[]{this, event, args, runtimeContext});
                return;
            }
            Object objP = args != null ? o.p(0, args) : null;
            JSONObject jSONObject = objP instanceof JSONObject ? (JSONObject) objP : null;
            if (jSONObject == null || (integer = jSONObject.getInteger("itemIndex")) == null) {
                return;
            }
            int iIntValue = integer.intValue();
            JSONArray jSONArray = CollectOrderItemAdapter.this.data;
            Object obj = jSONArray != null ? jSONArray.get(iIntValue) : null;
            JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
            CollectOrderItemAdapter.this.removeItemAt(iIntValue);
            CollectOrderItemAdapter.this.viewModel.a1(jSONObject2, jSONObject);
        }
    }

    public static abstract class a extends RecyclerView.ViewHolder {
        public abstract void S(int i, @Nullable JSONObject jSONObject);
    }

    public interface c {
        void B();

        void N(int i, @Nullable JSONObject jSONObject);
    }

    public /* synthetic */ CollectOrderItemAdapter(com.aliexpress.android.placeorder.viewmodel.b bVar, g80.a aVar, c cVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, (i & 4) != 0 ? null : cVar);
    }

    private final x0 getAheEngine() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1116605261") ? (x0) iSurgeon.surgeon$dispatch("-1116605261", new Object[]{this}) : (x0) this.aheEngine.getValue();
    }

    private final AHETemplateItem getAheTemplateItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537729443") ? (AHETemplateItem) iSurgeon.surgeon$dispatch("1537729443", new Object[]{this}) : (AHETemplateItem) this.aheTemplateItem.getValue();
    }

    public static /* synthetic */ void refresh$default(CollectOrderItemAdapter collectOrderItemAdapter, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, CollectOrderData.DXTemplate dXTemplate, String str, Integer num, int i, Object obj) {
        if ((i & 32) != 0) {
            num = null;
        }
        collectOrderItemAdapter.refresh(jSONArray, jSONObject, jSONObject2, dXTemplate, str, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeItemAt(int position) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548529021")) {
            iSurgeon.surgeon$dispatch("1548529021", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        if (position >= 0) {
            JSONArray jSONArray = this.data;
            if (position >= (jSONArray != null ? jSONArray.size() : 0)) {
                return;
            }
            JSONArray jSONArray2 = this.data;
            Object obj = jSONArray2 != null ? jSONArray2.get(position) : null;
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            c cVar2 = this.onItemRemovedListener;
            if (cVar2 != null) {
                cVar2.N(position, jSONObject);
            }
            JSONArray jSONArray3 = this.data;
            if (jSONArray3 != null) {
                jSONArray3.remove(position);
            }
            notifyItemRemoved(position);
            JSONArray jSONArray4 = this.data;
            int size = jSONArray4 != null ? jSONArray4.size() : 0;
            if (position < size) {
                notifyItemRangeChanged(position, size - position);
            }
            if (size >= 1 || (cVar = this.onItemRemovedListener) == null) {
                return;
            }
            cVar.B();
        }
    }

    @Nullable
    public final JSONArray getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-37609500") ? (JSONArray) iSurgeon.surgeon$dispatch("-37609500", new Object[]{this}) : this.data;
    }

    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604665341")) {
            return ((Integer) iSurgeon.surgeon$dispatch("604665341", new Object[]{this})).intValue();
        }
        JSONArray jSONArray = this.data;
        if (jSONArray != null) {
            return jSONArray.size();
        }
        return 0;
    }

    public int getItemViewType(int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-808310236")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-808310236", new Object[]{this, Integer.valueOf(position)})).intValue();
        }
        return 1;
    }

    public void handleEvent(@Nullable p4.c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        Integer integer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014951332")) {
            iSurgeon.surgeon$dispatch("-1014951332", new Object[]{this, event, args, runtimeContext});
            return;
        }
        Object objP = args != null ? o.p(0, args) : null;
        JSONObject jSONObject = objP instanceof JSONObject ? (JSONObject) objP : null;
        if (jSONObject == null || (integer = jSONObject.getInteger("itemIndex")) == null) {
            return;
        }
        int iIntValue = integer.intValue();
        Boolean bool = jSONObject.getBoolean("selected");
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = this.data;
        if (jSONArray2 != null) {
            int i = 0;
            for (Object obj : jSONArray2) {
                int i2 = i + 1;
                if (i < 0) {
                    r.l();
                    throw null;
                }
                JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject2 != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = jSONObject2.getJSONObject("productBaseView");
                    jSONObject3.put("itemId", jSONObject4 != null ? jSONObject4.getString("itemId") : null);
                    JSONObject jSONObject5 = jSONObject2.getJSONObject("productBaseView");
                    jSONObject3.put("skuId", jSONObject5 != null ? jSONObject5.getString("skuId") : null);
                    JSONArray jSONArray3 = jSONObject2.getJSONArray("priceViews");
                    if (jSONArray3 != null) {
                        Object obj2 = jSONArray3.get(0);
                        JSONObject jSONObject6 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                        String string = jSONObject6 != null ? jSONObject6.getString("discountText") : null;
                        String str = InitSecurityBridge.BLANK_STRING;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        jSONObject3.put("discount", string);
                        JSONObject jSONObject7 = new JSONObject();
                        Object obj3 = jSONArray3.get(0);
                        JSONObject jSONObject8 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                        String string2 = jSONObject8 != null ? jSONObject8.getString("formattedAmount") : null;
                        if (string2 == null) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        jSONObject7.put("formattedPrice", string2);
                        Object obj4 = jSONArray3.get(0);
                        JSONObject jSONObject9 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                        String string3 = jSONObject9 != null ? jSONObject9.getString("value") : null;
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        jSONObject7.put("cent", string3);
                        Object obj5 = jSONArray3.get(0);
                        JSONObject jSONObject10 = obj5 instanceof JSONObject ? (JSONObject) obj5 : null;
                        String string4 = jSONObject10 != null ? jSONObject10.getString("currency") : null;
                        if (string4 != null) {
                            str = string4;
                        }
                        jSONObject7.put("currencyCode", str);
                        l lVar = l.a;
                        jSONObject3.put("skuPrice", jSONObject7);
                    }
                    if (i == iIntValue) {
                        jSONObject3.put("selected", Boolean.valueOf(zBooleanValue));
                        jSONObject3.put("currentOperated", "true");
                    }
                    String string5 = jSONObject2.getString("available");
                    if (string5 != null) {
                        jSONObject3.put("available", string5);
                    }
                    jSONArray.add(jSONObject3);
                }
                i = i2;
            }
        }
        this.viewModel.f1(jSONArray);
    }

    public void prepareBindEventWithArgs(@Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862855642")) {
            iSurgeon.surgeon$dispatch("-862855642", new Object[]{this, args, runtimeContext});
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void refresh(@Nullable JSONArray items, @Nullable JSONObject recommendGlobalData, @Nullable JSONObject trace, @Nullable CollectOrderData.DXTemplate template, @Nullable String allItemDisable, @Nullable Integer priceDisplay) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442177023")) {
            iSurgeon.surgeon$dispatch("442177023", new Object[]{this, items, recommendGlobalData, trace, template, allItemDisable, priceDisplay});
            return;
        }
        this.data = items;
        this.recommendGlobalData = recommendGlobalData;
        this.trace = trace;
        this.template = template;
        this.allItemDisable = allItemDisable;
        this.priceDisplay = priceDisplay;
        notifyDataSetChanged();
    }

    public CollectOrderItemAdapter(@NotNull com.aliexpress.android.placeorder.viewmodel.b bVar, @NotNull g80.a aVar, @Nullable c cVar) {
        i.f(bVar, "viewModel");
        i.f(aVar, "userContext");
        this.viewModel = bVar;
        this.userContext = aVar;
        this.onItemRemovedListener = cVar;
        this.aheEngine = f.b(new CollectOrderItemAdapter$aheEngine$2(this));
        this.aheTemplateItem = f.b(new kv1.a<AHETemplateItem>() { // from class: com.aliexpress.android.placeorder.ui.floors.collectorder.CollectOrderItemAdapter$aheTemplateItem$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final AHETemplateItem m879invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "215306235")) {
                    return (AHETemplateItem) iSurgeon.surgeon$dispatch("215306235", new Object[]{this});
                }
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                CollectOrderData.DXTemplate dXTemplate = this.this$0.template;
                aHETemplateItem.templateUrl = dXTemplate != null ? dXTemplate.url : null;
                aHETemplateItem.name = dXTemplate != null ? dXTemplate.name : null;
                if (dXTemplate != null) {
                    aHETemplateItem.version = dXTemplate.version;
                }
                return aHETemplateItem;
            }
        });
    }

    public void onBindViewHolder(@NotNull a holder, int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995706616")) {
            iSurgeon.surgeon$dispatch("1995706616", new Object[]{this, holder, Integer.valueOf(position)});
            return;
        }
        i.f(holder, "holder");
        JSONArray jSONArray = this.data;
        Object obj = jSONArray != null ? jSONArray.get(position) : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return;
        }
        Integer num = this.priceDisplay;
        if (num != null) {
            jSONObject.put("priceLayoutType", Integer.valueOf(num.intValue()));
        }
        String str = this.allItemDisable;
        if (str != null && str.length() != 0) {
            jSONObject.put("allItemDisable", this.allItemDisable);
        }
        holder.S(position, jSONObject);
    }

    @NotNull
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129364798")) {
            return (a) iSurgeon.surgeon$dispatch("2129364798", new Object[]{this, parent, Integer.valueOf(viewType)});
        }
        i.f(parent, "parent");
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(parent.getContext(), 8.0f));
        frameLayout.setLayoutParams(marginLayoutParams);
        return new com.aliexpress.android.placeorder.ui.floors.collectorder.a(frameLayout, getAheEngine(), getAheTemplateItem(), this.recommendGlobalData, this.trace, this.userContext);
    }
}
