package com.ahe.android.preview;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class AHETemplatePreviewActivity extends AppCompatActivity implements d5.g, com.ahe.android.preview.devtools.a.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String PREVIEW_AHE = "preview";
    public static final String PREVIEW_HOTRELOAD_ADD = "wsUrl";
    public static final String PREVIEW_INFO = "previewInfo";
    public static final String PREVIEW_TAG = "AHETemplatePreview";
    private com.ahe.android.preview.f adapter;
    JSONArray array;
    private View closeHotTemplateReplace;
    private int currentLevel;
    x0 engineRouter;
    private com.ahe.android.preview.devtools.a hotReloadServer;
    LinearLayout linearLayout;
    private ProgressBar mProgressBar;
    private TextView mStateView;
    private StaticInfo mStaticInfo;
    private RecyclerView rvMainContainer;
    private boolean canScrollVertical = true;
    private boolean closeHotTemplate = false;
    private HashMap<String, Object> sessionMap = new HashMap<>();

    @Keep
    public interface AHEPreviewInterface extends Serializable {
        void previewEngineDidInitialized(x0 x0Var);
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1391124669")) {
                iSurgeon.surgeon$dispatch("1391124669", new Object[]{this});
                return;
            }
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            aHETemplatePreviewActivity.mProgressBar.setVisibility(0);
            aHETemplatePreviewActivity.mProgressBar.setIndeterminate(false);
            aHETemplatePreviewActivity.mStateView.setText("模版更新中...");
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-416329794")) {
                iSurgeon.surgeon$dispatch("-416329794", new Object[]{this});
                return;
            }
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            aHETemplatePreviewActivity.mProgressBar.setVisibility(8);
            aHETemplatePreviewActivity.mStateView.setText("渲染信息");
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHETemplatePreviewActivity f6181a;

        public c(AHETemplatePreviewActivity aHETemplatePreviewActivity) {
            this.f6181a = aHETemplatePreviewActivity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1385003623")) {
                iSurgeon.surgeon$dispatch("1385003623", new Object[]{this, view});
                return;
            }
            m5.a.b().a();
            Toast.makeText(this.f6181a, "热替换已经关闭", 0).show();
            AHETemplatePreviewActivity.this.closeHotTemplate = true;
        }
    }

    public class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-625100218")) {
                iSurgeon.surgeon$dispatch("-625100218", new Object[]{this, view});
                return;
            }
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            aHETemplatePreviewActivity.finish();
            aHETemplatePreviewActivity.overridePendingTransition(0, 0);
        }
    }

    public class e implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1659763237")) {
                iSurgeon.surgeon$dispatch("1659763237", new Object[]{this, view});
                return;
            }
            Bundle bundle = new Bundle();
            String strA = com.ahe.android.preview.a.f6195c.a();
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            bundle.putSerializable(strA, aHETemplatePreviewActivity.mStaticInfo);
            com.ahe.android.preview.a aVar = new com.ahe.android.preview.a();
            aVar.setArguments(bundle);
            aVar.show(aHETemplatePreviewActivity.getSupportFragmentManager(), "trackDailog");
        }
    }

    public class f implements AHEEngineConfig.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // com.ahe.android.hybridengine.AHEEngineConfig.b
        public final void a(Object obj, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "986917783")) {
                iSurgeon.surgeon$dispatch("986917783", new Object[]{this, str, obj});
            } else {
                AHETemplatePreviewActivity.this.sessionMap.put(str, obj);
            }
        }

        @Override // com.ahe.android.hybridengine.AHEEngineConfig.b
        public final Map<String, Object> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2117991410") ? (Map) iSurgeon.surgeon$dispatch("2117991410", new Object[]{this}) : AHETemplatePreviewActivity.this.sessionMap;
        }
    }

    public class g implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "629041773")) {
                iSurgeon.surgeon$dispatch("629041773", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
                return;
            }
            dialogInterface.dismiss();
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            aHETemplatePreviewActivity.downLoadMockData(aHETemplatePreviewActivity.getIntent().getStringExtra(AHETemplatePreviewActivity.PREVIEW_INFO));
        }
    }

    public class h implements DialogInterface.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1694986066")) {
                iSurgeon.surgeon$dispatch("-1694986066", new Object[]{this, dialogInterface, Integer.valueOf(i10)});
            } else {
                dialogInterface.dismiss();
                AHETemplatePreviewActivity.this.finish();
            }
        }
    }

    public class i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public i() {
        }

        public final void a(StaticInfo staticInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "345224183")) {
                iSurgeon.surgeon$dispatch("345224183", new Object[]{this, staticInfo});
            } else {
                AHETemplatePreviewActivity.this.mStaticInfo = staticInfo;
            }
        }
    }

    public class j extends AsyncTask<String, Void, JSONArray> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6189a;

        public j(String str) {
            this.f6189a = str;
        }

        @Override // android.os.AsyncTask
        public final JSONArray doInBackground(String[] strArr) {
            String[] strArr2 = strArr;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "942248207")) {
                return (JSONArray) iSurgeon.surgeon$dispatch("942248207", new Object[]{this, strArr2});
            }
            try {
                byte[] bArrC = new o5.i().c(strArr2[0]);
                String str = bArrC != null ? new String(bArrC) : null;
                if (str != null) {
                    AHETemplatePreviewActivity.this.log("respnese.body =".concat(str));
                    return JSON.parseArray(str);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(JSONArray jSONArray) {
            JSONArray jSONArray2 = jSONArray;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "715513070")) {
                iSurgeon.surgeon$dispatch("715513070", new Object[]{this, jSONArray2});
                return;
            }
            AHETemplatePreviewActivity aHETemplatePreviewActivity = AHETemplatePreviewActivity.this;
            if (jSONArray2 == null || jSONArray2.size() <= 0) {
                aHETemplatePreviewActivity.showErrorDialog();
            } else {
                aHETemplatePreviewActivity.log("获取mock数据成功");
                JSONObject jSONObject = jSONArray2.getJSONObject(0);
                if (jSONObject.containsKey("dx_canScrollVertical")) {
                    aHETemplatePreviewActivity.canScrollVertical = jSONObject.getBoolean("dx_canScrollVertical").booleanValue();
                }
                aHETemplatePreviewActivity.initEngineRouter(jSONArray2);
                aHETemplatePreviewActivity.gotoImplPreviewInterface(jSONArray2);
                aHETemplatePreviewActivity.refreshUI(jSONArray2);
                aHETemplatePreviewActivity.downLoadTemplate(jSONArray2, this.f6189a);
            }
            aHETemplatePreviewActivity.setState(false);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f6191a;
    }

    private void callMethod(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998746692")) {
            iSurgeon.surgeon$dispatch("-1998746692", new Object[]{this, kVar});
        } else {
            if (kVar == null || TextUtils.isEmpty(kVar.f6191a)) {
                return;
            }
            try {
                Class<?> cls = Class.forName(kVar.f6191a);
                cls.getMethod("previewEngineDidInitialized", x0.class).invoke(cls.newInstance(), this.engineRouter);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downLoadMockData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960997713")) {
            iSurgeon.surgeon$dispatch("1960997713", new Object[]{this, str});
        } else if (AHEngine.y() || u5.f.f16403a.f()) {
            new j(str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
        } else {
            log("downLoadMockData blocked: not in debug mode and preview switch off");
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downLoadTemplate(JSONArray jSONArray, String str) {
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31998445")) {
            iSurgeon.surgeon$dispatch("-31998445", new Object[]{this, jSONArray, str});
            return;
        }
        m5.a.b().a();
        String strExtractBaseUrl = extractBaseUrl(str);
        ArrayList arrayList = new ArrayList(jSONArray.size());
        Iterator<Object> it = jSONArray.iterator();
        AHETemplateItem aHETemplateItemF = null;
        loop0: while (true) {
            z10 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                AHETemplateItem aEHybridTemplate = getAEHybridTemplate((JSONObject) it.next());
                if (aEHybridTemplate != null) {
                    if (strExtractBaseUrl != null && !TextUtils.isEmpty(aEHybridTemplate.templateUrl)) {
                        aEHybridTemplate.templateUrl = replaceUrlHost(aEHybridTemplate.templateUrl, strExtractBaseUrl);
                    }
                    arrayList.add(aEHybridTemplate);
                }
                if (!z10) {
                    aHETemplateItemF = this.engineRouter.f(aEHybridTemplate);
                    if (aHETemplateItemF != null) {
                        z10 = true;
                    }
                }
            }
        }
        log("开始下载模版");
        this.engineRouter.e(arrayList);
        if (z10) {
            if (this.closeHotTemplate) {
                m5.a.b().a();
            } else {
                Toast.makeText(this, "热替换成功", 0).show();
                m5.a.b().d(aHETemplateItemF);
            }
            log("模版已经存在，直接刷新");
            this.adapter.notifyDataSetChanged();
        }
    }

    private static String extractBaseUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287665872")) {
            return (String) iSurgeon.surgeon$dispatch("-287665872", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            URI uriCreate = URI.create(str);
            String scheme = uriCreate.getScheme();
            String host = uriCreate.getHost();
            int port = uriCreate.getPort();
            if (scheme != null && host != null) {
                if (port <= 0) {
                    return scheme + "://" + host;
                }
                return scheme + "://" + host + ":" + port;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static AHETemplateItem getAEHybridTemplate(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167642853")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("167642853", new Object[]{jSONObject});
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        JSONObject jSONObject2 = jSONObject.getJSONObject("template");
        if (jSONObject2 == null) {
            return null;
        }
        aHETemplateItem.name = jSONObject2.getString(WVPluginManager.KEY_NAME);
        aHETemplateItem.version = Long.parseLong(jSONObject2.getString("version"));
        aHETemplateItem.templateUrl = jSONObject2.getString("url");
        return aHETemplateItem;
    }

    private List<k> getPreviewInfoList(JSONArray jSONArray) {
        JSONArray jSONArray2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683033094")) {
            return (List) iSurgeon.surgeon$dispatch("-683033094", new Object[]{this, jSONArray});
        }
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10).getJSONObject("__preview__");
            if (jSONObject != null && (jSONArray2 = jSONObject.getJSONArray("android")) != null) {
                for (int i11 = 0; i11 < jSONArray2.size(); i11++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                    if (jSONObject2 != null) {
                        k kVar = new k();
                        kVar.f6191a = jSONObject2.getString("className");
                        jSONObject2.getString("bundlerPath");
                        arrayList.add(kVar);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoImplPreviewInterface(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133149687")) {
            iSurgeon.surgeon$dispatch("133149687", new Object[]{this, jSONArray});
            return;
        }
        log("开始进行组建注册");
        List<k> previewInfoList = getPreviewInfoList(jSONArray);
        if (previewInfoList == null) {
            return;
        }
        for (int i10 = 0; i10 < previewInfoList.size(); i10++) {
            callMethod(previewInfoList.get(i10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public void initEngineRouter(JSONArray jSONArray) {
        String string;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903568336")) {
            iSurgeon.surgeon$dispatch("1903568336", new Object[]{this, jSONArray});
            return;
        }
        if (jSONArray == null || (jSONObject = jSONArray.getJSONObject(0).getJSONObject("__preview__")) == null) {
            string = PREVIEW_AHE;
        } else {
            string = jSONObject.getString(AHESnapshotModel.KEY_BIZ_TYPE);
            if (TextUtils.isEmpty(string)) {
                string = PREVIEW_AHE;
            }
        }
        x0 x0Var = new x0(new AHEEngineConfig.a(string).f().i().j(new f()).a());
        this.engineRouter = x0Var;
        RecyclerView recyclerView = this.rvMainContainer;
        if (recyclerView != null) {
            x0Var.p(recyclerView);
        }
        this.engineRouter.o(this);
        log("完成engine的初始化 " + this.engineRouter.b());
    }

    private void initRecyclerView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080206511")) {
            iSurgeon.surgeon$dispatch("2080206511", new Object[]{this});
            return;
        }
        this.rvMainContainer.setLayoutManager(new StaggeredGridLayoutManager() { // from class: com.ahe.android.preview.AHETemplatePreviewActivity.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-154642821") ? ((Boolean) iSurgeon2.surgeon$dispatch("-154642821", new Object[]{this})).booleanValue() : AHETemplatePreviewActivity.this.canScrollVertical;
            }
        });
        x0 x0Var = this.engineRouter;
        if (x0Var != null) {
            x0Var.p(this.rvMainContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406967181")) {
            iSurgeon.surgeon$dispatch("1406967181", new Object[]{this, str});
        } else {
            System.currentTimeMillis();
        }
    }

    private void openHotReload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948777685")) {
            iSurgeon.surgeon$dispatch("-1948777685", new Object[]{this});
            return;
        }
        if (AHEngine.y()) {
            try {
                String stringExtra = getIntent().getStringExtra(PREVIEW_HOTRELOAD_ADD);
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                com.ahe.android.preview.devtools.a aVar = new com.ahe.android.preview.devtools.a(stringExtra, this, this);
                this.hotReloadServer = aVar;
                aVar.a();
            } catch (Exception e10) {
                log(ah1.d.a(e10, new StringBuilder("openHotReload exception :")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUI(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469966624")) {
            iSurgeon.surgeon$dispatch("-1469966624", new Object[]{this, jSONArray});
            return;
        }
        log("refreshUI");
        this.array = jSONArray;
        com.ahe.android.preview.f fVar = this.adapter;
        if (fVar != null) {
            fVar.z(jSONArray);
            return;
        }
        RecyclerView recyclerView = this.rvMainContainer;
        x0 x0Var = this.engineRouter;
        i iVar = new i();
        com.ahe.android.preview.f fVar2 = new com.ahe.android.preview.f();
        fVar2.f6221e = 0;
        fVar2.f6222f = new HashMap<>();
        fVar2.f6223g = new HashMap<>(128);
        fVar2.f6224h = new HashMap<>(128);
        fVar2.f6226j = new com.ahe.android.preview.f.a();
        JSONArray jSONArray2 = new JSONArray();
        fVar2.f6217a = jSONArray2;
        jSONArray2.addAll(jSONArray);
        fVar2.f6219c = x0Var;
        fVar2.f6218b = recyclerView;
        fVar2.f6220d = this;
        fVar2.f6225i = iVar;
        fVar2.s();
        this.adapter = fVar2;
        this.rvMainContainer.setAdapter(fVar2);
    }

    private static String replaceUrlHost(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218306540")) {
            return (String) iSurgeon.surgeon$dispatch("218306540", new Object[]{str, str2});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            URI uriCreate = URI.create(str);
            String rawPath = uriCreate.getRawPath();
            String rawQuery = uriCreate.getRawQuery();
            String rawFragment = uriCreate.getRawFragment();
            StringBuilder sb2 = new StringBuilder(str2);
            if (rawPath != null) {
                sb2.append(rawPath);
            }
            if (rawQuery != null) {
                sb2.append(WVUtils.URL_DATA_CHAR);
                sb2.append(rawQuery);
            }
            if (rawFragment != null) {
                sb2.append(Constants.Prefix.COLOR_PREFIX);
                sb2.append(rawFragment);
            }
            return sb2.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-695971040")) {
            iSurgeon.surgeon$dispatch("-695971040", new Object[]{this, Boolean.valueOf(z10)});
        } else if (z10) {
            runOnUiThread(new a());
        } else {
            this.mProgressBar.postDelayed(new b(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328003636")) {
            iSurgeon.surgeon$dispatch("1328003636", new Object[]{this});
            return;
        }
        if (isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("获取mock数据失败，可能是编译器ip地址变化，是否重试？").setTitle("提示");
        builder.setPositiveButton("重试请求", new g());
        builder.setNegativeButton("返回", new h());
        builder.create().show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245502580")) {
            iSurgeon.surgeon$dispatch("-1245502580", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558528);
        log("onCreate");
        overridePendingTransition(0, 0);
        this.currentLevel = com.ahe.android.hybridengine.monitor.c.b().a();
        this.rvMainContainer = (RecyclerView) findViewById(2131366158);
        this.mProgressBar = (ProgressBar) findViewById(2131365555);
        this.mStateView = (TextView) findViewById(2131366769);
        View viewFindViewById = findViewById(2131362813);
        this.closeHotTemplateReplace = viewFindViewById;
        viewFindViewById.setOnClickListener(new c(this));
        this.linearLayout = (LinearLayout) findViewById(2131364556);
        ((TextView) findViewById(2131363119)).setOnClickListener(new d());
        initEngineRouter(null);
        initRecyclerView();
        ArrayAdapter.createFromResource(this, 2130903057, 2131559286).setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.mStateView.setOnClickListener(new e());
        try {
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra(PREVIEW_INFO);
            if (!TextUtils.isEmpty(stringExtra)) {
                log("onCreate info :" + stringExtra);
                downLoadMockData(stringExtra);
            } else if (intent.getData() != null) {
                String host = intent.getData().getHost();
                if (!TextUtils.isEmpty(host)) {
                    if (intent.getData().toString().endsWith("preview.json")) {
                        downLoadMockData(intent.getData().toString());
                    } else {
                        int port = intent.getData().getPort();
                        String scheme = intent.getData().getScheme() != null ? intent.getData().getScheme() : "http";
                        if (port != -1) {
                            str = scheme + "://" + host + ":" + port + "/preview.json";
                        } else {
                            str = scheme + "://" + host + "/preview.json";
                        }
                        downLoadMockData(str);
                    }
                }
            } else {
                finish();
                log("onCreate info isEmpty");
            }
            openHotReload();
        } catch (Throwable th2) {
            finish();
            th2.printStackTrace();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357509068")) {
            iSurgeon.surgeon$dispatch("357509068", new Object[]{this});
            return;
        }
        super.onDestroy();
        log("onDestroy");
        com.ahe.android.hybridengine.monitor.c.b().i(this.currentLevel);
        this.engineRouter.h().B();
        com.ahe.android.preview.devtools.a aVar = this.hotReloadServer;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // com.ahe.android.preview.devtools.a.e
    public void onHotReload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041735616")) {
            iSurgeon.surgeon$dispatch("1041735616", new Object[]{this});
            return;
        }
        String stringExtra = getIntent().getStringExtra(PREVIEW_INFO);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        log(android.taobao.windvane.embed.a.c("onCreate info :", stringExtra));
        downLoadMockData(stringExtra);
        setState(true);
        Toast.makeText(this, CodeInputView.EMPTY_TEXT, 0).show();
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "533088679")) {
            iSurgeon.surgeon$dispatch("533088679", new Object[]{this, intent});
            return;
        }
        super.onNewIntent(intent);
        log("onNewIntent");
        try {
            String stringExtra = intent.getStringExtra(PREVIEW_INFO);
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
                log("onNewIntent info isEmpty");
            } else {
                log("onNewIntent" + stringExtra);
                downLoadMockData(stringExtra);
            }
        } catch (Throwable th2) {
            finish();
            th2.printStackTrace();
        }
    }

    @Override // d5.g
    public void onNotificationListener(d5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206655800")) {
            iSurgeon.surgeon$dispatch("-206655800", new Object[]{this, cVar});
            return;
        }
        if (cVar != null) {
            ArrayList arrayList = cVar.f12780c;
            if (arrayList == null || arrayList.size() <= 0) {
                ArrayList arrayList2 = cVar.f12778a;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    log("收到下载新请求开始刷新" + ((AHETemplateItem) arrayList2.get(0)).toString());
                    AHETemplateItem aHETemplateItem = (AHETemplateItem) arrayList2.get(0);
                    if (this.closeHotTemplate) {
                        m5.a.b().a();
                    } else {
                        Toast.makeText(this, "热替换成功", 0).show();
                        m5.a.b().d(aHETemplateItem);
                    }
                }
            } else if (((d5.f) arrayList.get(0)).f12790c == 1000) {
                this.adapter.u();
                log("收到降级刷新请求开始刷新: " + ((d5.f) arrayList.get(0)).f12790c);
            } else {
                log(" 收到 templateUpdateRequestList: " + ((d5.f) arrayList.get(0)).f12790c);
            }
            refreshUI(this.array);
            this.adapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439052937")) {
            iSurgeon.surgeon$dispatch("-1439052937", new Object[]{this});
        } else {
            super.onResume();
            log("onResume");
        }
    }
}
