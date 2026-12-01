package com.taobao.monitor.impl.data.fps;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.taobao.application.common.IBlockListener;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.thread.LooperObserver;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.util.LimitedQueue;
import com.taobao.monitor.logger.DataLoggerUtils;
import gv.l;
import gv.m;
import gv.n;
import gv.o;
import gv.p;
import gv.q;
import gv.r;
import gv.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@RequiresApi(api = 24)
public class FrameMetricsApi24Impl implements Window.OnFrameMetricsAvailableListener {
    public static final int NANOS_PER_MS = 1000000;
    private static final String TAG = "FrameMetricsApi24";
    private volatile boolean isScrolling;
    private final LimitedQueue<FrameMetrics> mBlockFrameMetricsQueue;
    private final List<Page> mListenPageList;
    private volatile String scrollType;

    public FrameMetricsApi24Impl(@NonNull Page page) {
        ArrayList arrayList = new ArrayList();
        this.mListenPageList = arrayList;
        this.isScrolling = false;
        this.mBlockFrameMetricsQueue = new LimitedQueue<>(5);
        arrayList.add(page);
    }

    private void logFrameDetailData(FrameMetrics frameMetrics) {
        StringBuilder sbA = m0.b.a("是否滑动中(isScrolling) ");
        sbA.append(this.isScrolling);
        sbA.append("\t滑动类型 ");
        sbA.append(this.scrollType);
        sbA.append("\n");
        toFrameMetricsString(sbA, frameMetrics);
        sbA.append("卡顿帧主要原因：");
        sbA.append(reasonTranslate(relatedMainCauses(frameMetrics, r.a(frameMetrics), null)));
        if (Build.VERSION.SDK_INT >= 29) {
            LooperObserver.MsgRecordNode msgRecordNodeFind = LooperObserver.find(v.a(frameMetrics), androidx.emoji2.text.r.a(frameMetrics));
            sbA.append("\n");
            while (msgRecordNodeFind != null) {
                sbA.append(msgRecordNodeFind.toString());
                sbA.append("\n");
                LooperObserver.MsgRecordNode msgRecordNode = msgRecordNodeFind.next;
                msgRecordNodeFind.recycle();
                msgRecordNodeFind = msgRecordNode;
            }
        }
        DataLoggerUtils.log(TAG, "FrameMetrics", sbA.toString());
    }

    private String reasonTranslate(String str) {
        if (TextUtils.isEmpty(str)) {
            return "无法分析出原因";
        }
        str.getClass();
        switch (str) {
            case "ANIMATION":
                return "动画处理耗时过长";
            case "LAYOUT_MEASURE":
                return "layout 和 measure 太慢";
            case "DRAW":
                return "draw 耗时过长";
            case "SYNC":
                return "render线程同步耗时过长";
            case "COMMAND_ISSUE":
                return "向 GPU 发送绘制命令花费的耗时过长";
            case "SWAP_BUFFERS":
                return "交换缓冲队列耗时过长";
            case "INPUT_HANDLING":
                return "输入事件处理耗时过长";
            case "UNKNOWN_DELAY":
                return "主线程卡顿";
            default:
                return "无法分析出原因";
        }
    }

    private String relatedImportantCausesStat(FrameMetrics frameMetrics, long j) {
        long j2 = (long) (j * 0.3d);
        if (l.a(frameMetrics) > j2) {
            return "UNKNOWN_DELAY";
        }
        if (n.a(frameMetrics) > j2) {
            return "INPUT_HANDLING";
        }
        if (m.a(frameMetrics) > j2) {
            return "ANIMATION";
        }
        if (o.a(frameMetrics) > j2) {
            return "LAYOUT_MEASURE";
        }
        if (p.a(frameMetrics) > j2) {
            return "DRAW";
        }
        if (q.a(frameMetrics) > j2) {
            return "SYNC";
        }
        if (frameMetrics.getMetric(6) > j2) {
            return "COMMAND_ISSUE";
        }
        if (frameMetrics.getMetric(7) > j2) {
            return "SWAP_BUFFERS";
        }
        return null;
    }

    private String relatedMainCauses(FrameMetrics frameMetrics, long j, Map<String, Object> map) {
        String str;
        long j2 = j / 2;
        long jA = l.a(frameMetrics);
        long jMax = -1;
        if (jA > j2) {
            jMax = Math.max(-1L, jA);
            str = "UNKNOWN_DELAY";
        } else {
            str = "DEFAULT";
        }
        long jA2 = n.a(frameMetrics);
        if (jA2 > j2) {
            jMax = Math.max(jMax, jA2);
            str = "INPUT_HANDLING";
        }
        long jA3 = m.a(frameMetrics);
        if (jA3 > j2) {
            jMax = Math.max(jMax, jA3);
            str = "ANIMATION";
        }
        long jA4 = o.a(frameMetrics);
        if (jA4 > j2) {
            jMax = Math.max(jMax, jA4);
            str = "LAYOUT_MEASURE";
        }
        long jA5 = p.a(frameMetrics);
        if (jA5 > j2) {
            jMax = Math.max(jMax, jA5);
            str = "DRAW";
        }
        long jA6 = q.a(frameMetrics);
        if (jA6 > j2) {
            jMax = Math.max(jMax, jA6);
            str = "SYNC";
        }
        long metric = frameMetrics.getMetric(6);
        if (metric > j2) {
            jMax = Math.max(jMax, metric);
            str = "COMMAND_ISSUE";
        }
        long metric2 = frameMetrics.getMetric(7);
        if (metric2 > j2) {
            jMax = Math.max(jMax, metric2);
            str = "SWAP_BUFFERS";
        }
        if (map != null) {
            map.put("mainCause", str);
            map.put("mainCauseCostNs", Long.valueOf(jMax));
        }
        return str;
    }

    @RequiresApi(24)
    @SuppressLint({"WrongConstant"})
    public static void toFrameMetricsString(StringBuilder sb, FrameMetrics frameMetrics) {
        sb.append("FIRST_DRAW_FRAME(绘制的该帧是否是第一帧, 0 不是, 1 是) ");
        sb.append(androidx.emoji2.text.q.a(frameMetrics));
        sb.append("\n");
        sb.append("UNKNOWN_DELAY_DURATION(UI线程响应并开始处理渲染的等待时间) ");
        sb.append(l.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("INPUT_HANDLING_DURATION(处理输入事件耗时) ");
        sb.append(n.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("ANIMATION_DURATION(动画执行回调耗时) ");
        sb.append(m.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("LAYOUT_MEASURE_DURATION(measure和layout耗时) ");
        sb.append(o.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("DRAW_DURATION(draw耗时) ");
        sb.append(p.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("SYNC_DURATION(render线程同步耗时) ");
        sb.append(q.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        sb.append("COMMAND_ISSUE_DURATION(向GPU发送绘制命令耗时) ");
        sb.append(frameMetrics.getMetric(6) / 1000000);
        sb.append("ms\n");
        sb.append("SWAP_BUFFERS_DURATION(交换缓冲队列耗时) ");
        sb.append(frameMetrics.getMetric(7) / 1000000);
        sb.append("ms\n");
        sb.append("TOTAL_DURATION(总耗时) ");
        sb.append(r.a(frameMetrics) / 1000000);
        sb.append("ms\n");
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            sb.append("VSYNC_TIMESTAMP ");
            sb.append(androidx.emoji2.text.r.a(frameMetrics));
            sb.append("\n");
        }
        if (i >= 26) {
            sb.append("INTENDED_VSYNC_TIMESTAMP ");
            sb.append(v.a(frameMetrics));
            sb.append("\n");
        }
    }

    public Queue<FrameMetrics> blockSnapshot() {
        return new ConcurrentLinkedQueue(this.mBlockFrameMetricsQueue);
    }

    public void listenSubPage(@NonNull final Page page) {
        Global.instance().frameMetricsHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.fps.FrameMetricsApi24Impl.1
            @Override // java.lang.Runnable
            public void run() {
                FrameMetricsApi24Impl.this.mListenPageList.add(page);
            }
        });
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    @RequiresApi(24)
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        String str;
        FrameMetrics frameMetricsA = c.a(frameMetrics);
        long jA = r.a(frameMetricsA);
        long j = jA / 1000000;
        String strRelatedImportantCausesStat = null;
        if (j > 250) {
            IBlockListener apmBlockListenerGroup = ApmImpl.instance().getApmBlockListenerGroup();
            HashMap map = new HashMap();
            String strRelatedMainCauses = relatedMainCauses(frameMetricsA, jA, map);
            strRelatedImportantCausesStat = "DEFAULT".equals(strRelatedMainCauses) ? relatedImportantCausesStat(frameMetricsA, jA) : null;
            map.put("totalDurationNs", Long.valueOf(jA));
            apmBlockListenerGroup.onBlock(map);
            if (DynamicConstants.needFrameMetricsBlockQueue) {
                this.mBlockFrameMetricsQueue.add(frameMetricsA);
            }
            str = strRelatedImportantCausesStat;
            strRelatedImportantCausesStat = strRelatedMainCauses;
        } else {
            str = null;
        }
        for (Page page : this.mListenPageList) {
            if (page == null) {
                return;
            }
            page.incrementFrameMetricsCount();
            page.incrementFrameMetricsDropCount(i);
            if (this.isScrolling) {
                page.incrementScrollFrameMetricsCount();
                if (j > 250) {
                    page.incrementBlockFrameMetricsCount();
                    page.setMainBlockFrameCauses(strRelatedImportantCausesStat);
                    page.setImportantBlockFrameCauses(str);
                }
                if (j > 700) {
                    page.incrementFrozenFrameMetricsCount();
                }
            }
        }
        if (j > DynamicConstants.logFrameMetricsThreshold) {
            logFrameDetailData(frameMetricsA);
        }
    }

    public void onScrollEnd(Activity activity) {
        this.isScrolling = false;
        if (DynamicConstants.needFrameMetricsBlockQueue) {
            this.mBlockFrameMetricsQueue.clear();
        }
    }

    public void onScrollStart(Activity activity, String str) {
        this.scrollType = str;
        this.isScrolling = true;
    }

    public void unlistenSubPage(final Page page) {
        Global.instance().frameMetricsHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.fps.FrameMetricsApi24Impl.2
            @Override // java.lang.Runnable
            public void run() {
                FrameMetricsApi24Impl.this.mListenPageList.remove(page);
            }
        });
    }
}
