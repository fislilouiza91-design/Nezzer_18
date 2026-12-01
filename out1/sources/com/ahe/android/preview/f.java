package com.ahe.android.preview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends RecyclerView.Adapter<i> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONArray f6217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f6218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x0 f6219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AHETemplatePreviewActivity f6220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap<Integer, Integer> f6222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap<String, Integer> f6223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap<Integer, AHETemplateItem> f6224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AHETemplatePreviewActivity.i f6225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f6226j;

    public class a implements x4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // x4.c
        @NonNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1547347445") ? (String) iSurgeon.surgeon$dispatch("1547347445", new Object[]{this}) : AHETemplatePreviewActivity.PREVIEW_AHE;
        }

        @Override // x4.c
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "443547062")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("443547062", new Object[]{this})).booleanValue();
            }
            return true;
        }

        @Override // x4.c
        public final void c() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1367675106")) {
                iSurgeon.surgeon$dispatch("-1367675106", new Object[]{this});
            } else {
                u5.f.f16403a.g("AHE_Snapshot_", "onItemRenderFinish:");
            }
        }

        @Override // x4.c
        public final void d(@Nullable JSONObject jSONObject, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1419753635")) {
                iSurgeon.surgeon$dispatch("-1419753635", new Object[]{this, jSONObject, Boolean.valueOf(z10)});
                return;
            }
            u5.f.f16403a.g("AHE_Snapshot_", "onSnapshotResult:" + jSONObject);
        }
    }

    public static void p(f fVar, View view) {
        FileOutputStream fileOutputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2111569728")) {
            iSurgeon.surgeon$dispatch("-2111569728", new Object[]{fVar, view});
            return;
        }
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        Bitmap bitmap = null;
        try {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                try {
                    view.draw(new Canvas(bitmapCreateBitmap));
                    File fileY = fVar.y();
                    if (fileY == null) {
                        if (bitmapCreateBitmap != null) {
                            bitmapCreateBitmap.recycle();
                            return;
                        }
                        return;
                    }
                    fVar.t(fileY, "temp_", ".png");
                    File file = new File(fileY, "temp_" + fVar.v() + ".png");
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        file.getAbsolutePath();
                        bitmapCreateBitmap.recycle();
                        fileOutputStream.close();
                        return;
                    } catch (Exception unused) {
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = bitmapCreateBitmap;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
                bitmap = bitmapCreateBitmap;
            } catch (Exception unused4) {
                return;
            }
        } catch (Exception unused5) {
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
    }

    public static void q(f fVar, AHERootView aHERootView) {
        AHEWidgetNode expandWidgetNode;
        File fileY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154278425")) {
            iSurgeon.surgeon$dispatch("-1154278425", new Object[]{fVar, aHERootView});
            return;
        }
        if (!AHEngine.y() || aHERootView == null || (expandWidgetNode = aHERootView.getExpandWidgetNode()) == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                JSONObject jSONObjectB = b.b(expandWidgetNode);
                if (jSONObjectB != null && (fileY = fVar.y()) != null) {
                    fVar.t(fileY, "tree_", ".json");
                    File file = new File(fileY, "tree_" + fVar.v() + ".json");
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        fileOutputStream2.write(JSON.toJSONString(jSONObjectB, SerializerFeature.PrettyFormat).getBytes("UTF-8"));
                        fileOutputStream2.flush();
                        file.getAbsolutePath();
                        fileOutputStream2.close();
                    } catch (Throwable unused) {
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Exception unused3) {
        }
    }

    public static View w(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "52268415")) {
            return (View) iSurgeon.surgeon$dispatch("52268415", new Object[]{context});
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
        return frameLayout;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490961612")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1490961612", new Object[]{this})).intValue();
        }
        JSONArray jSONArray = this.f6217a;
        if (jSONArray != null) {
            return jSONArray.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094321189")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1094321189", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        Integer num = this.f6222f.get(Integer.valueOf(i10));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a7 A[Catch: Exception -> 0x0153, TRY_ENTER, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00b9 A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00de A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00ee A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x013d A[Catch: Exception -> 0x0153, TRY_LEAVE, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0159 A[Catch: Exception -> 0x0153, TRY_ENTER, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0164 A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:17:0x00a7, B:19:0x00d0, B:21:0x00de, B:23:0x0103, B:25:0x013d, B:30:0x0159, B:32:0x0164, B:33:0x0171, B:22:0x00ee, B:18:0x00b9), top: B:47:0x00a5 }] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        i iVar;
        f0<AHERootView> f0VarS;
        Map<String, String> mapG;
        AHERootView aHERootView;
        ISurgeon iSurgeon;
        char c10;
        AHERootView aHERootView2;
        ISurgeon iSurgeon2;
        float f10;
        AHETemplatePreviewActivity.i iVar2;
        StaticInfo staticInfo;
        boolean z10 = true;
        i iVar3 = (i) viewHolder;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2007871247")) {
            iSurgeon3.surgeon$dispatch("2007871247", new Object[]{this, iVar3, Integer.valueOf(i10)});
            return;
        }
        if (getItemViewType(i10) == -1) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putAll((JSONObject) this.f6217a.get(i10));
            long jNanoTime = System.nanoTime();
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().a();
            if (Log.isLoggable("AHESnapshotAble", 2)) {
                try {
                    aHERenderOptionsA.o(this.f6226j);
                    f0VarS = this.f6219c.s(this.f6220d, jSONObject, (AHERootView) iVar3.itemView, 0, aHERenderOptionsA);
                    mapG = f0VarS.f5124a.getExpandWidgetNode().getAHERuntimeContext().g();
                    this.f6219c.h().F(f0VarS.f5124a);
                    aHERootView = f0VarS.f5124a;
                    iSurgeon = $surgeonFlag;
                    iVar = iVar3;
                    try {
                        if (InstrumentAPI.support(iSurgeon, "-679876292")) {
                            c10 = 2;
                            iSurgeon.surgeon$dispatch("-679876292", new Object[]{this, aHERootView, 5000L});
                        } else {
                            c10 = 2;
                            new Handler(aHERootView.getContext().getMainLooper()).postDelayed(new g(this, aHERootView), 5000L);
                        }
                        aHERootView2 = f0VarS.f5124a;
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1049341788")) {
                            Object[] objArr = new Object[3];
                            objArr[0] = this;
                            objArr[1] = aHERootView2;
                            objArr[c10] = 5000L;
                            iSurgeon2.surgeon$dispatch("-1049341788", objArr);
                        } else {
                            new Handler(aHERootView2.getContext().getMainLooper()).postDelayed(new h(this, aHERootView2), 5000L);
                        }
                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                        PrintStream printStream = System.out;
                        StringBuilder sb2 = new StringBuilder("测试性能埋点，渲染总时长：");
                        f10 = jNanoTime2 / 1000000.0f;
                        sb2.append(String.valueOf(f10));
                        printStream.println(sb2.toString());
                        System.out.println("测试性能埋点：" + JSON.toJSONString(mapG));
                        if (f0VarS.c()) {
                            f0VarS.a().f5156c.toString();
                            Toast.makeText(this.f6220d, "有报错请查看渲染信息", 1).show();
                        }
                        iVar2 = this.f6225i;
                        if (iVar2 != null) {
                            staticInfo = new StaticInfo();
                            if (f0VarS.c()) {
                                staticInfo.mErrorInfoList = new LinkedList(f0VarS.a().f5156c);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("totalTime", (Object) String.valueOf(f10));
                            jSONObject2.putAll(mapG);
                            staticInfo.trackerData = jSONObject2;
                            iVar2.a(staticInfo);
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    iVar = iVar3;
                }
            } else {
                f0VarS = this.f6219c.s(this.f6220d, jSONObject, (AHERootView) iVar3.itemView, 0, aHERenderOptionsA);
                mapG = f0VarS.f5124a.getExpandWidgetNode().getAHERuntimeContext().g();
                this.f6219c.h().F(f0VarS.f5124a);
                aHERootView = f0VarS.f5124a;
                iSurgeon = $surgeonFlag;
                iVar = iVar3;
                if (InstrumentAPI.support(iSurgeon, "-679876292")) {
                    c10 = 2;
                    iSurgeon.surgeon$dispatch("-679876292", new Object[]{this, aHERootView, 5000L});
                } else {
                    c10 = 2;
                    new Handler(aHERootView.getContext().getMainLooper()).postDelayed(new g(this, aHERootView), 5000L);
                }
                aHERootView2 = f0VarS.f5124a;
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1049341788")) {
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = this;
                    objArr2[1] = aHERootView2;
                    objArr2[c10] = 5000L;
                    iSurgeon2.surgeon$dispatch("-1049341788", objArr2);
                } else {
                    new Handler(aHERootView2.getContext().getMainLooper()).postDelayed(new h(this, aHERootView2), 5000L);
                }
                long jNanoTime3 = System.nanoTime() - jNanoTime;
                PrintStream printStream2 = System.out;
                StringBuilder sb3 = new StringBuilder("测试性能埋点，渲染总时长：");
                f10 = jNanoTime3 / 1000000.0f;
                sb3.append(String.valueOf(f10));
                printStream2.println(sb3.toString());
                System.out.println("测试性能埋点：" + JSON.toJSONString(mapG));
                if (f0VarS.c()) {
                    f0VarS.a().f5156c.toString();
                    Toast.makeText(this.f6220d, "有报错请查看渲染信息", 1).show();
                }
                iVar2 = this.f6225i;
                if (iVar2 != null) {
                    staticInfo = new StaticInfo();
                    if (f0VarS.c()) {
                        staticInfo.mErrorInfoList = new LinkedList(f0VarS.a().f5156c);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("totalTime", (Object) String.valueOf(f10));
                    jSONObject3.putAll(mapG);
                    staticInfo.trackerData = jSONObject3;
                    iVar2.a(staticInfo);
                }
            }
        } catch (Exception unused3) {
            iVar = iVar3;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) iVar.itemView.getLayoutParams();
        String string = this.f6217a.getJSONObject(i10).getJSONObject("template").getString("columnType");
        if (!TextUtils.equals(string, "one") && !TextUtils.isEmpty(string)) {
            z10 = false;
        }
        layoutParams.setFullSpan(z10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        AHERootView aHERootView;
        View viewW;
        x0 x0Var = this.f6219c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698793735")) {
            return (i) iSurgeon.surgeon$dispatch("1698793735", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        if (i10 == -1) {
            viewW = w(viewGroup.getContext());
        } else {
            AHETemplateItem aHETemplateItem = this.f6224h.get(Integer.valueOf(i10));
            if (aHETemplateItem != null) {
                try {
                    f0<AHERootView> f0VarD = x0Var.d(this.f6220d, viewGroup, aHETemplateItem);
                    if (f0VarD == null || (aHERootView = f0VarD.f5124a) == null) {
                        viewW = null;
                    } else {
                        AHERootView aHERootView2 = aHERootView;
                        try {
                            if (x(aHETemplateItem)) {
                                AHERootView aHERootView3 = aHERootView2;
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "1794542068")) {
                                    iSurgeon2.surgeon$dispatch("1794542068", new Object[]{this, aHERootView3});
                                } else {
                                    x0Var.h().R(aHERootView3, new e(this, aHERootView3));
                                }
                            }
                        } catch (Exception unused) {
                        }
                        viewW = aHERootView2;
                    }
                } catch (Exception unused2) {
                }
            } else {
                viewW = null;
            }
        }
        if (viewW == null) {
            viewW = w(viewGroup.getContext());
            Toast.makeText(viewGroup.getContext(), "Preview template failed", 0).show();
        }
        i iVar = new i(viewW);
        ViewGroup.LayoutParams layoutParams = iVar.itemView.getLayoutParams();
        RecyclerView recyclerView = this.f6218b;
        iVar.itemView.setLayoutParams(layoutParams != null ? recyclerView.getLayoutManager().generateLayoutParams(layoutParams) : recyclerView.getLayoutManager().generateDefaultLayoutParams());
        return iVar;
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865142721")) {
            iSurgeon.surgeon$dispatch("865142721", new Object[]{this});
            return;
        }
        for (int i10 = 0; i10 < this.f6217a.size(); i10++) {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            JSONObject jSONObject = (JSONObject) this.f6217a.getJSONObject(i10).get("template");
            if (jSONObject != null) {
                aHETemplateItem.version = Long.parseLong(jSONObject.getString("version"));
                aHETemplateItem.name = jSONObject.getString(WVPluginManager.KEY_NAME);
                aHETemplateItem.templateUrl = jSONObject.getString("url");
                String identifier = aHETemplateItem.getIdentifier();
                HashMap<String, Integer> map = this.f6223g;
                boolean zContainsKey = map.containsKey(identifier);
                HashMap<Integer, Integer> map2 = this.f6222f;
                if (zContainsKey) {
                    map2.put(Integer.valueOf(i10), map.get(identifier));
                } else {
                    AHETemplateItem aHETemplateItemF = this.f6219c.f(aHETemplateItem);
                    if (aHETemplateItemF == null) {
                        map2.put(Integer.valueOf(i10), -1);
                    } else {
                        String identifier2 = aHETemplateItemF.getIdentifier();
                        if (map.containsKey(identifier2)) {
                            map2.put(Integer.valueOf(i10), map.get(identifier2));
                        } else {
                            int i11 = this.f6221e + 1;
                            this.f6221e = i11;
                            map.put(identifier2, Integer.valueOf(i11));
                            this.f6224h.put(Integer.valueOf(this.f6221e), aHETemplateItemF);
                            map2.put(Integer.valueOf(i10), Integer.valueOf(this.f6221e));
                        }
                    }
                }
            }
        }
    }

    public final void t(File file, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717219647")) {
            iSurgeon.surgeon$dispatch("717219647", new Object[]{this, file, str, str2});
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && file2.getName().startsWith(str) && file2.getName().endsWith(str2) && file2.delete()) {
                file2.getName();
            }
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296315238")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1296315238", new Object[]{this})).getClass();
        } else {
            this.f6223g.clear();
        }
    }

    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1855862324") ? (String) iSurgeon.surgeon$dispatch("1855862324", new Object[]{this}) : new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
    }

    public final boolean x(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100832050")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1100832050", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        return aHETemplateItem.getFileVersion() == 30000 || (aHETemplateItem.getFileVersion() != 20000 && ((!TextUtils.isEmpty(aHETemplateItem.templateUrl) && (aHETemplateItem.templateUrl.endsWith(".zip") || aHETemplateItem.templateUrl.contains(".zip"))) || (TextUtils.isEmpty(aHETemplateItem.templateUrl) && aHETemplateItem.version >= 0)));
    }

    public final File y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059850061")) {
            return (File) iSurgeon.surgeon$dispatch("-1059850061", new Object[]{this});
        }
        AHETemplatePreviewActivity aHETemplatePreviewActivity = this.f6220d;
        File externalFilesDir = aHETemplatePreviewActivity.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = aHETemplatePreviewActivity.getFilesDir();
        }
        File file = new File(externalFilesDir, "ahe/tmp");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        file.getAbsolutePath();
        return null;
    }

    public final void z(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997934268")) {
            iSurgeon.surgeon$dispatch("997934268", new Object[]{this, jSONArray});
            return;
        }
        JSONArray jSONArray2 = this.f6217a;
        if (jSONArray2 != null) {
            jSONArray2.clear();
            this.f6217a.addAll(jSONArray);
        } else {
            JSONArray jSONArray3 = new JSONArray();
            this.f6217a = jSONArray3;
            jSONArray3.addAll(jSONArray);
        }
        s();
    }
}
