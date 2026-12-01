package p5;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.q;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import q5.f;
import q5.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15265a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f15267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f15268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q5.d f15269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q5.c f15270f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q5.a f15272h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Stack<AHEWidgetNode> f15271g = new Stack<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15273i = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f15266b = new f();

    public a() {
        f fVar = new f();
        this.f15267c = fVar;
        q5.d dVar = new q5.d();
        dVar.f15412b = new Stack<>();
        dVar.f15413c = fVar;
        this.f15269e = dVar;
        this.f15268d = new g();
        q5.c cVar = new q5.c();
        cVar.f15410b = fVar;
        this.f15270f = cVar;
        new Stack();
        new HashMap();
        this.f15272h = new q5.a();
    }

    public final void a(AHEWidgetNode aHEWidgetNode, long j10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-197412134")) {
            iSurgeon.surgeon$dispatch("-197412134", new Object[]{this, aHEWidgetNode, Long.valueOf(j10), Boolean.valueOf(z10)});
        } else {
            if (!z10 || aHEWidgetNode == null) {
                return;
            }
            aHEWidgetNode.addNodeCSSConstPropertyID(j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0260 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0268 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x027d A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0285 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0299 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a1 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x02b0 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02b8 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02c7 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:124:0x0302 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x030a A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x031a A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0322 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0332 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x033a A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x034a A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0386 A[Catch: Exception -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x038d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0397  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a1 A[Catch: Exception -> 0x03d5, TryCatch #4 {Exception -> 0x03d5, blocks: (B:198:0x0494, B:145:0x037b, B:151:0x038f, B:154:0x0399, B:156:0x03a1, B:158:0x03a7, B:162:0x03d7, B:164:0x03e7, B:166:0x03ed, B:168:0x03fa, B:170:0x0400, B:171:0x0403, B:174:0x0419, B:175:0x0421, B:178:0x0429, B:180:0x042f, B:183:0x0435, B:185:0x0441, B:187:0x0449, B:189:0x0478, B:192:0x0484), top: B:228:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03d7 A[Catch: Exception -> 0x03d5, TryCatch #4 {Exception -> 0x03d5, blocks: (B:198:0x0494, B:145:0x037b, B:151:0x038f, B:154:0x0399, B:156:0x03a1, B:158:0x03a7, B:162:0x03d7, B:164:0x03e7, B:166:0x03ed, B:168:0x03fa, B:170:0x0400, B:171:0x0403, B:174:0x0419, B:175:0x0421, B:178:0x0429, B:180:0x042f, B:183:0x0435, B:185:0x0441, B:187:0x0449, B:189:0x0478, B:192:0x0484), top: B:228:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0417  */
    /* JADX WARN: Code duplicated, block: B:183:0x0435 A[Catch: Exception -> 0x03d5, TryCatch #4 {Exception -> 0x03d5, blocks: (B:198:0x0494, B:145:0x037b, B:151:0x038f, B:154:0x0399, B:156:0x03a1, B:158:0x03a7, B:162:0x03d7, B:164:0x03e7, B:166:0x03ed, B:168:0x03fa, B:170:0x0400, B:171:0x0403, B:174:0x0419, B:175:0x0421, B:178:0x0429, B:180:0x042f, B:183:0x0435, B:185:0x0441, B:187:0x0449, B:189:0x0478, B:192:0x0484), top: B:228:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0441 A[Catch: Exception -> 0x03d5, TryCatch #4 {Exception -> 0x03d5, blocks: (B:198:0x0494, B:145:0x037b, B:151:0x038f, B:154:0x0399, B:156:0x03a1, B:158:0x03a7, B:162:0x03d7, B:164:0x03e7, B:166:0x03ed, B:168:0x03fa, B:170:0x0400, B:171:0x0403, B:174:0x0419, B:175:0x0421, B:178:0x0429, B:180:0x042f, B:183:0x0435, B:185:0x0441, B:187:0x0449, B:189:0x0478, B:192:0x0484), top: B:228:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0478 A[Catch: Exception -> 0x03d5, TryCatch #4 {Exception -> 0x03d5, blocks: (B:198:0x0494, B:145:0x037b, B:151:0x038f, B:154:0x0399, B:156:0x03a1, B:158:0x03a7, B:162:0x03d7, B:164:0x03e7, B:166:0x03ed, B:168:0x03fa, B:170:0x0400, B:171:0x0403, B:174:0x0419, B:175:0x0421, B:178:0x0429, B:180:0x042f, B:183:0x0435, B:185:0x0441, B:187:0x0449, B:189:0x0478, B:192:0x0484), top: B:228:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0481  */
    /* JADX WARN: Code duplicated, block: B:218:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:228:0x037b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x023c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0421 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0123 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0152 A[Catch: Exception -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0159  */
    /* JADX WARN: Code duplicated, block: B:57:0x015c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:61:0x0168  */
    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0170  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:69:0x0178  */
    /* JADX WARN: Code duplicated, block: B:71:0x017c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c A[Catch: Exception -> 0x0070, TRY_ENTER, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x019e A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a7 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01bb A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0211 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0219 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0053, B:200:0x049a, B:205:0x04a6, B:214:0x04d3, B:20:0x0078, B:22:0x0080, B:24:0x0095, B:27:0x00a3, B:42:0x00f3, B:44:0x00f8, B:46:0x00fe, B:47:0x0123, B:48:0x0146, B:52:0x0152, B:135:0x0352, B:77:0x018c, B:79:0x019e, B:81:0x01a7, B:83:0x01b4, B:84:0x01bb, B:93:0x01df, B:95:0x0211, B:88:0x01d2, B:90:0x01d8, B:96:0x0219, B:105:0x023c, B:107:0x0260, B:100:0x022f, B:102:0x0235, B:108:0x0268, B:110:0x027d, B:111:0x0285, B:113:0x0299, B:114:0x02a1, B:116:0x02b0, B:117:0x02b8, B:119:0x02c7, B:121:0x02d1, B:124:0x0302, B:125:0x0305, B:126:0x030a, B:128:0x031a, B:129:0x0322, B:131:0x0332, B:132:0x033a, B:134:0x034a, B:136:0x035f, B:139:0x0369, B:141:0x036f, B:148:0x0386, B:36:0x00c0, B:38:0x00c6, B:40:0x00cb, B:97:0x0225, B:85:0x01c8), top: B:221:0x0053, inners: #1, #6 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0123, please report this as an issue */
    public AHEWidgetNode b(q5.b bVar, AHERuntimeContext aHERuntimeContext, Context context, boolean z10) {
        AHEWidgetNode aHEWidgetNode;
        AHEWidgetNode aHEWidgetNodeBuild;
        boolean z11;
        byte bD;
        int i10;
        byte bD2;
        int i11;
        q5.d dVar;
        byte bD3;
        int i12;
        char c10;
        long jG;
        long jG2;
        o4.g gVarA;
        short sH;
        long jG3;
        long jG4;
        long jG5;
        int i13;
        o4.g gVarA2;
        short sH2;
        int i14;
        Stack<AHEWidgetNode> stack;
        byte b10;
        long jG6;
        int iF;
        long jG7;
        long jG8;
        int i15;
        long jG9;
        double dE;
        f fVar;
        long jG10;
        long jG11;
        String strA;
        long jG12;
        int iF2;
        long jG13;
        int iB;
        long jG14;
        int iC;
        long jG15;
        JSONArray array;
        long jG16;
        long jG17;
        JSONObject object;
        Stack<AHEWidgetNode> stack2;
        long jG18;
        int iF3;
        long jG19;
        int iO;
        AHEWidgetNode aHEWidgetNode2;
        a aVar = this;
        AHERuntimeContext aHERuntimeContext2 = aHERuntimeContext;
        Context context2 = context;
        char c11 = 2;
        byte b11 = 1;
        q5.c cVar = aVar.f15270f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851613033")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-851613033", new Object[]{aVar, bVar, aHERuntimeContext2, context2, Boolean.valueOf(z10)});
        }
        if (bVar == null) {
            return null;
        }
        Stack<AHEWidgetNode> stack3 = aVar.f15271g;
        try {
            stack3.clear();
            aVar.f15273i = 1000;
            byte bD4 = bVar.d();
            AHEWidgetNode aHEWidgetNode3 = null;
            char c12 = 0;
            while (true) {
                if (bD4 == 0) {
                    aHEWidgetNode = null;
                    long jG20 = bVar.g();
                    if (aHERuntimeContext2.d0() != null) {
                        u uVarA = l4.c.a(jG20, aHERuntimeContext2);
                        if (uVarA != null) {
                            try {
                                aHEWidgetNodeBuild = uVarA.build(context2);
                                try {
                                    int i16 = aVar.f15273i;
                                    aVar.f15273i = i16 + 1;
                                    aHEWidgetNodeBuild.setAutoId(i16);
                                    aHEWidgetNodeBuild.setAHERuntimeContext(aHERuntimeContext2);
                                    z11 = true;
                                    while (true) {
                                        dVar = aVar.f15269e;
                                        if (i11 < bD2) {
                                            bD3 = bVar.d();
                                            if (bD3 > 0 && aHEWidgetNodeBuild != null && aHEWidgetNodeBuild.getEventHandlersExprNode() == null) {
                                                aHEWidgetNodeBuild.newEventHandlersExprNode(bD3);
                                            }
                                            i12 = 0;
                                            while (i12 < bD3) {
                                                jG = bVar.g();
                                                byte b12 = bD3;
                                                int i17 = i12;
                                                jG2 = bVar.g();
                                                if (aHEWidgetNodeBuild == null) {
                                                    gVarA = dVar.a(jG2);
                                                    if (gVarA == null) {
                                                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70023, "nodeId" + jG20 + " 创建原型树event失败  key " + jG + " value " + jG2));
                                                        return null;
                                                    }
                                                    aHEWidgetNodeBuild.getEventHandlersExprNode().put(jG, gVarA);
                                                }
                                                i12 = i17 + 1;
                                                bD3 = b12;
                                            }
                                            c10 = 1;
                                            aHEWidgetNode3 = aHEWidgetNodeBuild;
                                            c11 = c12;
                                            break;
                                        }
                                        try {
                                            sH = bVar.h();
                                            if (aVar.f15265a >= 1) {
                                                jG3 = bVar.g();
                                            } else {
                                                jG3 = 0;
                                            }
                                            jG4 = bVar.g();
                                            if (jG3 == 0) {
                                                jG3 = jG4;
                                            }
                                            byte b13 = bD2;
                                            jG5 = bVar.g();
                                            if (aHEWidgetNodeBuild == null) {
                                                i13 = i11;
                                            } else {
                                                gVarA2 = dVar.a(jG5);
                                                if (gVarA2 == null) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70022, "nodeId" + jG20 + " 创建原型树expr失败 value" + jG5));
                                                    return null;
                                                }
                                                gVarA2.d(sH);
                                                aHEWidgetNodeBuild.getDataParsersExprNode().put(jG4, gVarA2);
                                                if ((sH & 512) == 512 || cVar.a() == null) {
                                                    i13 = i11;
                                                } else {
                                                    i13 = i11;
                                                    long j10 = jG3;
                                                    if (cVar.a().get(j10) != null) {
                                                        if (aHEWidgetNodeBuild.getEnumMap() == null) {
                                                            aHEWidgetNodeBuild.newEnumMap();
                                                        }
                                                        aHEWidgetNodeBuild.getEnumMap().put(jG4, cVar.a().get(j10));
                                                    }
                                                }
                                            }
                                            i11 = i13 + 1;
                                            aVar = this;
                                            bD2 = b13;
                                        } catch (Exception e10) {
                                            e = e10;
                                            if (AHEngine.y()) {
                                                e.printStackTrace();
                                            }
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70021, n4.a.a(e)));
                                            return aHEWidgetNode;
                                        }
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    if (AHEngine.y()) {
                                        e.printStackTrace();
                                    }
                                    z11 = false;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                aHEWidgetNodeBuild = null;
                            }
                            if (aHEWidgetNode3 != null) {
                                stack3.push(aHEWidgetNode3);
                            }
                            if (!z11) {
                                if (stack3.size() == 0) {
                                    aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70016, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + jG20));
                                    return null;
                                }
                                aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70017, "创建节点失败 !getNodeResult nodeId" + jG20));
                            }
                            bD = bVar.d();
                            i10 = 0;
                            while (i10 < bD) {
                                sH2 = bVar.h();
                                if (sH2 != 1) {
                                    i14 = i10;
                                    stack = stack3;
                                    b10 = bD;
                                    jG6 = bVar.g();
                                    iF = bVar.f();
                                    if (aHEWidgetNodeBuild != null) {
                                        aVar.a(aHEWidgetNodeBuild, jG6, z10);
                                        aHEWidgetNodeBuild.setIntAttribute(jG6, iF);
                                    }
                                } else if (sH2 != 2) {
                                    i15 = i10;
                                    if (sH2 != 4) {
                                        fVar = aVar.f15267c;
                                        i14 = i15;
                                        if (sH2 != 8) {
                                            stack = stack3;
                                            b10 = bD;
                                            jG10 = bVar.g();
                                            jG11 = bVar.g();
                                            if (aHEWidgetNodeBuild != null) {
                                                strA = fVar.a(jG11);
                                                if (TextUtils.isEmpty(strA)) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70018, "nodeId" + jG20 + " value " + jG11));
                                                    return null;
                                                }
                                                if (jG10 != 5734714567980878496L) {
                                                    aVar.a(aHEWidgetNodeBuild, jG10, z10);
                                                }
                                                aHEWidgetNodeBuild.setStringAttribute(jG10, strA);
                                            }
                                        } else if (sH2 != 16) {
                                            stack = stack3;
                                            b10 = bD;
                                            jG12 = bVar.g();
                                            iF2 = bVar.f();
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG12, z10);
                                                aHEWidgetNodeBuild.setIntAttribute(jG12, iF2);
                                            }
                                        } else if (sH2 != 32) {
                                            stack = stack3;
                                            b10 = bD;
                                            jG13 = bVar.g();
                                            iB = o6.d.b((float) bVar.e(), context2);
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG13, z10);
                                                aHEWidgetNodeBuild.setIntAttribute(jG13, iB);
                                            }
                                        } else if (sH2 != 64) {
                                            stack = stack3;
                                            b10 = bD;
                                            jG14 = bVar.g();
                                            iC = o6.d.c(context, (float) bVar.e());
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG14, z10);
                                                aHEWidgetNodeBuild.setIntAttribute(jG14, iC);
                                            }
                                        } else if (sH2 != 128) {
                                            stack = stack3;
                                            b10 = bD;
                                            jG15 = bVar.g();
                                            try {
                                                array = JSON.parseArray(fVar.a(bVar.g()));
                                            } catch (Exception e13) {
                                                if (AHEngine.y()) {
                                                    e13.printStackTrace();
                                                }
                                                array = null;
                                            }
                                            if (array == null) {
                                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70019, "nodeId" + jG20));
                                                return null;
                                            }
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG15, z10);
                                                aHEWidgetNodeBuild.setListAttribute(jG15, array);
                                            }
                                        } else if (sH2 != 256) {
                                            if (sH2 != 512) {
                                                stack2 = stack3;
                                                b10 = bD;
                                                jG18 = bVar.g();
                                                iF3 = bVar.f();
                                                if (aHEWidgetNodeBuild != null) {
                                                    aVar.a(aHEWidgetNodeBuild, jG18, z10);
                                                    aHEWidgetNodeBuild.setIntAttribute(jG18, iF3);
                                                }
                                            } else if (sH2 != 2048) {
                                                stack = stack3;
                                                b10 = bD;
                                            } else {
                                                jG19 = bVar.g();
                                                stack2 = stack3;
                                                b10 = bD;
                                                iO = o6.d.o((float) bVar.e(), context2);
                                                if (aHEWidgetNodeBuild != null) {
                                                    aVar.a(aHEWidgetNodeBuild, jG19, z10);
                                                    aHEWidgetNodeBuild.setIntAttribute(jG19, iO);
                                                }
                                            }
                                            stack = stack2;
                                        } else {
                                            Stack<AHEWidgetNode> stack4 = stack3;
                                            b10 = bD;
                                            jG16 = bVar.g();
                                            stack = stack4;
                                            jG17 = bVar.g();
                                            try {
                                                object = JSON.parseObject(fVar.a(jG17));
                                            } catch (Exception e14) {
                                                if (AHEngine.y()) {
                                                    e14.printStackTrace();
                                                }
                                                object = null;
                                            }
                                            if (object == null) {
                                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70020, "nodeId" + jG20 + " key " + jG16 + " value " + jG17));
                                                return null;
                                            }
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG16, z10);
                                                aHEWidgetNodeBuild.setMapAttribute(jG16, object);
                                            }
                                        }
                                    } else {
                                        i14 = i15;
                                        stack = stack3;
                                        b10 = bD;
                                        jG9 = bVar.g();
                                        dE = bVar.e();
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG9, z10);
                                            aHEWidgetNodeBuild.setDoubleAttribute(jG9, dE);
                                        }
                                    }
                                } else {
                                    i14 = i10;
                                    stack = stack3;
                                    b10 = bD;
                                    jG7 = bVar.g();
                                    jG8 = bVar.g();
                                    if (aHEWidgetNodeBuild != null) {
                                        aVar.a(aHEWidgetNodeBuild, jG7, z10);
                                        aHEWidgetNodeBuild.setLongAttribute(jG7, jG8);
                                    }
                                }
                                i10 = i14 + 1;
                                context2 = context;
                                bD = b10;
                                stack3 = stack;
                            }
                            stack3 = stack3;
                            bD2 = bVar.d();
                            if (bD2 > 0 && aHEWidgetNodeBuild != null && aHEWidgetNodeBuild.getDataParsersExprNode() == null) {
                                aHEWidgetNodeBuild.newDataParsersExprNode(bD2);
                                aHEWidgetNodeBuild.setStatFlag(1);
                            }
                            i11 = 0;
                        } else {
                            aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70024, "创建原型树找不到注册的widgetNode nodeId" + jG20));
                            aHEWidgetNodeBuild = null;
                        }
                        z11 = false;
                        if (aHEWidgetNode3 != null) {
                            stack3.push(aHEWidgetNode3);
                        }
                        if (!z11) {
                            if (stack3.size() == 0) {
                                aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70016, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + jG20));
                                return null;
                            }
                            aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70017, "创建节点失败 !getNodeResult nodeId" + jG20));
                        }
                        bD = bVar.d();
                        i10 = 0;
                        while (i10 < bD) {
                            sH2 = bVar.h();
                            if (sH2 != 1) {
                                i14 = i10;
                                stack = stack3;
                                b10 = bD;
                                jG6 = bVar.g();
                                iF = bVar.f();
                                if (aHEWidgetNodeBuild != null) {
                                    aVar.a(aHEWidgetNodeBuild, jG6, z10);
                                    aHEWidgetNodeBuild.setIntAttribute(jG6, iF);
                                }
                            } else if (sH2 != 2) {
                                i15 = i10;
                                if (sH2 != 4) {
                                    fVar = aVar.f15267c;
                                    i14 = i15;
                                    if (sH2 != 8) {
                                        stack = stack3;
                                        b10 = bD;
                                        jG10 = bVar.g();
                                        jG11 = bVar.g();
                                        if (aHEWidgetNodeBuild != null) {
                                            strA = fVar.a(jG11);
                                            if (TextUtils.isEmpty(strA)) {
                                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70018, "nodeId" + jG20 + " value " + jG11));
                                                return null;
                                            }
                                            if (jG10 != 5734714567980878496L) {
                                                aVar.a(aHEWidgetNodeBuild, jG10, z10);
                                            }
                                            aHEWidgetNodeBuild.setStringAttribute(jG10, strA);
                                        }
                                    } else if (sH2 != 16) {
                                        stack = stack3;
                                        b10 = bD;
                                        jG12 = bVar.g();
                                        iF2 = bVar.f();
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG12, z10);
                                            aHEWidgetNodeBuild.setIntAttribute(jG12, iF2);
                                        }
                                    } else if (sH2 != 32) {
                                        stack = stack3;
                                        b10 = bD;
                                        jG13 = bVar.g();
                                        iB = o6.d.b((float) bVar.e(), context2);
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG13, z10);
                                            aHEWidgetNodeBuild.setIntAttribute(jG13, iB);
                                        }
                                    } else if (sH2 != 64) {
                                        stack = stack3;
                                        b10 = bD;
                                        jG14 = bVar.g();
                                        iC = o6.d.c(context, (float) bVar.e());
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG14, z10);
                                            aHEWidgetNodeBuild.setIntAttribute(jG14, iC);
                                        }
                                    } else if (sH2 != 128) {
                                        stack = stack3;
                                        b10 = bD;
                                        jG15 = bVar.g();
                                        array = JSON.parseArray(fVar.a(bVar.g()));
                                        if (array == null) {
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70019, "nodeId" + jG20));
                                            return null;
                                        }
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG15, z10);
                                            aHEWidgetNodeBuild.setListAttribute(jG15, array);
                                        }
                                    } else if (sH2 != 256) {
                                        if (sH2 != 512) {
                                            stack2 = stack3;
                                            b10 = bD;
                                            jG18 = bVar.g();
                                            iF3 = bVar.f();
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG18, z10);
                                                aHEWidgetNodeBuild.setIntAttribute(jG18, iF3);
                                            }
                                        } else if (sH2 != 2048) {
                                            stack = stack3;
                                            b10 = bD;
                                        } else {
                                            jG19 = bVar.g();
                                            stack2 = stack3;
                                            b10 = bD;
                                            iO = o6.d.o((float) bVar.e(), context2);
                                            if (aHEWidgetNodeBuild != null) {
                                                aVar.a(aHEWidgetNodeBuild, jG19, z10);
                                                aHEWidgetNodeBuild.setIntAttribute(jG19, iO);
                                            }
                                        }
                                        stack = stack2;
                                    } else {
                                        Stack<AHEWidgetNode> stack5 = stack3;
                                        b10 = bD;
                                        jG16 = bVar.g();
                                        stack = stack5;
                                        jG17 = bVar.g();
                                        object = JSON.parseObject(fVar.a(jG17));
                                        if (object == null) {
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70020, "nodeId" + jG20 + " key " + jG16 + " value " + jG17));
                                            return null;
                                        }
                                        if (aHEWidgetNodeBuild != null) {
                                            aVar.a(aHEWidgetNodeBuild, jG16, z10);
                                            aHEWidgetNodeBuild.setMapAttribute(jG16, object);
                                        }
                                    }
                                } else {
                                    i14 = i15;
                                    stack = stack3;
                                    b10 = bD;
                                    jG9 = bVar.g();
                                    dE = bVar.e();
                                    if (aHEWidgetNodeBuild != null) {
                                        aVar.a(aHEWidgetNodeBuild, jG9, z10);
                                        aHEWidgetNodeBuild.setDoubleAttribute(jG9, dE);
                                    }
                                }
                            } else {
                                i14 = i10;
                                stack = stack3;
                                b10 = bD;
                                jG7 = bVar.g();
                                jG8 = bVar.g();
                                if (aHEWidgetNodeBuild != null) {
                                    aVar.a(aHEWidgetNodeBuild, jG7, z10);
                                    aHEWidgetNodeBuild.setLongAttribute(jG7, jG8);
                                }
                            }
                            i10 = i14 + 1;
                            context2 = context;
                            bD = b10;
                            stack3 = stack;
                        }
                        stack3 = stack3;
                        bD2 = bVar.d();
                        if (bD2 > 0) {
                            aHEWidgetNodeBuild.newDataParsersExprNode(bD2);
                            aHEWidgetNodeBuild.setStatFlag(1);
                        }
                        i11 = 0;
                        while (true) {
                            dVar = aVar.f15269e;
                            if (i11 < bD2) {
                                bD3 = bVar.d();
                                if (bD3 > 0) {
                                    aHEWidgetNodeBuild.newEventHandlersExprNode(bD3);
                                }
                                i12 = 0;
                                while (i12 < bD3) {
                                    jG = bVar.g();
                                    byte b14 = bD3;
                                    int i18 = i12;
                                    jG2 = bVar.g();
                                    if (aHEWidgetNodeBuild == null) {
                                        gVarA = dVar.a(jG2);
                                        if (gVarA == null) {
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70023, "nodeId" + jG20 + " 创建原型树event失败  key " + jG + " value " + jG2));
                                            return null;
                                        }
                                        aHEWidgetNodeBuild.getEventHandlersExprNode().put(jG, gVarA);
                                    }
                                    i12 = i18 + 1;
                                    bD3 = b14;
                                }
                                c10 = 1;
                                aHEWidgetNode3 = aHEWidgetNodeBuild;
                                c11 = c12;
                                break;
                            }
                            sH = bVar.h();
                            if (aVar.f15265a >= 1) {
                                jG3 = bVar.g();
                            } else {
                                jG3 = 0;
                            }
                            jG4 = bVar.g();
                            if (jG3 == 0) {
                                jG3 = jG4;
                            }
                            byte b15 = bD2;
                            jG5 = bVar.g();
                            if (aHEWidgetNodeBuild == null) {
                                i13 = i11;
                            } else {
                                gVarA2 = dVar.a(jG5);
                                if (gVarA2 == null) {
                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70022, "nodeId" + jG20 + " 创建原型树expr失败 value" + jG5));
                                    return null;
                                }
                                gVarA2.d(sH);
                                aHEWidgetNodeBuild.getDataParsersExprNode().put(jG4, gVarA2);
                                if ((sH & 512) == 512) {
                                    i13 = i11;
                                } else {
                                    i13 = i11;
                                }
                            }
                            i11 = i13 + 1;
                            aVar = this;
                            bD2 = b15;
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (bD4 != b11) {
                        aHEWidgetNode = null;
                        try {
                            b5.a.f("BinaryLoader_TMTEST", "invalidate tag type:" + ((int) bD4));
                        } catch (Exception e15) {
                            e = e15;
                            if (AHEngine.y()) {
                                e.printStackTrace();
                            }
                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70021, n4.a.a(e)));
                            return aHEWidgetNode;
                        }
                    } else {
                        aHEWidgetNode = null;
                        if (stack3.size() > 0) {
                            AHEWidgetNode aHEWidgetNodePop = stack3.pop();
                            aHEWidgetNodePop.addChild(aHEWidgetNode3);
                            aHEWidgetNode3 = aHEWidgetNodePop;
                            c11 = c12;
                        } else {
                            stack3 = stack3;
                            c10 = 1;
                            c11 = 1;
                        }
                    }
                    c10 = 1;
                }
                if (c11 != 0) {
                    if (c10 != c11) {
                        aHEWidgetNode3 = aHEWidgetNode;
                    }
                    if (bVar.c() != this.f15268d.a()) {
                        c11 = 2;
                    }
                    if (c11 == 2) {
                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70015));
                        aHEWidgetNode2 = aHEWidgetNode;
                    } else {
                        aHEWidgetNode2 = aHEWidgetNode3;
                    }
                    if (aHEWidgetNode2 != null && aHEWidgetNode2.getAHERuntimeContext() != null) {
                        aHEWidgetNode2.getAHERuntimeContext().E0(aHEWidgetNode2);
                        aHEWidgetNode2.setLastAutoId(this.f15273i);
                    }
                    return aHEWidgetNode2;
                }
                aVar = this;
                bD4 = bVar.d();
                aHERuntimeContext2 = aHERuntimeContext;
                context2 = context;
                c12 = c11;
                stack3 = stack3;
                c11 = 2;
                b11 = 1;
            }
        } catch (Exception e16) {
            e = e16;
            aHEWidgetNode = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0203  */
    /* JADX WARN: Code duplicated, block: B:55:0x0207  */
    /* JADX WARN: Code duplicated, block: B:58:0x020f  */
    public final AHEWidgetNode c(byte[] bArr, AHERuntimeContext aHERuntimeContext, Context context) {
        q5.b bVar;
        int i10;
        q5.a aVar;
        ArrayList arrayList;
        int i11;
        boolean z10;
        AHEWidgetNode aHEWidgetNodeB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144010786")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("2144010786", new Object[]{this, bArr, aHERuntimeContext, context, Boolean.TRUE});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-458308270");
        q5.a aVar2 = this.f15272h;
        if (zSupport) {
            bVar = (q5.b) iSurgeon2.surgeon$dispatch("-458308270", new Object[]{this, bArr, aHERuntimeContext, Boolean.TRUE, context});
        } else {
            q5.b bVar2 = new q5.b();
            bVar = null;
            if ("AHE".equals(new String(bArr, 0, 3))) {
                bVar2.k(bArr);
                bVar2.j(3);
                if (bVar2.d() != 3) {
                    arrayList = aHERuntimeContext.f().f5156c;
                    i11 = 70002;
                } else {
                    this.f15265a = bVar2.h();
                    short sH = bVar2.h();
                    String str = new String(bVar2.a(), bVar2.c(), (int) sH);
                    bVar2.j(sH);
                    bVar2.l(bVar2.h());
                    int iF = bVar2.f();
                    int iF2 = bVar2.f();
                    int iF3 = bVar2.f();
                    int iF4 = bVar2.f();
                    int iF5 = bVar2.f();
                    int iF6 = bVar2.f();
                    int iF7 = bVar2.f();
                    int iF8 = bVar2.f();
                    int iF9 = bVar2.f();
                    int iF10 = bVar2.f();
                    int iF11 = bVar2.f();
                    int iF12 = bVar2.f();
                    if (bVar2.i(iF)) {
                        i10 = iF;
                        this.f15268d.b(str, iF2, bVar2);
                        if (bVar2.c() != iF3) {
                            ArrayList arrayList2 = aHERuntimeContext.f().f5156c;
                            StringBuilder sbA = q.a(iF3, "string pos error:", "  read pos:");
                            sbA.append(bVar2.c());
                            arrayList2.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70004, sbA.toString()));
                        } else if (!this.f15266b.b(iF4, bVar2, aHERuntimeContext)) {
                            b5.b.a("string loadFromBuffer error!");
                        }
                        if (bVar2.c() != iF5) {
                            ArrayList arrayList3 = aHERuntimeContext.f().f5156c;
                            StringBuilder sbA2 = q.a(iF3, "var string pos error:", "  read pos:");
                            sbA2.append(bVar2.c());
                            arrayList3.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70007, sbA2.toString()));
                        } else if (!this.f15267c.b(iF6, bVar2, aHERuntimeContext)) {
                            b5.b.a("var string loadFromBuffer error!");
                        }
                        if (bVar2.c() != iF7) {
                            ArrayList arrayList4 = aHERuntimeContext.f().f5156c;
                            StringBuilder sbA3 = q.a(iF7, "expr pos error:", "  read pos:");
                            sbA3.append(bVar2.c());
                            arrayList4.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70010, sbA3.toString()));
                        } else if (!this.f15269e.b(iF8, bVar2, aHERuntimeContext)) {
                            b5.b.a("expr loadFromBuffer error!");
                        }
                        if (bVar2.c() != iF9) {
                            StringBuilder sbA4 = q.a(iF7, "enum pos error:", "  read pos:");
                            sbA4.append(bVar2.c());
                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70013, sbA4.toString()));
                        } else if (!this.f15270f.b(iF10, bVar2, aHERuntimeContext)) {
                            b5.b.a("enum loadFromBuffer error!");
                        }
                    } else {
                        i10 = iF;
                        iF12 = iF12;
                        com.ahe.android.hybridengine.q.b("Pipeline", "Pipeline_Stage_Load_Binary", 70014, aHERuntimeContext.f().f5156c);
                    }
                    if (this.f15265a >= 2) {
                        bVar2.i(iF11);
                        aVar = aVar2;
                        aVar.b(iF12, bVar2, aHERuntimeContext);
                    } else {
                        aVar = aVar2;
                    }
                    bVar2.i(i10);
                    bVar = bVar2;
                }
                if (aVar.a() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aHEWidgetNodeB = b(bVar, aHERuntimeContext, context, z10);
                if (aHEWidgetNodeB == null) {
                    b5.b.a("AHEBinaryLoader loadFromBuffer null!");
                }
                if (aHEWidgetNodeB != null && aVar.a() != null) {
                    aHEWidgetNodeB.setCssStyleSheet(aVar.a());
                }
                return aHEWidgetNodeB;
            }
            arrayList = aHERuntimeContext.f().f5156c;
            i11 = 70003;
            com.ahe.android.hybridengine.q.b("Pipeline", "Pipeline_Stage_Load_Binary", i11, arrayList);
        }
        aVar = aVar2;
        if (aVar.a() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aHEWidgetNodeB = b(bVar, aHERuntimeContext, context, z10);
        if (aHEWidgetNodeB == null) {
            b5.b.a("AHEBinaryLoader loadFromBuffer null!");
        }
        if (aHEWidgetNodeB != null) {
            aHEWidgetNodeB.setCssStyleSheet(aVar.a());
        }
        return aHEWidgetNodeB;
    }
}
