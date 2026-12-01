package com.taobao.monitor.impl.trace;

import android.os.Bundle;
import android.os.Message;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FPSDispatcher extends AbsDispatcher<FPSListener> implements ThreadSwitcher.ThreadConversion {
    private static final String TAG = "FPSDispatcher";

    public interface FPSListener {
        void blockFps(int i12);

        void frameDataPerSecond(String str, int i12, int i13, int i14, int i15, int i16, int i17);

        void scrollHitchRate(int i12);
    }

    public FPSDispatcher() {
        ThreadSwitcher.instance().setConversion(this);
    }

    public void blockFps(int i12) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 121;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putInt("fps", i12);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
        DataLoggerUtils.log(TAG, "卡顿帧率(blockFps)为", Integer.valueOf(i12));
    }

    public void frameDataPerSecond(String str, int i12, int i13, int i14, int i15, int i16, int i17) {
        Message messageObtain = Message.obtain();
        messageObtain.what = ThreadSwitcher.WHAT_FPS;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putString(MtopJSBridge.MtopJSParam.DATA_TYPE, str);
        bundleObtainBundle.putInt("fps", i12);
        bundleObtainBundle.putInt("jankCount", i13);
        bundleObtainBundle.putInt("movieJankCount", i14);
        bundleObtainBundle.putInt("movieBigJankCount", i15);
        bundleObtainBundle.putInt("frozenFrameCount", i16);
        bundleObtainBundle.putInt("slowFrameCount", i17);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
        DataLoggerUtils.log(TAG, "dataType=", str, "fps=", Integer.valueOf(i12), "slowFrameCount=", Integer.valueOf(i17), "jankCount=", Integer.valueOf(i13), "movieJankCount=", Integer.valueOf(i14), "movieBigJankCount=", Integer.valueOf(i15), "frozenFrameCount=", Integer.valueOf(i16));
        if (ScrollFrameCollector.SCROLL_TYPE_FINGER.equals(str)) {
            DataLoggerUtils.logTrend("ScrollFPS", Integer.valueOf(i12));
        }
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public void onThreadChanged(int i12, Message message) {
        switch (i12) {
            case ThreadSwitcher.WHAT_FPS /* 120 */:
                Bundle data = message.getData();
                if (data != null) {
                    Iterator it = this.listeners.iterator();
                    while (it.hasNext()) {
                        ((FPSListener) it.next()).frameDataPerSecond(data.getString(MtopJSBridge.MtopJSParam.DATA_TYPE), data.getInt("fps"), data.getInt("jankCount"), data.getInt("movieJankCount"), data.getInt("movieBigJankCount"), data.getInt("frozenFrameCount"), data.getInt("slowFrameCount"));
                    }
                    ThreadSwitcher.instance().recycleBundle(data);
                    break;
                }
                break;
            case 121:
                Bundle data2 = message.getData();
                if (data2 != null) {
                    Iterator it2 = this.listeners.iterator();
                    while (it2.hasNext()) {
                        ((FPSListener) it2.next()).blockFps(data2.getInt("fps"));
                    }
                    ThreadSwitcher.instance().recycleBundle(data2);
                    break;
                }
                break;
            case 122:
                Bundle data3 = message.getData();
                if (data3 != null) {
                    Iterator it3 = this.listeners.iterator();
                    while (it3.hasNext()) {
                        ((FPSListener) it3.next()).scrollHitchRate(data3.getInt("scrollHitchRate"));
                    }
                    break;
                }
                break;
        }
    }

    public void scrollHitchRate(int i12) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 122;
        Bundle bundleObtainBundle = ThreadSwitcher.instance().obtainBundle();
        bundleObtainBundle.putInt("scrollHitchRate", i12);
        messageObtain.setData(bundleObtainBundle);
        ThreadSwitcher.instance().sendMessage(messageObtain);
        DataLoggerUtils.log(TAG, "scrollHitchRate 为", Integer.valueOf(i12));
    }

    @Override // com.taobao.monitor.impl.common.ThreadSwitcher.ThreadConversion
    public int[] whats() {
        return new int[]{ThreadSwitcher.WHAT_FPS, 121, 122};
    }
}
