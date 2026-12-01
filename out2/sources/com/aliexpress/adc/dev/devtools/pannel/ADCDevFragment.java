package com.aliexpress.adc.dev.devtools.pannel;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment;", "Ltf0/b;", "<init>", "()V", "a", "DevItem", "b", "SettingConfigModel", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nADCDevFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ADCDevFragment.kt\ncom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1855#2,2:213\n*S KotlinDebug\n*F\n+ 1 ADCDevFragment.kt\ncom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment\n*L\n73#1:213,2\n*E\n"})
public final class ADCDevFragment extends tf0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$DevItem;", "Ljava/io/Serializable;", "()V", ManifestProperty.FetchType.CONFIG, "Lcom/alibaba/fastjson/JSONObject;", "getConfig", "()Lcom/alibaba/fastjson/JSONObject;", "setConfig", "(Lcom/alibaba/fastjson/JSONObject;)V", "key", InitSecurityBridge.BLANK_STRING, "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "name", "getName", "setName", "type", "getType", "setType", "value", InitSecurityBridge.BLANK_STRING, "getValue", "()Z", "setValue", "(Z)V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DevItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private JSONObject config;
        private boolean value;

        @NotNull
        private String name = InitSecurityBridge.BLANK_STRING;

        @NotNull
        private String key = InitSecurityBridge.BLANK_STRING;

        @NotNull
        private String type = InitSecurityBridge.BLANK_STRING;

        @Nullable
        public final JSONObject getConfig() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1244966331") ? (JSONObject) iSurgeon.surgeon$dispatch("1244966331", new Object[]{this}) : this.config;
        }

        @NotNull
        public final String getKey() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-280446382") ? (String) iSurgeon.surgeon$dispatch("-280446382", new Object[]{this}) : this.key;
        }

        @NotNull
        public final String getName() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-589504978") ? (String) iSurgeon.surgeon$dispatch("-589504978", new Object[]{this}) : this.name;
        }

        @NotNull
        public final String getType() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1293796701") ? (String) iSurgeon.surgeon$dispatch("1293796701", new Object[]{this}) : this.type;
        }

        public final boolean getValue() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-505053760") ? ((Boolean) iSurgeon.surgeon$dispatch("-505053760", new Object[]{this})).booleanValue() : this.value;
        }

        public final void setConfig(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1694389823")) {
                iSurgeon.surgeon$dispatch("-1694389823", new Object[]{this, jSONObject});
            } else {
                this.config = jSONObject;
            }
        }

        public final void setKey(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1314644836")) {
                iSurgeon.surgeon$dispatch("1314644836", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.key = str;
            }
        }

        public final void setName(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1387541904")) {
                iSurgeon.surgeon$dispatch("-1387541904", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.name = str;
            }
        }

        public final void setType(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1160235297")) {
                iSurgeon.surgeon$dispatch("1160235297", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.type = str;
            }
        }

        public final void setValue(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1222726388")) {
                iSurgeon.surgeon$dispatch("-1222726388", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.value = z;
            }
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$SettingConfigModel;", "Ljava/io/Serializable;", "()V", "enable", InitSecurityBridge.BLANK_STRING, "getEnable", "()Z", "setEnable", "(Z)V", "settings", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$DevItem;", "getSettings", "()Ljava/util/List;", "setSettings", "(Ljava/util/List;)V", "title", InitSecurityBridge.BLANK_STRING, "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SettingConfigModel implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private boolean enable;

        @NotNull
        private String title = InitSecurityBridge.BLANK_STRING;

        @Nullable
        private List<DevItem> settings = new ArrayList();

        public final boolean getEnable() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1605185949") ? ((Boolean) iSurgeon.surgeon$dispatch("-1605185949", new Object[]{this})).booleanValue() : this.enable;
        }

        @Nullable
        public final List<DevItem> getSettings() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1983369192") ? (List) iSurgeon.surgeon$dispatch("1983369192", new Object[]{this}) : this.settings;
        }

        @NotNull
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-210876048") ? (String) iSurgeon.surgeon$dispatch("-210876048", new Object[]{this}) : this.title;
        }

        public final void setEnable(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1741947295")) {
                iSurgeon.surgeon$dispatch("-1741947295", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.enable = z;
            }
        }

        public final void setSettings(@Nullable List<DevItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "865357540")) {
                iSurgeon.surgeon$dispatch("865357540", new Object[]{this, list});
            } else {
                this.settings = list;
            }
        }

        public final void setTitle(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "249177350")) {
                iSurgeon.surgeon$dispatch("249177350", new Object[]{this, str});
            } else {
                i.f(str, "<set-?>");
                this.title = str;
            }
        }
    }

    public static final class a extends ListAdapter<DevItem, b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.adc.dev.devtools.pannel.ADCDevFragment$a$a, reason: collision with other inner class name */
        public static final class C0019a extends DiffUtil.ItemCallback<DevItem> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final boolean areContentsTheSame(Object obj, Object obj2) {
                DevItem devItem = (DevItem) obj;
                DevItem devItem2 = (DevItem) obj2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "309684563")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("309684563", new Object[]{this, devItem, devItem2})).booleanValue();
                }
                i.f(devItem, "oldItem");
                i.f(devItem2, "newItem");
                return devItem.getValue() == devItem2.getValue() && i.a(devItem.getKey(), devItem2.getKey()) && i.a(devItem.getType(), devItem2.getType());
            }

            public final boolean areItemsTheSame(Object obj, Object obj2) {
                DevItem devItem = (DevItem) obj;
                DevItem devItem2 = (DevItem) obj2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1853145877")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1853145877", new Object[]{this, devItem, devItem2})).booleanValue();
                }
                i.f(devItem, "oldItem");
                i.f(devItem2, "newItem");
                return devItem.getValue() == devItem2.getValue() && i.a(devItem.getKey(), devItem2.getKey()) && i.a(devItem.getType(), devItem2.getType());
            }
        }

        public static final class b extends RecyclerView.ViewHolder {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public static void S(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "317342271")) {
                    iSurgeon.surgeon$dispatch("317342271", new Object[]{view});
                } else {
                    DevMockManager.a.c();
                    ToastUtil.b(com.aidc.immortal.a.a, 0, "清除成功");
                }
            }

            public static void T(DevItem devItem, SwitchCompat switchCompat, View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "296259199")) {
                    iSurgeon.surgeon$dispatch("296259199", new Object[]{devItem, switchCompat, view});
                    return;
                }
                devItem.setValue(!devItem.getValue());
                boolean value = devItem.getValue();
                switchCompat.setChecked(devItem.getValue());
                DevMockManager.a.b(devItem.getConfig(), devItem.getKey(), value);
            }

            public final void U(@NotNull DevItem devItem, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1269522225")) {
                    iSurgeon.surgeon$dispatch("-1269522225", new Object[]{this, devItem, Integer.valueOf(i)});
                    return;
                }
                SwitchCompat switchCompatFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366646);
                switchCompatFindViewById.setChecked(devItem.getValue());
                switchCompatFindViewById.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.a(devItem, switchCompatFindViewById, 0));
                ((TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(2131368062)).setText(devItem.getName());
                if (i.a(devItem.getType(), "action")) {
                    ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366646).setVisibility(8);
                    ((RecyclerView.ViewHolder) this).itemView.findViewById(2131361935).setVisibility(0);
                } else {
                    ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366646).setVisibility(0);
                    ((RecyclerView.ViewHolder) this).itemView.findViewById(2131361935).setVisibility(8);
                }
                if (i.a(devItem.getType(), "action")) {
                    ((RecyclerView.ViewHolder) this).itemView.findViewById(2131366622).setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.b(0));
                }
            }
        }

        public a() {
            super(new C0019a());
        }

        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            b bVar = (b) viewHolder;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702496272")) {
                iSurgeon.surgeon$dispatch("-1702496272", new Object[]{this, bVar, Integer.valueOf(i)});
                return;
            }
            i.f(bVar, "holder");
            Object item = getItem(i);
            i.e(item, "getItem(position)");
            bVar.U((DevItem) item, i);
        }

        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-848506234")) {
                return (b) iSurgeon.surgeon$dispatch("-848506234", new Object[]{this, viewGroup, Integer.valueOf(i)});
            }
            i.f(viewGroup, "parent");
            return new b(ag0.i.a(viewGroup, 2131559572, viewGroup, false));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/adc/dev/devtools/pannel/ADCDevFragment$b;", "Landroidx/fragment/app/n;", "<init>", "()V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public View a;

        public static void E2(b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "277623663")) {
                iSurgeon.surgeon$dispatch("277623663", new Object[]{bVar, view});
            } else {
                bVar.dismissAllowingStateLoss();
            }
        }

        public final void F2(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1180495033")) {
                iSurgeon.surgeon$dispatch("1180495033", new Object[]{this, str});
                return;
            }
            i.f(str, "title");
            View view = this.a;
            TextView textView = view != null ? (TextView) view.findViewById(2131366812) : null;
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }

        public final void onCreate(@Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1764711082")) {
                iSurgeon.surgeon$dispatch("1764711082", new Object[]{this, bundle});
            } else {
                super.onCreate(bundle);
            }
        }

        @NotNull
        public final Dialog onCreateDialog(@Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1820377219")) {
                return (Dialog) iSurgeon.surgeon$dispatch("-1820377219", new Object[]{this, bundle});
            }
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            i.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1503016023")) {
                iSurgeon2.surgeon$dispatch("1503016023", new Object[]{this, dialogOnCreateDialog});
                return dialogOnCreateDialog;
            }
            Window window = dialogOnCreateDialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.dimAmount = 0.5f;
                    attributes.width = -1;
                    attributes.height = -2;
                    attributes.gravity = 81;
                    window.setAttributes(attributes);
                }
                window.requestFeature(1);
                dialogOnCreateDialog.setCanceledOnTouchOutside(false);
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            return dialogOnCreateDialog;
        }

        @Nullable
        public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-531581286")) {
                return (View) iSurgeon.surgeon$dispatch("-531581286", new Object[]{this, layoutInflater, viewGroup, bundle});
            }
            i.f(layoutInflater, "inflater");
            View view = this.a;
            if (view != null) {
                return view;
            }
            View viewInflate = layoutInflater.inflate(2131558537, viewGroup, false);
            this.a = viewInflate;
            return viewInflate;
        }

        public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
            View viewFindViewById;
            Window window;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-488577085")) {
                iSurgeon.surgeon$dispatch("-488577085", new Object[]{this, view, bundle});
                return;
            }
            i.f(view, "view");
            int iH = (int) (com.aliexpress.service.utils.a.h(getContext()) * 0.7f);
            int i = com.aliexpress.service.utils.a.i(getContext());
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(i, iH);
            }
            super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
            FragmentManager childFragmentManager = getChildFragmentManager();
            i.e(childFragmentManager, "childFragmentManager");
            androidx.fragment.app.b bVar = new androidx.fragment.app.b(childFragmentManager);
            bVar.g(2131363103, new ADCDevFragment(), (String) null, 1);
            bVar.o(false);
            View view2 = this.a;
            if (view2 == null || (viewFindViewById = view2.findViewById(2131362807)) == null) {
                return;
            }
            viewFindViewById.setOnClickListener(new c(this, 0));
        }
    }

    public static void E2(ADCDevFragment$loadDevData$disposable$1 aDCDevFragment$loadDevData$disposable$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820287553")) {
            iSurgeon.surgeon$dispatch("-820287553", new Object[]{aDCDevFragment$loadDevData$disposable$1, obj});
        } else {
            aDCDevFragment$loadDevData$disposable$1.invoke(obj);
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171098512")) {
            return (View) iSurgeon.surgeon$dispatch("-1171098512", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559361, viewGroup, false);
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996328559")) {
            iSurgeon.surgeon$dispatch("996328559", new Object[]{this});
            return;
        }
        super/*androidx.fragment.app.Fragment*/.onDestroyView();
        for (io.reactivex.disposables.b bVar : this.a) {
            if (!bVar.isDisposed()) {
                bVar.dispose();
            }
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-616225363")) {
            iSurgeon.surgeon$dispatch("-616225363", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super.onViewCreated(view, bundle);
        final RecyclerView recyclerViewFindViewById = view.findViewById(2131365750);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerViewFindViewById.setAdapter(new a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "883918241")) {
            iSurgeon2.surgeon$dispatch("883918241", new Object[]{this, recyclerViewFindViewById});
            return;
        }
        ObservableSubscribeOn observableSubscribeOnK = DevMockManager.a.e().k(cv1.a.b);
        r rVar = wu1.a.a;
        ar1.e.b(rVar);
        this.a.add(observableSubscribeOnK.g(rVar).i(new com.alibaba.aliexpresshd.home.ui.i(new l<SettingConfigModel, kotlin.l>() { // from class: com.aliexpress.adc.dev.devtools.pannel.ADCDevFragment$loadDevData$disposable$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@Nullable ADCDevFragment.SettingConfigModel settingConfigModel) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "131639544")) {
                    iSurgeon3.surgeon$dispatch("131639544", new Object[]{this, settingConfigModel});
                    return;
                }
                if (settingConfigModel == null) {
                    ToastUtil.b(com.aidc.immortal.a.a, 0, "加载失败");
                    return;
                }
                ADCDevFragment.a adapter = recyclerViewFindViewById.getAdapter();
                ADCDevFragment.a aVar = adapter instanceof ADCDevFragment.a ? adapter : null;
                if (aVar != null) {
                    aVar.submitList(settingConfigModel.getSettings());
                }
                Fragment parentFragment = this.getParentFragment();
                ADCDevFragment.b bVar = parentFragment instanceof ADCDevFragment.b ? (ADCDevFragment.b) parentFragment : null;
                if (bVar != null) {
                    bVar.F2(settingConfigModel.getTitle());
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ADCDevFragment.SettingConfigModel) obj);
                return kotlin.l.a;
            }
        }), Functions.e, Functions.c));
    }
}
