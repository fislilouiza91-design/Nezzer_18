package d8;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nKeywordReferAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeywordReferAdapter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/KeywordReferAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,107:1\n1#2:108\n24#3,4:109\n*S KotlinDebug\n*F\n+ 1 KeywordReferAdapter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/KeywordReferAdapter\n*L\n91#1:109,4\n*E\n"})
public final class h extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f12876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public NativeSuggestCellTypeBean f12877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12878c;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final RemoteImageView f12879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final TextView f12880b;

        public a(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131364263);
            this.f12879a = viewFindViewById instanceof RemoteImageView ? (RemoteImageView) viewFindViewById : null;
            View viewFindViewById2 = view.findViewById(2131367211);
            this.f12880b = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        }

        @Nullable
        public final TextView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1716014547") ? (TextView) iSurgeon.surgeon$dispatch("-1716014547", new Object[]{this}) : this.f12880b;
        }

        @Nullable
        public final RemoteImageView T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "992871575") ? (RemoteImageView) iSurgeon.surgeon$dispatch("992871575", new Object[]{this}) : this.f12879a;
        }
    }

    public h(@NotNull Context context) {
        this.f12876a = context;
    }

    public static void p(JSONObject jSONObject, h hVar, int i10, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1573354254")) {
            iSurgeon.surgeon$dispatch("-1573354254", new Object[]{jSONObject, hVar, Integer.valueOf(i10), view});
            return;
        }
        String string = jSONObject.getString("search_action_url");
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            String str = "a1z65.search.searchguidequery." + hVar.f12878c;
            StringBuilder sb2 = new StringBuilder();
            NativeSuggestCellTypeBean nativeSuggestCellTypeBean = hVar.f12877b;
            sb2.append(nativeSuggestCellTypeBean != null ? nativeSuggestCellTypeBean.getDisplayKeyWord() : null);
            sb2.append(' ');
            sb2.append(jSONObject.getString("search_name"));
            String string2 = sb2.toString();
            ke.i.F("Search", "AutoSuggestDropQueryClick", hVar.q(i10, jSONObject));
            i8.g.f14005a.a(hVar.f12876a, string, string2, str);
        } catch (Exception e10) {
            e10.printStackTrace();
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        JSONArray keywordReferList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165326367")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1165326367", new Object[]{this})).intValue();
        }
        NativeSuggestCellTypeBean nativeSuggestCellTypeBean = this.f12877b;
        if (nativeSuggestCellTypeBean == null || (keywordReferList = nativeSuggestCellTypeBean.getKeywordReferList()) == null) {
            return 0;
        }
        return keywordReferList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i10) {
        JSONArray keywordReferList;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87001460")) {
            iSurgeon.surgeon$dispatch("-87001460", new Object[]{this, aVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "holder");
        NativeSuggestCellTypeBean nativeSuggestCellTypeBean = this.f12877b;
        final JSONObject jSONObject = (nativeSuggestCellTypeBean == null || (keywordReferList = nativeSuggestCellTypeBean.getKeywordReferList()) == null) ? null : keywordReferList.getJSONObject(i10);
        if (jSONObject != null) {
            if (!kotlin.jvm.internal.i.a(jSONObject.getString("exposed"), "true")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-471124221")) {
                    iSurgeon2.surgeon$dispatch("-471124221", new Object[]{this, jSONObject, Integer.valueOf(i10)});
                } else {
                    ke.i.f("Page_Search", "AutoSuggestDropQueryShow", q(i10, jSONObject));
                    jSONObject.put("exposed", "true");
                }
            }
            String string = jSONObject.getString(WVPluginManager.KEY_NAME);
            if (string == null) {
                string = CodeInputView.EMPTY_TEXT;
            }
            TextView textViewS = aVar.S();
            if (textViewS != null) {
                textViewS.setText(string);
            }
            String string2 = jSONObject.getString("img_url");
            if (string2 == null || string2.length() == 0) {
                RemoteImageView remoteImageViewT = aVar.T();
                if (remoteImageViewT != null) {
                    remoteImageViewT.setVisibility(8);
                }
            } else {
                RemoteImageView remoteImageViewT2 = aVar.T();
                if (remoteImageViewT2 != null) {
                    remoteImageViewT2.load(string2);
                }
                RemoteImageView remoteImageViewT3 = aVar.T();
                if (remoteImageViewT3 != null) {
                    remoteImageViewT3.setVisibility(0);
                }
            }
            aVar.itemView.setBackgroundResource(2131231268);
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: d8.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h.p(jSONObject, this, i10, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1532963114")) {
            return (a) iSurgeon.surgeon$dispatch("1532963114", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(this.f12876a).inflate(2131559824, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "view");
        return new a(viewInflate);
    }

    public final Map q(int i10, JSONObject jSONObject) {
        JSONObject utLogMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287609747")) {
            return (Map) iSurgeon.surgeon$dispatch("-1287609747", new Object[]{this, jSONObject, Integer.valueOf(i10)});
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NativeSuggestCellTypeBean nativeSuggestCellTypeBean = this.f12877b;
            JSONObject jSONObject2 = (nativeSuggestCellTypeBean == null || (utLogMap = nativeSuggestCellTypeBean.getUtLogMap()) == null) ? null : new JSONObject(utLogMap);
            if (jSONObject2 != null) {
                jSONObject2.put("DropQuery", (Object) jSONObject.getString("search_name"));
            }
            if (jSONObject2 != null) {
                jSONObject2.put("DropPosition", (Object) String.valueOf(i10));
            }
            linkedHashMap.put("utLogMap", String.valueOf(jSONObject2));
            linkedHashMap.put("spm-cnt", "a1z65.search.searchguidequery." + this.f12878c);
            NativeSuggestCellTypeBean nativeSuggestCellTypeBean2 = this.f12877b;
            linkedHashMap.put("queryType", nativeSuggestCellTypeBean2 != null ? kotlin.jvm.internal.i.a(nativeSuggestCellTypeBean2.getAiQuery(), Boolean.TRUE) : false ? SplashScreen.track.spmD : "1");
            return linkedHashMap;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public final void s(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732913964")) {
            iSurgeon.surgeon$dispatch("1732913964", new Object[]{this, nativeSuggestCellTypeBean, Integer.valueOf(i10)});
            return;
        }
        this.f12877b = nativeSuggestCellTypeBean;
        this.f12878c = i10;
        notifyDataSetChanged();
    }
}
