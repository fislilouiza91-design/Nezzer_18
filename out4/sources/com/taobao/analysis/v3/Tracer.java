package com.taobao.analysis.v3;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.analysis.util.Switcher;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.propagation.Format;
import com.taobao.opentracing.api.propagation.TextMapAdapter;
import com.taobao.opentracing.api.tag.Tag;
import com.taobao.opentracing.impl.OTSpan;
import com.taobao.opentracing.impl.OTTracer;
import com.taobao.tao.log.logger.SpanLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Tracer extends OTTracer implements FalcoTracer {
    private static final boolean DEFAULT_V3_ENABLE = false;
    public static final String KEY_METRICS_SCENE_LIST = "fulltrace_v3_scene_ut_whitelist";
    public static final String KEY_MODULE_LIST = "fulltrace_v3_module_whitelist";
    public static final String KEY_SCENE_LIST = "fulltrace_v3_scene_whitelist";
    public static final String KEY_V3_ENABLE = "fulltrace_v3_enable";
    private static final String TAG = "falco.Tracer";
    private CopyOnWriteArrayList<String> allowMetricsList;
    private boolean isFullTraceV3Enable;
    private volatile boolean isInitialized;
    private FalcoMetrics metrics;
    private MetricsFactory metricsFactory;
    private CopyOnWriteArrayList<String> moduleWhiteList;
    private CopyOnWriteArrayList<String> sceneWhiteList;

    public static class Holder {
        private static final Tracer INSTANCE = new Tracer();

        private Holder() {
        }
    }

    public class OTSpanBuilder extends OTTracer.OTSpanBuilder implements FalcoTracer.FalcoSpanBuilder {
        String module;
        String scene;

        public OTSpanBuilder(String str, String str2) {
            super(Tracer.this, str2);
            this.scene = str2;
            this.module = str;
        }

        private void checkScopeActiveSpan() {
            if (!getReferences().isEmpty() || isIgnoreActiveSpan() || Tracer.this.m114scopeManager().m107activeSpan() == null) {
                return;
            }
            m116asChildOf((Span) Tracer.this.m114scopeManager().m107activeSpan());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoAbilitySpan startAbilitySpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new AbilitySpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoBusinessSpan startBusinessSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new BusinessSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoContainerSpan startContainerSpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new ContainerSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public FalcoNetworkAbilitySpan startNetworkAbilitySpan() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new NetworkAbilitySpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences());
        }

        /* JADX INFO: renamed from: withTag, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ com.taobao.opentracing.api.Tracer.SpanBuilder m121withTag(Tag tag, Object obj) {
            return withTag((Tag<Object>) tag, obj);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: addReference, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m115addReference(String str, SpanContext spanContext) {
            return (FalcoTracer.FalcoSpanBuilder) super.addReference(str, spanContext);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: ignoreActiveSpan, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m118ignoreActiveSpan() {
            return (FalcoTracer.FalcoSpanBuilder) super.ignoreActiveSpan();
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: start, reason: merged with bridge method [inline-methods] */
        public FalcoSpan m119start() {
            long startTimeMicroseconds = getStartTimeMicroseconds();
            if (getStartTimeMicroseconds() <= 0) {
                startTimeMicroseconds = OTSpan.nowMicros();
            }
            checkScopeActiveSpan();
            return new FalcoSpanImpl(Tracer.this, this.scene, this.module, startTimeMicroseconds, getTags(), getReferences(), "");
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: withStartTimestamp, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m120withStartTimestamp(long j) {
            return (FalcoTracer.FalcoSpanBuilder) super.withStartTimestamp(j);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: asChildOf, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m116asChildOf(Span span) {
            return (FalcoTracer.FalcoSpanBuilder) super.asChildOf(span);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: asChildOf, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m117asChildOf(SpanContext spanContext) {
            return (FalcoTracer.FalcoSpanBuilder) super.asChildOf(spanContext);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        public <T> FalcoTracer.FalcoSpanBuilder withTag(Tag<T> tag, T t) {
            return (FalcoTracer.FalcoSpanBuilder) super.withTag(tag, t);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: withTag, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m122withTag(String str, Number number) {
            return (FalcoTracer.FalcoSpanBuilder) super.withTag(str, number);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: withTag, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m123withTag(String str, String str2) {
            return (FalcoTracer.FalcoSpanBuilder) super.withTag(str, str2);
        }

        @Override // com.taobao.analysis.v3.FalcoTracer.FalcoSpanBuilder
        /* JADX INFO: renamed from: withTag, reason: merged with bridge method [inline-methods] */
        public FalcoTracer.FalcoSpanBuilder m124withTag(String str, boolean z) {
            return (FalcoTracer.FalcoSpanBuilder) super.withTag(str, z);
        }
    }

    public static Tracer getInstance() {
        return Holder.INSTANCE;
    }

    private CopyOnWriteArrayList<String> parseString(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArray.getString(i);
                    if (!string.isEmpty()) {
                        copyOnWriteArrayList.add(string);
                    }
                }
            } catch (Exception e) {
                ALog.d(TAG, "parse failed", (String) null, e, new Object[0]);
            }
        }
        return copyOnWriteArrayList;
    }

    public void addModuleInWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.moduleWhiteList.add(str);
    }

    public void addSceneInWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.sceneWhiteList.add(str);
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public FalcoTracer.FalcoSpanBuilder buildSpan(String str, String str2) {
        return new OTSpanBuilder(str, str2);
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public void disableUTReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.allowMetricsList.remove(str);
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public SpanContext extractMapToContext(Map<String, String> map) {
        return extract(Format.Builtin.TEXT_MAP, new TextMapAdapter(map));
    }

    public void init() {
        init(FalcoGlobal.retrieveContext());
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public Map<String, String> injectContextToMap(SpanContext spanContext) {
        HashMap map = new HashMap();
        inject(spanContext, Format.Builtin.TEXT_MAP, new TextMapAdapter(map));
        return map;
    }

    public boolean isAllowMetricsReport(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.allowMetricsList.contains(str);
    }

    public boolean isInModuleWhiteList(String str) {
        if (TextUtils.isEmpty(str) || this.moduleWhiteList.size() <= 0) {
            return false;
        }
        return this.moduleWhiteList.contains(str);
    }

    public boolean isInSceneWhiteList(String str) {
        if (TextUtils.isEmpty(str) || this.sceneWhiteList.size() <= 0) {
            return false;
        }
        return this.sceneWhiteList.contains(str);
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public FalcoMetrics metrics() {
        return this.metrics;
    }

    public MetricsFactory metricsFactory() {
        return this.metricsFactory;
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    public void registerMetrics(FalcoMetrics falcoMetrics) {
        this.metrics = falcoMetrics;
    }

    public void removeFullTraceV3EnableConfig() {
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null) {
            PreferenceManager.getDefaultSharedPreferences(contextRetrieveContext).edit().remove(KEY_V3_ENABLE).apply();
        }
    }

    public void setMetricsSceneWhiteList(String str) {
        this.allowMetricsList.addAll(parseString(str));
    }

    public void setModuleWhiteList(String str) {
        this.moduleWhiteList.addAll(parseString(str));
    }

    public void setSceneWhiteList(String str) {
        this.sceneWhiteList.addAll(parseString(str));
    }

    public void updateFullTraceV3EnableConfig(boolean z) {
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null) {
            PreferenceManager.getDefaultSharedPreferences(contextRetrieveContext).edit().putBoolean(KEY_V3_ENABLE, z).apply();
        }
    }

    public void updateWhiteListConfig(String str, String str2) {
        Context contextRetrieveContext;
        if (TextUtils.isEmpty(str) || (contextRetrieveContext = FalcoGlobal.retrieveContext()) == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(contextRetrieveContext).edit();
        if (TextUtils.isEmpty(str2)) {
            editorEdit.remove(str).apply();
        } else {
            editorEdit.putString(str, str2).apply();
        }
    }

    private Tracer() {
        super(new FalcoScopeManagerImpl());
        this.isFullTraceV3Enable = false;
        this.isInitialized = false;
        this.moduleWhiteList = new CopyOnWriteArrayList<>();
        this.sceneWhiteList = new CopyOnWriteArrayList<>();
        this.allowMetricsList = new CopyOnWriteArrayList<>();
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    /* JADX INFO: renamed from: activateSpan, reason: merged with bridge method [inline-methods] */
    public FalcoScope m112activateSpan(Span span) {
        return (FalcoScope) super.activateSpan(span);
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    /* JADX INFO: renamed from: activeSpan, reason: merged with bridge method [inline-methods] */
    public FalcoSpan m113activeSpan() {
        return (FalcoSpan) super.activeSpan();
    }

    public synchronized void init(Context context) {
        if (this.isInitialized) {
            return;
        }
        if (context == null) {
            return;
        }
        FalcoGlobal.setContext(context);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        boolean z = defaultSharedPreferences.getBoolean(KEY_V3_ENABLE, false);
        this.isFullTraceV3Enable = z;
        if (!z && !Switcher.isLocalFullTraceV3Enable()) {
            ALog.e(TAG, "full trace v3 close.", (String) null, new Object[0]);
            return;
        }
        FalcoGlobalTracer.setTracerDelegate(this);
        try {
            registerLogger(new SpanLogger());
        } catch (Throwable unused) {
            ALog.e(TAG, "[registerLogger]error", (String) null, new Object[0]);
        }
        this.metricsFactory = new MetricsFactory(this);
        registerMetrics(new DefaultFalcoMetricsImpl());
        this.moduleWhiteList.addAll(parseString(defaultSharedPreferences.getString(KEY_MODULE_LIST, null)));
        this.sceneWhiteList.addAll(parseString(defaultSharedPreferences.getString(KEY_SCENE_LIST, null)));
        this.allowMetricsList.addAll(parseString(defaultSharedPreferences.getString(KEY_METRICS_SCENE_LIST, null)));
        this.isInitialized = true;
    }

    @Override // com.taobao.analysis.v3.FalcoTracer
    /* JADX INFO: renamed from: scopeManager, reason: merged with bridge method [inline-methods] */
    public FalcoScopeManager m114scopeManager() {
        return (FalcoScopeManager) super.scopeManager();
    }
}
