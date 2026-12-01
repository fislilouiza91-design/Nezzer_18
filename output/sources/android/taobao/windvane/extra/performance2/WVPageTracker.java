package android.taobao.windvane.extra.performance2;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class WVPageTracker {

    public enum WVPageState {
        WVPageStateError(-1),
        WVPageStateInit(0),
        WVPageStateLoadURL(1),
        WVPageStateStartLoad(2),
        WVPageStateFinishLoad(3),
        WVPageStateErrorOccurred(4);

        private int state;

        WVPageState(int i12) {
            this.state = i12;
        }

        public int value() {
            return this.state;
        }

        public static WVPageState valueOf(int i12) {
            if (i12 == -1) {
                return WVPageStateError;
            }
            if (i12 == 0) {
                return WVPageStateInit;
            }
            if (i12 == 1) {
                return WVPageStateLoadURL;
            }
            if (i12 == 2) {
                return WVPageStateStartLoad;
            }
            if (i12 == 3) {
                return WVPageStateFinishLoad;
            }
            if (i12 != 4) {
                return null;
            }
            return WVPageStateErrorOccurred;
        }
    }

    public class WVResource implements Serializable {
        public int dataSize;
        public boolean isHTML;
        public long loadingEndTime;
        public long loadingStartTime;
        public int statusCode;
        final /* synthetic */ WVPageTracker this$0;
        public String url;
        public String zcacheInfo;
        public int zcacheState;

        public WVResource(WVPageTracker wVPageTracker) {
        }
    }
}
