package com.aliexpress.component.countrypickerv2;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.edit.EditTextFocusWithClear;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchResult;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import hc0.f;
import hc0.g;
import hc0.j;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AreaSearchFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "a", "b", "Status", "library_release"}, k = 1, mv = {1, 4, 0})
public final class AreaSearchFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a q = new a();
    public View a;
    public View b;
    public JSONObject c;
    public String d;
    public String e;
    public ShippingAddressSelectV2Activity.b f;
    public final int g = 1;
    public final int h = SecExceptionCode.SEC_ERROR_DYN_STORE;
    public final int i = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
    public final int j = 2;
    public hc.e k;
    public j l;
    public final Handler m;
    public final e n;
    public final c o;
    public HashMap p;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/AreaSearchFragment$Status;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "INIT", "LOADING", "ERROR", "SUC", "library_release"}, k = 1, mv = {1, 1, 15})
    public enum Status {
        INIT,
        LOADING,
        ERROR,
        SUC
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AreaSearchFragment a(@Nullable JSONObject jSONObject, @NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1597652642")) {
                return (AreaSearchFragment) iSurgeon.surgeon$dispatch("1597652642", new Object[]{this, str, str2, jSONObject});
            }
            i.g(str, "countryCode");
            AreaSearchFragment areaSearchFragment = new AreaSearchFragment();
            Bundle bundle = new Bundle();
            areaSearchFragment.setArguments(bundle);
            bundle.putString("key_countrycode", str);
            if (str2 != null) {
                bundle.putString("key_target_language", str2);
            }
            bundle.putSerializable("EXTRA_PARAM_JSON_OBJECT", jSONObject);
            return areaSearchFragment;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public String a = InitSecurityBridge.BLANK_STRING;
        public long b;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "55200964") ? (String) iSurgeon.surgeon$dispatch("55200964", new Object[]{this}) : this.a;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1087640541") ? ((Long) iSurgeon.surgeon$dispatch("1087640541", new Object[]{this})).longValue() : this.b;
        }

        public final void c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-253974990")) {
                iSurgeon.surgeon$dispatch("-253974990", new Object[]{this, str});
            } else {
                i.g(str, "<set-?>");
                this.a = str;
            }
        }

        public final void d(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1446931857")) {
                iSurgeon.surgeon$dispatch("-1446931857", new Object[]{this, Long.valueOf(j)});
            } else {
                this.b = j;
            }
        }
    }

    public static final class c implements TextView.OnEditorActionListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(@Nullable TextView textView, int i, @Nullable KeyEvent keyEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234468037")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-234468037", new Object[]{this, textView, Integer.valueOf(i), keyEvent})).booleanValue();
            }
            if (i != 6) {
                return false;
            }
            AreaSearchFragment areaSearchFragment = AreaSearchFragment.this;
            areaSearchFragment.I2();
            AreaSearchFragment.F2(areaSearchFragment);
            com.aliexpress.service.utils.a.m(areaSearchFragment.getActivity(), areaSearchFragment.E2(2131363273));
            return true;
        }
    }

    public static final class d implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NotNull Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "609237225")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("609237225", new Object[]{this, message})).booleanValue();
            }
            i.g(message, "msg");
            int i = message.what;
            AreaSearchFragment areaSearchFragment = AreaSearchFragment.this;
            if (i != areaSearchFragment.g) {
                return false;
            }
            AreaSearchFragment.F2(areaSearchFragment);
            return true;
        }
    }

    public static final class e implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "749780749")) {
                iSurgeon.surgeon$dispatch("749780749", new Object[]{this, editable});
            } else {
                AreaSearchFragment.G2(AreaSearchFragment.this);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "569597270")) {
                iSurgeon.surgeon$dispatch("569597270", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1491260170")) {
                iSurgeon.surgeon$dispatch("-1491260170", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public AreaSearchFragment() {
        Status status = Status.INIT;
        this.m = new Handler(new d());
        this.n = new e();
        this.o = new c();
    }

    public static final void F2(AreaSearchFragment areaSearchFragment) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797688607")) {
            iSurgeon.surgeon$dispatch("-1797688607", new Object[]{areaSearchFragment});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1708717772")) {
            iSurgeon2.surgeon$dispatch("1708717772", new Object[]{areaSearchFragment});
        } else {
            hc.e eVar = areaSearchFragment.k;
            if (eVar != null) {
                eVar.c();
            }
            areaSearchFragment.k = null;
        }
        EditTextFocusWithClear editTextFocusWithClearE2 = areaSearchFragment.E2(2131363273);
        i.b(editTextFocusWithClearE2, "et_auto_complete_query");
        Editable text = editTextFocusWithClearE2.getText();
        if (!TextUtils.isEmpty(text)) {
            if (text == null) {
                i.m();
                throw null;
            }
            if (w.X(text).length() >= areaSearchFragment.j) {
                areaSearchFragment.M2(Status.LOADING);
                ic0.a aVar = new ic0.a();
                aVar.c(areaSearchFragment.d);
                aVar.d(w.X(text).toString());
                String str = areaSearchFragment.e;
                if (str != null) {
                    aVar.e(str);
                }
                JSONObject jSONObject = areaSearchFragment.c;
                if (jSONObject != null && (string = jSONObject.getString("bizType")) != null && string.length() > 0) {
                    aVar.b(string);
                }
                areaSearchFragment.k = new hc.e(areaSearchFragment.i, areaSearchFragment.getTaskManager(), aVar, areaSearchFragment);
                fb0.a.a().executeTask(areaSearchFragment.k);
                return;
            }
        }
        j jVar = areaSearchFragment.l;
        if (jVar == null) {
            i.o("adapter");
            throw null;
        }
        jVar.p(null);
        areaSearchFragment.M2(Status.INIT);
    }

    public static final void G2(AreaSearchFragment areaSearchFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1650133276")) {
            iSurgeon.surgeon$dispatch("1650133276", new Object[]{areaSearchFragment});
            return;
        }
        areaSearchFragment.I2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1708717772")) {
            iSurgeon2.surgeon$dispatch("1708717772", new Object[]{areaSearchFragment});
        } else {
            hc.e eVar = areaSearchFragment.k;
            if (eVar != null) {
                eVar.c();
            }
            areaSearchFragment.k = null;
        }
        areaSearchFragment.N2(false);
        Handler handler = areaSearchFragment.m;
        handler.sendMessageDelayed(handler.obtainMessage(areaSearchFragment.g), areaSearchFragment.h);
    }

    public static final void H2(AreaSearchFragment areaSearchFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074834323")) {
            iSurgeon.surgeon$dispatch("-2074834323", new Object[]{areaSearchFragment});
            return;
        }
        FragmentActivity activity = areaSearchFragment.getActivity();
        InputMethodManager inputMethodManager = (InputMethodManager) (activity != null ? activity.getSystemService("input_method") : null);
        if (inputMethodManager != null) {
            try {
                inputMethodManager.toggleSoftInput(2, 0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final View E2(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66859112")) {
            return (View) iSurgeon.surgeon$dispatch("-66859112", new Object[]{this, Integer.valueOf(i)});
        }
        if (this.p == null) {
            this.p = new HashMap();
        }
        View view = (View) this.p.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewFindViewById = view2.findViewById(i);
        this.p.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002690538")) {
            iSurgeon.surgeon$dispatch("1002690538", new Object[]{this});
        } else {
            this.m.removeMessages(this.g);
        }
    }

    @NotNull
    public final b J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199784109")) {
            return (b) iSurgeon.surgeon$dispatch("-199784109", new Object[]{this});
        }
        b bVar = new b();
        EditTextFocusWithClear editTextFocusWithClearE2 = E2(2131363273);
        i.b(editTextFocusWithClearE2, "et_auto_complete_query");
        Editable text = editTextFocusWithClearE2.getText();
        if (text != null) {
            bVar.c(text.toString());
        }
        j jVar = this.l;
        if (jVar != null) {
            bVar.d(jVar.getItemCount());
            return bVar;
        }
        i.o("adapter");
        throw null;
    }

    public final boolean K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998065770")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-998065770", new Object[]{this})).booleanValue();
        }
        JSONObject jSONObject = this.c;
        return i.a(jSONObject != null ? jSONObject.getString("bizType") : null, "searchCityAndCode");
    }

    public final void L2(@Nullable ShippingAddressSelectV2Activity.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083063882")) {
            iSurgeon.surgeon$dispatch("1083063882", new Object[]{this, bVar});
        } else {
            this.f = bVar;
        }
    }

    public final void M2(Status status) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269686300")) {
            iSurgeon.surgeon$dispatch("-269686300", new Object[]{this, status});
            return;
        }
        int i = hc0.b.a[status.ordinal()];
        if (i == 1) {
            View view = this.a;
            if (view == null) {
                i.o("loadingErrorView");
                throw null;
            }
            view.setVisibility(8);
            View viewE2 = E2(2131364822);
            i.b(viewE2, "ll_search_loading");
            viewE2.setVisibility(8);
            RecyclerView recyclerViewE2 = E2(2131366167);
            i.b(recyclerViewE2, "rv_search_result");
            recyclerViewE2.setVisibility(8);
            return;
        }
        if (i == 2) {
            View view2 = this.a;
            if (view2 == null) {
                i.o("loadingErrorView");
                throw null;
            }
            view2.setVisibility(8);
            View viewE3 = E2(2131364822);
            i.b(viewE3, "ll_search_loading");
            viewE3.setVisibility(0);
            RecyclerView recyclerViewE3 = E2(2131366167);
            i.b(recyclerViewE3, "rv_search_result");
            recyclerViewE3.setVisibility(8);
            return;
        }
        if (i == 3) {
            View view3 = this.a;
            if (view3 == null) {
                i.o("loadingErrorView");
                throw null;
            }
            view3.setVisibility(8);
            View viewE4 = E2(2131364822);
            i.b(viewE4, "ll_search_loading");
            viewE4.setVisibility(8);
            RecyclerView recyclerViewE4 = E2(2131366167);
            i.b(recyclerViewE4, "rv_search_result");
            recyclerViewE4.setVisibility(0);
            return;
        }
        if (i != 4) {
            return;
        }
        View view4 = this.a;
        if (view4 == null) {
            i.o("loadingErrorView");
            throw null;
        }
        view4.setVisibility(0);
        View viewE5 = E2(2131364822);
        i.b(viewE5, "ll_search_loading");
        viewE5.setVisibility(8);
        RecyclerView recyclerViewE5 = E2(2131366167);
        i.b(recyclerViewE5, "rv_search_result");
        recyclerViewE5.setVisibility(8);
    }

    public final void N2(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-963435923")) {
            iSurgeon.surgeon$dispatch("-963435923", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            ((TextView) E2(2131367861)).setText(2131890793);
            return;
        }
        if (E2(2131363273) != null) {
            EditTextFocusWithClear editTextFocusWithClearE2 = E2(2131363273);
            i.b(editTextFocusWithClearE2, "et_auto_complete_query");
            Editable text = editTextFocusWithClearE2.getText();
            if (!TextUtils.isEmpty(text)) {
                if (text == null) {
                    i.m();
                    throw null;
                }
                if (w.X(text).length() > 0 && w.X(text).length() < this.j) {
                    ((TextView) E2(2131367861)).setText(2131890791);
                    return;
                }
            }
            ((TextView) E2(2131367861)).setText(2131890794);
        }
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769012715")) {
            iSurgeon.surgeon$dispatch("-769012715", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-327622217")) {
            iSurgeon2.surgeon$dispatch("-327622217", new Object[]{this});
            return;
        }
        j jVar = new j();
        this.l = jVar;
        jVar.q(new hc0.c(this));
        RecyclerView recyclerViewE2 = E2(2131366167);
        i.b(recyclerViewE2, "rv_search_result");
        j jVar2 = this.l;
        if (jVar2 == null) {
            i.o("adapter");
            throw null;
        }
        recyclerViewE2.setAdapter(jVar2);
        RecyclerView recyclerViewE3 = E2(2131366167);
        i.b(recyclerViewE3, "rv_search_result");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            i.m();
            throw null;
        }
        recyclerViewE3.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        M2(Status.INIT);
        String string = getResources().getString(2131890787);
        i.b(string, "resources.getString(R.st…vey_entrance_title_begin)");
        String string2 = getResources().getString(2131890788);
        i.b(string2, "resources.getString(R.st…urvey_entrance_title_end)");
        String string3 = getResources().getString(2131890795);
        i.b(string3, "resources.getString(R.st…dress_v2_header_tip_link)");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            TextView textView = (TextView) E2(2131367862);
            i.b(textView, "tv_search_header_tip");
            textView.setVisibility(8);
            return;
        }
        try {
            SpannableString spannableString = new SpannableString(string.concat(string2));
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#2277FF")), string.length(), string.length() + string2.length(), 33);
            ((TextView) E2(2131367862)).setText(spannableString);
            ((TextView) E2(2131367862)).setOnClickListener(new hc0.d(this, string3));
            TextView textView2 = (TextView) E2(2131367862);
            i.b(textView2, "tv_search_header_tip");
            textView2.setVisibility(0);
        } catch (Exception e2) {
            l.d("ShippingAddressSelectActivity", e2, new Object[0]);
        }
        N2(false);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    public final void onBusinessResultImpl(@Nullable BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018604538")) {
            iSurgeon.surgeon$dispatch("-1018604538", new Object[]{this, businessResult});
            return;
        }
        super.onBusinessResultImpl(businessResult);
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.id) : null;
        if (numValueOf != null && numValueOf.intValue() == this.i) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1354835127")) {
                iSurgeon2.surgeon$dispatch("1354835127", new Object[]{this, businessResult});
                return;
            }
            int i = businessResult.mResultCode;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                M2(Status.ERROR);
                return;
            }
            M2(Status.SUC);
            Object data = businessResult.getData();
            if (!(data instanceof AreaSearchResult)) {
                data = null;
            }
            AreaSearchResult areaSearchResult = (AreaSearchResult) data;
            ArrayList arrayList = new ArrayList();
            if (areaSearchResult == null) {
                N2(true);
                kotlin.l lVar = kotlin.l.a;
            } else if (areaSearchResult.getResult() == null) {
                N2(true);
            } else {
                List<AreaSearchItem> result = areaSearchResult.getResult();
                if (result == null) {
                    i.m();
                    throw null;
                }
                if (result.isEmpty()) {
                    N2(true);
                } else {
                    List<AreaSearchItem> result2 = areaSearchResult.getResult();
                    if (result2 != null) {
                        boolean zK2 = K2();
                        Iterator<AreaSearchItem> it = result2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(hc0.i.a.a(it.next(), zK2));
                        }
                        N2(false);
                    }
                }
            }
            j jVar = this.l;
            if (jVar != null) {
                jVar.p(arrayList);
            } else {
                i.o("adapter");
                throw null;
            }
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1158542882")) {
            iSurgeon.surgeon$dispatch("-1158542882", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.d = arguments != null ? arguments.getString("key_countrycode") : null;
        Bundle arguments2 = getArguments();
        this.e = arguments2 != null ? arguments2.getString("key_target_language") : null;
        Bundle arguments3 = getArguments();
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("EXTRA_PARAM_JSON_OBJECT") : null;
        this.c = (JSONObject) (serializable instanceof JSONObject ? serializable : null);
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777869082")) {
            return (View) iSurgeon.surgeon$dispatch("-1777869082", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.g(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559001, viewGroup, false);
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820289890")) {
            iSurgeon.surgeon$dispatch("-820289890", new Object[]{this});
        } else {
            super.onDestroy();
            I2();
        }
    }

    public final void onDestroyView() {
        super.onDestroyView();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719945286")) {
            iSurgeon.surgeon$dispatch("-719945286", new Object[]{this});
            return;
        }
        HashMap map = this.p;
        if (map != null) {
            map.clear();
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1830173431")) {
            iSurgeon.surgeon$dispatch("1830173431", new Object[]{this, view, bundle});
            return;
        }
        i.g(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(2131364735);
        i.b(viewFindViewById, "view.findViewById(R.id.ll_loading_error)");
        this.a = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362506);
        i.b(viewFindViewById2, "view.findViewById(R.id.btn_error_retry)");
        this.b = viewFindViewById2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1241005644")) {
            iSurgeon2.surgeon$dispatch("-1241005644", new Object[]{this});
            return;
        }
        if (K2()) {
            TextView textView = (TextView) E2(2131367145);
            i.b(textView, "tv_cancel_search");
            textView.setVisibility(8);
        } else {
            TextView textView2 = (TextView) E2(2131367145);
            i.b(textView2, "tv_cancel_search");
            textView2.setVisibility(0);
        }
        ((TextView) E2(2131367145)).setOnClickListener(new hc0.e(this));
        E2(2131363273).addTextChangedListener(this.n);
        E2(2131363273).setOnEditorActionListener(this.o);
        View view2 = this.b;
        if (view2 == null) {
            i.o("tvRetryView");
            throw null;
        }
        view2.setOnClickListener(new f(this));
        this.m.postDelayed(new g(this), 100L);
    }
}
