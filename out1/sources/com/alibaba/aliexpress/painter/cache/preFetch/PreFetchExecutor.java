package com.alibaba.aliexpress.painter.cache.preFetch;

import android.content.SharedPreferences;
import android.util.Log;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.util.m;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.imagestrategy.image.orange_config.OSalePicConfig;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import kotlin.text.d;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;
import ve.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PreFetchExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f7906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f7907c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f7910f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PreFetchExecutor f7905a = new PreFetchExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final e f7908d = f.b(new kv1.a<ScheduledExecutorService>() { // from class: com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor$singleExecutor$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final ScheduledExecutorService invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2038892440") ? (ScheduledExecutorService) iSurgeon.surgeon$dispatch("2038892440", new Object[]{this}) : Executors.newScheduledThreadPool(1);
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ArrayList<String> f7909e = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final e f7911g = f.b(new kv1.a<Integer>() { // from class: com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor$batchSize$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m159invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1858229255") ? (Integer) iSurgeon.surgeon$dispatch("-1858229255", new Object[]{this}) : Integer.valueOf(OSalePicConfig.b.a());
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final e f7912h = f.b(new kv1.a<Long>() { // from class: com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor$fetchDelayTime$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m160invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1162598332") ? (Long) iSurgeon.surgeon$dispatch("1162598332", new Object[]{this}) : Long.valueOf(OSalePicConfig.b.c());
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final e f7913i = f.b(new kv1.a<Long>() { // from class: com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor$FATIGUE_INTERVAL_MS$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m158invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "526422576") ? (Long) iSurgeon.surgeon$dispatch("526422576", new Object[]{this}) : Long.valueOf(OSalePicConfig.b.f() * ((long) 60) * ((long) 1000));
        }
    });

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f7914j = 3000;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/alibaba/aliexpress/painter/cache/preFetch/PreFetchExecutor$FetchState;", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;I)V", "INITIAL", "FETCHING", "DOWNLOADING", "FINISHED", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum FetchState {
        INITIAL,
        FETCHING,
        DOWNLOADING,
        FINISHED
    }

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final FetchState f7915a;

        /* JADX INFO: renamed from: com.alibaba.aliexpress.painter.cache.preFetch.PreFetchExecutor$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0070a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7916a;

            static {
                int[] iArr = new int[FetchState.values().length];
                iArr[FetchState.INITIAL.ordinal()] = 1;
                iArr[FetchState.FETCHING.ordinal()] = 2;
                iArr[FetchState.DOWNLOADING.ordinal()] = 3;
                iArr[FetchState.FINISHED.ordinal()] = 4;
                f7916a = iArr;
            }
        }

        public a(@NotNull FetchState fetchState) {
            i.f(fetchState, "state");
            this.f7915a = fetchState;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1858045251")) {
                iSurgeon.surgeon$dispatch("1858045251", new Object[]{this});
                return;
            }
            int i10 = C0070a.f7916a[this.f7915a.ordinal()];
            if (i10 == 1) {
                PreFetchExecutor.f7905a.k();
                return;
            }
            if (i10 == 2) {
                PreFetchExecutor.a();
            } else if (i10 == 3) {
                PreFetchExecutor.b();
            } else {
                if (i10 != 4) {
                    return;
                }
                PreFetchExecutor.c();
            }
        }
    }

    public static final void a() {
        PreFetchExecutor preFetchExecutor = f7905a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-390643413")) {
            iSurgeon.surgeon$dispatch("-390643413", new Object[]{preFetchExecutor});
            return;
        }
        if (preFetchExecutor.i()) {
            System.out.println("PreFetchExecutor.downloadAndParse() - 开始下载和解析");
            System.out.println(i.l(f7907c, "PreFetchExecutor.s() - fetchUrl: "));
        }
        String strD = OSalePicConfig.b.d();
        i.e(strD, "OSalePicConfig.fetchUrl");
        if (strD.length() != 0) {
            new y3.a(g.n().f16116a, 1).a(b.a(f7907c), null, new com.alibaba.aliexpress.painter.cache.preFetch.a());
            return;
        }
        if (preFetchExecutor.i()) {
            System.out.println("PreFetchExecutor.downloadAndParse() - fetchUrl为空，退出");
        }
        preFetchExecutor.j().execute(new a(FetchState.FINISHED));
    }

    public static final void b() {
        PreFetchExecutor preFetchExecutor = f7905a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603253599")) {
            iSurgeon.surgeon$dispatch("1603253599", new Object[]{preFetchExecutor});
            return;
        }
        boolean zI = preFetchExecutor.i();
        ArrayList<String> arrayList = f7909e;
        if (zI) {
            System.out.println("PreFetchExecutor.downloadFromList() - 开始批次下载");
            System.out.println(i.l(Integer.valueOf(f7910f), "PreFetchExecutor.downloadFromList() - 当前下载计数: "));
            System.out.println(i.l(Integer.valueOf(arrayList.size()), "PreFetchExecutor.downloadFromList() - 总URL数量: "));
            System.out.println(i.l(Integer.valueOf(preFetchExecutor.f()), "PreFetchExecutor.downloadFromList() - 批次大小: "));
        }
        if (f7910f >= arrayList.size()) {
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.downloadFromList() - 所有图片下载完成，切换到FINISHED状态");
            }
            preFetchExecutor.j().execute(new a(FetchState.FINISHED));
            return;
        }
        int iMin = Math.min(preFetchExecutor.f() + f7910f, arrayList.size());
        List<String> listSubList = arrayList.subList(f7910f, iMin);
        i.e(listSubList, "textLines.subList(downloadCount, endIndex)");
        if (preFetchExecutor.i()) {
            System.out.println("PreFetchExecutor.downloadFromList() - 当前批次范围: " + f7910f + " - " + iMin);
            System.out.println(i.l(Integer.valueOf(listSubList.size()), "PreFetchExecutor.downloadFromList() - 当前批次URL数量: "));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-299699101")) {
            iSurgeon2.surgeon$dispatch("-299699101", new Object[]{preFetchExecutor, listSubList});
        } else {
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.preLoad() - 开始预加载图片");
                System.out.println(i.l(Integer.valueOf(listSubList.size()), "PreFetchExecutor.preLoad() - URL数量: "));
                PrintStream printStream = System.out;
                Object[] array = listSubList.toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                printStream.println(i.l(Arrays.toString(array), "PreFetchExecutor.preLoad() - URL数量: "));
            }
            g gVarN = g.n();
            List<String> list = listSubList;
            ArrayList arrayList2 = new ArrayList(s.m(list));
            for (String str : list) {
                RequestParams requestParamsP = RequestParams.p();
                requestParamsP.O0(str);
                requestParamsP.d0(true);
                requestParamsP.E0("preFetch");
                requestParamsP.i0("preFetch");
                requestParamsP.f7944x = true;
                arrayList2.add(requestParamsP);
            }
            gVarN.w(null, arrayList2);
        }
        f7910f = iMin;
        if (preFetchExecutor.i()) {
            System.out.println(i.l(Integer.valueOf(f7910f), "PreFetchExecutor.downloadFromList() - 更新下载计数为: "));
        }
        preFetchExecutor.j().schedule(new a(FetchState.DOWNLOADING), preFetchExecutor.h(), TimeUnit.MILLISECONDS);
    }

    public static final void c() {
        PreFetchExecutor preFetchExecutor = f7905a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484048465")) {
            iSurgeon.surgeon$dispatch("-484048465", new Object[]{preFetchExecutor});
            return;
        }
        try {
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.finishAndCleanup() - 开始清理和完成处理");
                System.out.println(i.l(Integer.valueOf(f7914j), "PreFetchExecutor.finishAndCleanup() - 最大长度限制: "));
            }
            preFetchExecutor.j().shutdown();
            f7910f = 0;
            f7909e.clear();
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.finishAndCleanup() - 清理完成");
                System.out.println("PreFetchExecutor.finishAndCleanup() - 预加载任务完成");
            }
        } catch (Exception e10) {
            if (preFetchExecutor.i()) {
                System.out.println(i.l(e10.getMessage(), "PreFetchExecutor.finishAndCleanup() - 清理过程异常: "));
            }
            e10.printStackTrace();
        }
    }

    public static final void d(byte[] bArr) {
        PreFetchExecutor preFetchExecutor = f7905a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943471262")) {
            iSurgeon.surgeon$dispatch("943471262", new Object[]{preFetchExecutor, bArr});
            return;
        }
        try {
            if (preFetchExecutor.i()) {
                System.out.println("PreFetchExecutor.parseTxtFromBytes() - 开始解析文本数据");
            }
            List<String> listSplit = new Regex("\\r?\\n").split(new String(bArr, d.b), 0);
            ArrayList<String> arrayList = f7909e;
            arrayList.clear();
            for (String str : listSplit) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = w.X(str).toString();
                if (string.length() > 0) {
                    arrayList.add(string);
                }
            }
            if (preFetchExecutor.i()) {
                System.out.println(i.l(Integer.valueOf(arrayList.size()), "PreFetchExecutor.parseTxtFromBytes() - 最终URL列表大小: "));
            }
        } catch (Exception e10) {
            if (preFetchExecutor.i()) {
                System.out.println(i.l(e10.getMessage(), "PreFetchExecutor.parseTxtFromBytes() - 解析异常: "));
            }
            e10.printStackTrace();
        }
    }

    public static final void e() {
        PreFetchExecutor preFetchExecutor = f7905a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23734475")) {
            iSurgeon.surgeon$dispatch("-23734475", new Object[]{preFetchExecutor});
            return;
        }
        SharedPreferences sharedPreferences = g.n().f16116a.getSharedPreferences("prefetch_cache", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (preFetchExecutor.i()) {
            System.out.println(i.l(Long.valueOf(jCurrentTimeMillis), "PreFetchExecutor.updateLastExecutionTime() - 更新执行时间: "));
        }
        sharedPreferences.edit().putLong("last_execution_time", jCurrentTimeMillis).apply();
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1796516509") ? ((Integer) iSurgeon.surgeon$dispatch("1796516509", new Object[]{this})).intValue() : ((Number) f7911g.getValue()).intValue();
    }

    public final long g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206941169") ? ((Long) iSurgeon.surgeon$dispatch("206941169", new Object[]{this})).longValue() : ((Number) f7913i.getValue()).longValue();
    }

    public final long h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-675235613") ? ((Long) iSurgeon.surgeon$dispatch("-675235613", new Object[]{this})).longValue() : ((Number) f7912h.getValue()).longValue();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2081650828") ? ((Boolean) iSurgeon.surgeon$dispatch("2081650828", new Object[]{this})).booleanValue() : Log.isLoggable("PreFetchExecutor", 2);
    }

    public final ScheduledExecutorService j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "586110862") ? (ScheduledExecutorService) iSurgeon.surgeon$dispatch("586110862", new Object[]{this}) : (ScheduledExecutorService) f7908d.getValue();
    }

    public final void k() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-643116193")) {
            iSurgeon.surgeon$dispatch("-643116193", new Object[]{this});
            return;
        }
        OSalePicConfig.a aVar = OSalePicConfig.b;
        if (!aVar.b()) {
            System.out.println("PreFetchExecutor.init() - 开关关闭，退出初始化");
            j().execute(new a(FetchState.FINISHED));
            return;
        }
        if (i()) {
            System.out.println("PreFetchExecutor.init() - 开始初始化");
            System.out.println(i.l(aVar.d(), "PreFetchExecutor.init() - OSalePicConfig.fetchUrl: "));
            System.out.println(i.l(Integer.valueOf(f()), "PreFetchExecutor.init() - OSalePicConfig.batchSize: "));
            System.out.println(i.l(Long.valueOf(h()), "PreFetchExecutor.init() - OSalePicConfig.fetchDelayTime: "));
            System.out.println(i.l(Long.valueOf(g()), "PreFetchExecutor.init() - OSalePicConfig.FATIGUE_INTERVAL_MS: "));
        }
        String strD = aVar.d();
        i.e(strD, "OSalePicConfig.fetchUrl");
        if (strD.length() == 0) {
            if (i()) {
                System.out.println("PreFetchExecutor.init() - fetchUrl为空，退出初始化");
            }
            j().execute(new a(FetchState.FINISHED));
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1904331011")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1904331011", new Object[]{this})).booleanValue();
        } else {
            long j10 = g.n().f16116a.getSharedPreferences("prefetch_cache", 0).getLong("last_execution_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i()) {
                System.out.println(i.l(Long.valueOf(j10), "PreFetchExecutor.isFatigueControlPassed() - lastExecutionTime: "));
                System.out.println(i.l(Long.valueOf(jCurrentTimeMillis), "PreFetchExecutor.isFatigueControlPassed() - currentTime: "));
                System.out.println("PreFetchExecutor.isFatigueControlPassed() - 时间间隔: " + (jCurrentTimeMillis - j10) + "ms");
                System.out.println("PreFetchExecutor.isFatigueControlPassed() - 疲劳间隔阈值: " + g() + "ms");
            }
            if (j10 <= 0 || jCurrentTimeMillis - j10 >= g()) {
                if (i()) {
                    System.out.println("PreFetchExecutor.isFatigueControlPassed() - 疲劳度控制检查通过");
                }
                zBooleanValue = true;
            } else if (i()) {
                System.out.println("PreFetchExecutor.isFatigueControlPassed() - 疲劳度控制生效，跳过执行");
            }
        }
        if (!zBooleanValue) {
            if (i()) {
                System.out.println("PreFetchExecutor.init() - 疲劳度控制检查未通过，跳过本次执行");
            }
            j().execute(new a(FetchState.FINISHED));
        } else {
            f7907c = aVar.d();
            if (i()) {
                System.out.println(i.l(f7907c, "PreFetchExecutor.init() - 初始化完成，fetchUrl: "));
            }
            j().execute(new a(FetchState.FETCHING));
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707062247")) {
            iSurgeon.surgeon$dispatch("-1707062247", new Object[]{this});
            return;
        }
        if (!OSalePicConfig.b.b() || !m.a(g.n().f16116a) || f7906b) {
            System.out.println("PreFetchExecutor.init() - 开关关闭，退出初始化");
        } else {
            f7906b = true;
            j().schedule(new a(FetchState.INITIAL), 5000L, TimeUnit.MILLISECONDS);
        }
    }
}
