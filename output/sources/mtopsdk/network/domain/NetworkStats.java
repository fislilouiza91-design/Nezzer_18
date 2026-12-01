package mtopsdk.network.domain;

import androidx.fragment.app.a;
import aq0.a0;
import com.braintreepayments.api.c3;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkStats implements Serializable, Cloneable {
    private static final long serialVersionUID = -3538602124202475612L;
    public String cdnType;
    public String netStatSum;
    public int retryTimes;
    public String connectionType = "";
    public boolean isRequestSuccess = false;
    public int resultCode = 0;
    public String host = "";
    public String ip_port = "";
    public boolean isSSL = false;
    public long oneWayTime_ANet = 0;
    public long sendWaitTime = 0;
    public long firstDataTime = 0;
    public long sendDataTime = 0;
    public long connWaitTime = 0;
    public long recDataTime = 0;
    public long processTime = 0;
    public long serverRT = 0;
    public long sendSize = 0;
    public long recvSize = 0;
    public long dataSpeed = 0;
    public int isSessionReused = 0;
    public int isSpdySessionReused = 0;

    public String sumNetStat() {
        StringBuilder sbA = a.a(128, "oneWayTime_ANet=");
        sbA.append(this.oneWayTime_ANet);
        sbA.append(",resultCode=");
        sbA.append(this.resultCode);
        sbA.append(",isRequestSuccess=");
        sbA.append(this.isRequestSuccess);
        sbA.append(",host=");
        sbA.append(this.host);
        sbA.append(",ip_port=");
        sbA.append(this.ip_port);
        sbA.append(",isSSL=");
        sbA.append(this.isSSL);
        sbA.append(",connType=");
        sbA.append(this.connectionType);
        sbA.append(",processTime=");
        sbA.append(this.processTime);
        sbA.append(",firstDataTime=");
        sbA.append(this.firstDataTime);
        sbA.append(",recDataTime=");
        sbA.append(this.recDataTime);
        sbA.append(",sendDataTime=");
        sbA.append(this.sendDataTime);
        sbA.append(",sendWaitTime=");
        sbA.append(this.sendWaitTime);
        sbA.append(",connWaitTime=");
        sbA.append(this.connWaitTime);
        sbA.append(",serverRT=");
        sbA.append(this.serverRT);
        sbA.append(",sendSize=");
        sbA.append(this.sendSize);
        sbA.append(",recvSize=");
        sbA.append(this.recvSize);
        sbA.append(",dataSpeed=");
        sbA.append(this.dataSpeed);
        sbA.append(",retryTimes=");
        sbA.append(this.retryTimes);
        sbA.append(",isSessionReused=");
        sbA.append(this.isSessionReused);
        sbA.append(",isSpdySessionReused=");
        sbA.append(this.isSpdySessionReused);
        sbA.append(",cdnType=");
        sbA.append(this.cdnType);
        return sbA.toString();
    }

    public String toString() {
        if (c3.c(this.netStatSum)) {
            this.netStatSum = sumNetStat();
        }
        return a0.b(a.a(128, "NetworkStats ["), this.netStatSum, "]");
    }
}
