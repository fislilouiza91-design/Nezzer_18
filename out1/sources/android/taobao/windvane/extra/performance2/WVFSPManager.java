package android.taobao.windvane.extra.performance2;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVFSPManager implements Serializable {
    private static final String TAG = "FSP";
    public static final int WV_FSP_STATE_Initialize = 0;
    public static final int WV_FSP_STATE_NavigationDidEnd = 2;
    public static final int WV_FSP_STATE_NavigationDidStart = 1;
    public static final int WV_FSP_STATE_UnitFinished = 3;
    private List<b> fspCallbacks;
    private long startTime;
    private int state;
    private long time;
    public long time_H5Pages;
    private String url;

    public interface a {
    }

    public interface b {
    }

    private void commitStat() {
        x.a.b().a().getClass();
    }

    public String eventForFSPStop() {
        return "Event_FSP_Stop";
    }

    public String jsCodeForFSP() {
        x.a.b().a().getClass();
        return CodeInputView.EMPTY_TEXT;
    }

    public void navigationDidFinishWithURL(String str) {
        x.a.b().a().getClass();
    }

    public void navigationDidStart() {
        x.a.b().a().getClass();
    }

    public void receiveJSMessage(long j10) {
        x.a.b().a().getClass();
    }

    public void setFspCallback(b bVar) {
        if (this.fspCallbacks == null) {
            this.fspCallbacks = new ArrayList();
        }
        if (this.fspCallbacks.contains(bVar)) {
            return;
        }
        this.fspCallbacks.add(bVar);
    }

    public void unitDidFinish(a aVar) {
        x.a.b().a().getClass();
    }
}
