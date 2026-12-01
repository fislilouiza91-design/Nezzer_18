package com.taobao.message.msgboxtree.remote.mtop;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.JsonObjectConvert;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Login;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.remote.InitNodeData;
import com.taobao.message.msgboxtree.remote.QueryNodeListData;
import com.taobao.message.msgboxtree.remote.QueryTreeInfoData;
import com.taobao.message.msgboxtree.remote.RemoteNode;
import com.taobao.message.msgboxtree.remote.TreeRemoteInterface;
import com.taobao.message.msgboxtree.remote.mtop.batchgetnode.MtopMessageboxAppBuyerInboxViewBatchGetNodeRequest;
import com.taobao.message.msgboxtree.remote.mtop.batchgetnode.MtopMessageboxAppBuyerInboxViewBatchGetNodeResponse;
import com.taobao.message.msgboxtree.remote.mtop.initnode.MtopMessageboxInboxViewInitNodeRequest;
import com.taobao.message.msgboxtree.remote.mtop.initnode.MtopMessageboxInboxViewInitNodeResponse;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.MtopMessageboxInboxViewQuerySessionListRequest;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.MtopMessageboxInboxViewQuerySessionListResponse;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionObjectConvert;
import com.taobao.message.msgboxtree.remote.mtop.queryaffectednodelist.MtopMessageboxInboxViewServiceQueryAffectedNodeListRequest;
import com.taobao.message.msgboxtree.remote.mtop.queryaffectednodelist.MtopMessageboxInboxViewServiceQueryAffectedNodeListResponse;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.MessageData;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.MtopQueryMessageListRequest;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.MtopQueryMessageListResponse;
import com.taobao.message.msgboxtree.remote.mtop.querymessagelist.QueryMessageListData;
import com.taobao.message.msgboxtree.remote.mtop.querynodelist.MtopMessageboxInboxViewServiceQueryNodeListRequest;
import com.taobao.message.msgboxtree.remote.mtop.querynodelist.MtopMessageboxInboxViewServiceQueryNodeListResponse;
import com.taobao.message.msgboxtree.remote.mtop.querytreeinfo.MtopMessageboxInboxViewServiceQueryTreeInfoRequest;
import com.taobao.message.msgboxtree.remote.mtop.querytreeinfo.MtopMessageboxInboxViewServiceQueryTreeInfoResponse;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.util.ReflectUtil;
import org.json.JSONObject;
import sx1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopTreeRemote implements TreeRemoteInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "IM_MtopTreeRemote";
    private String mIdentifier;

    public MtopTreeRemote(String str) {
        this.mIdentifier = str;
    }

    public static <N extends BaseOutDo, M> Result<M> syncProcessMtopResponse(a aVar, Class<N> cls, Class<M> cls2, JsonObjectConvert jsonObjectConvert, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009199511")) {
            return (Result) iSurgeon.surgeon$dispatch("1009199511", new Object[]{aVar, cls, cls2, jsonObjectConvert, Boolean.valueOf(z)});
        }
        return ConnectionAdapterManager.instance().getConnection(1).syncRequest(aVar == null ? null : ReflectUtil.a(aVar), cls, jsonObjectConvert, z);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<InitNodeData> initNode(String str, long j, int i, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177203643")) {
            return (Result) iSurgeon.surgeon$dispatch("1177203643", new Object[]{this, str, Long.valueOf(j), Integer.valueOf(i), str2});
        }
        String str3 = (String) androidx.appcompat.graphics.drawable.a.b("init_node_info_api_key");
        MessageLog.d(TAG, "initNode apiName:" + str3);
        if (TextUtils.isEmpty(str3)) {
            return Result.obtain(ErrorCode.UNKNOW, "apiName Empty", (Object) null);
        }
        MtopMessageboxInboxViewInitNodeRequest mtopMessageboxInboxViewInitNodeRequest = new MtopMessageboxInboxViewInitNodeRequest();
        mtopMessageboxInboxViewInitNodeRequest.setAPI_NAME(str3);
        mtopMessageboxInboxViewInitNodeRequest.setNodeId(str);
        mtopMessageboxInboxViewInitNodeRequest.setStartTime(j);
        mtopMessageboxInboxViewInitNodeRequest.setFetchCount(i);
        mtopMessageboxInboxViewInitNodeRequest.setExt(str2);
        return syncProcessMtopResponse(mtopMessageboxInboxViewInitNodeRequest, MtopMessageboxInboxViewInitNodeResponse.class, InitNodeData.class, null, false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<QueryNodeListData> queryBatchNodeList(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-847667875")) {
            return (Result) iSurgeon.surgeon$dispatch("-847667875", new Object[]{this, list});
        }
        String str = (String) androidx.appcompat.graphics.drawable.a.b("query_node_list_api_key");
        if (TextUtils.isEmpty(str)) {
            return Result.obtain(ErrorCode.UNKNOW, "unknow", (Object) null);
        }
        MtopMessageboxAppBuyerInboxViewBatchGetNodeRequest mtopMessageboxAppBuyerInboxViewBatchGetNodeRequest = new MtopMessageboxAppBuyerInboxViewBatchGetNodeRequest();
        mtopMessageboxAppBuyerInboxViewBatchGetNodeRequest.setAPI_NAME(str);
        mtopMessageboxAppBuyerInboxViewBatchGetNodeRequest.setNEED_ECODE(Login.isLogin(this.mIdentifier));
        mtopMessageboxAppBuyerInboxViewBatchGetNodeRequest.setNodeIds(list);
        return syncProcessMtopResponse(mtopMessageboxAppBuyerInboxViewBatchGetNodeRequest, MtopMessageboxAppBuyerInboxViewBatchGetNodeResponse.class, QueryNodeListData.class, null, false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<QueryNodeListData> queryLinkPathNodeList(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-713134926")) {
            return (Result) iSurgeon.surgeon$dispatch("-713134926", new Object[]{this, Integer.valueOf(i), str});
        }
        if (i != 1) {
            throw new RuntimeException("Stub!");
        }
        MtopMessageboxInboxViewServiceQueryAffectedNodeListRequest mtopMessageboxInboxViewServiceQueryAffectedNodeListRequest = new MtopMessageboxInboxViewServiceQueryAffectedNodeListRequest();
        mtopMessageboxInboxViewServiceQueryAffectedNodeListRequest.setSessionId(str);
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("queryAffectedNodeList");
        if (!TextUtils.isEmpty(str2)) {
            mtopMessageboxInboxViewServiceQueryAffectedNodeListRequest.setAPI_NAME(str2);
        }
        return syncProcessMtopResponse(mtopMessageboxInboxViewServiceQueryAffectedNodeListRequest, MtopMessageboxInboxViewServiceQueryAffectedNodeListResponse.class, QueryNodeListData.class, null, false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<QueryNodeListData> queryMessageList(String str, int i, long j) {
        List<MessageData> result;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-226504562")) {
            return (Result) iSurgeon.surgeon$dispatch("-226504562", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j)});
        }
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("query_message_list_api_key");
        if (TextUtils.isEmpty(str2)) {
            return Result.obtain(ErrorCode.UNKNOW, "apiName Empty", (Object) null);
        }
        MtopQueryMessageListRequest mtopQueryMessageListRequest = new MtopQueryMessageListRequest();
        mtopQueryMessageListRequest.setAPI_NAME(str2);
        mtopQueryMessageListRequest.setNEED_ECODE(Login.isLogin(this.mIdentifier));
        int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier);
        if (!TextUtils.isEmpty(str) && str.startsWith(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX)) {
            str = str.substring(8);
        }
        mtopQueryMessageListRequest.setAccountType(accountType);
        mtopQueryMessageListRequest.setSessionViewId(str);
        mtopQueryMessageListRequest.setStartTime(j);
        mtopQueryMessageListRequest.setFetchCount(i);
        Result resultSyncProcessMtopResponse = syncProcessMtopResponse(mtopQueryMessageListRequest, MtopQueryMessageListResponse.class, QueryMessageListData.class, null, false);
        QueryNodeListData queryNodeListData = new QueryNodeListData();
        ArrayList arrayList = new ArrayList();
        if (resultSyncProcessMtopResponse != null && resultSyncProcessMtopResponse.isSuccess() && resultSyncProcessMtopResponse.getData() != null && (result = ((QueryMessageListData) resultSyncProcessMtopResponse.getData()).getResult()) != null && !result.isEmpty()) {
            for (int i2 = 0; i2 < result.size(); i2++) {
                MessageData messageData = result.get(i2);
                String body = messageData.getBody();
                String header = messageData.getHeader();
                try {
                    if (!TextUtils.isEmpty(body) && !TextUtils.isEmpty(header)) {
                        JSONObject jSONObject = new JSONObject(body);
                        JSONObject jSONObject2 = new JSONObject(header);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("body", jSONObject);
                        jSONObject3.put(ANetBridge.KEY_HEADER, jSONObject2);
                        RemoteNode remoteNode = new RemoteNode();
                        remoteNode.setData(jSONObject3.toString());
                        remoteNode.setType(2);
                        arrayList.add(remoteNode);
                    }
                } catch (Exception e) {
                    MessageLog.e(TAG, e.getMessage());
                }
            }
            queryNodeListData.setNodeList(arrayList);
        }
        return Result.obtain(queryNodeListData);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<QueryNodeListData> queryNodeList(String str, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1209046827")) {
            return (Result) iSurgeon.surgeon$dispatch("1209046827", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j)});
        }
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("query_node_list_api_key");
        if (TextUtils.isEmpty(str2)) {
            return Result.obtain(ErrorCode.UNKNOW, "apiName Empty", (Object) null);
        }
        MtopMessageboxInboxViewServiceQueryNodeListRequest mtopMessageboxInboxViewServiceQueryNodeListRequest = new MtopMessageboxInboxViewServiceQueryNodeListRequest();
        mtopMessageboxInboxViewServiceQueryNodeListRequest.setAPI_NAME(str2);
        mtopMessageboxInboxViewServiceQueryNodeListRequest.setNEED_ECODE(Login.isLogin(this.mIdentifier));
        mtopMessageboxInboxViewServiceQueryNodeListRequest.setNodeId(str);
        mtopMessageboxInboxViewServiceQueryNodeListRequest.setStartTime(j);
        mtopMessageboxInboxViewServiceQueryNodeListRequest.setFetchCount(i);
        return syncProcessMtopResponse(mtopMessageboxInboxViewServiceQueryNodeListRequest, MtopMessageboxInboxViewServiceQueryNodeListResponse.class, QueryNodeListData.class, null, false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<SessionListData> querySessionList(long j, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1197656968")) {
            return (Result) iSurgeon.surgeon$dispatch("1197656968", new Object[]{this, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2)});
        }
        String str = (String) androidx.appcompat.graphics.drawable.a.b("query_session_list_api_key");
        MessageLog.d(TAG, "querySessionList apiName:" + str);
        if (TextUtils.isEmpty(str)) {
            return Result.obtain(ErrorCode.UNKNOW, "unknow", (Object) null);
        }
        MtopMessageboxInboxViewQuerySessionListRequest mtopMessageboxInboxViewQuerySessionListRequest = new MtopMessageboxInboxViewQuerySessionListRequest();
        mtopMessageboxInboxViewQuerySessionListRequest.setAPI_NAME(str);
        mtopMessageboxInboxViewQuerySessionListRequest.setSessionVersion(j);
        mtopMessageboxInboxViewQuerySessionListRequest.setFetchCount(i);
        mtopMessageboxInboxViewQuerySessionListRequest.setAccountType(i2);
        return syncProcessMtopResponse(mtopMessageboxInboxViewQuerySessionListRequest, MtopMessageboxInboxViewQuerySessionListResponse.class, SessionListData.class, new SessionObjectConvert(), false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<QueryTreeInfoData> queryTreeStruct() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505668041")) {
            return (Result) iSurgeon.surgeon$dispatch("505668041", new Object[]{this});
        }
        String str = (String) androidx.appcompat.graphics.drawable.a.b("query_tree_info_api_key");
        if (TextUtils.isEmpty(str)) {
            return Result.obtain(ErrorCode.UNKNOW, "unknow", (Object) null);
        }
        MtopMessageboxInboxViewServiceQueryTreeInfoRequest mtopMessageboxInboxViewServiceQueryTreeInfoRequest = new MtopMessageboxInboxViewServiceQueryTreeInfoRequest();
        mtopMessageboxInboxViewServiceQueryTreeInfoRequest.setAPI_NAME(str);
        return syncProcessMtopResponse(mtopMessageboxInboxViewServiceQueryTreeInfoRequest, MtopMessageboxInboxViewServiceQueryTreeInfoResponse.class, QueryTreeInfoData.class, null, false);
    }

    @Override // com.taobao.message.msgboxtree.remote.TreeRemoteInterface
    public Result<SessionListData> querySessionList(long j, int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170211966")) {
            return (Result) iSurgeon.surgeon$dispatch("1170211966", new Object[]{this, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(i2), str});
        }
        String str2 = (String) androidx.appcompat.graphics.drawable.a.b("query_session_list_api_key");
        MessageLog.d(TAG, "querySessionList apiName:" + str2);
        if (TextUtils.isEmpty(str2)) {
            return Result.obtain(ErrorCode.UNKNOW, "unknow", (Object) null);
        }
        MtopMessageboxInboxViewQuerySessionListRequest mtopMessageboxInboxViewQuerySessionListRequest = new MtopMessageboxInboxViewQuerySessionListRequest();
        mtopMessageboxInboxViewQuerySessionListRequest.setAPI_NAME(str2);
        mtopMessageboxInboxViewQuerySessionListRequest.setFromSessionList(str);
        mtopMessageboxInboxViewQuerySessionListRequest.setFetchCount(i);
        mtopMessageboxInboxViewQuerySessionListRequest.setAccountType(i2);
        mtopMessageboxInboxViewQuerySessionListRequest.setStartTime(j);
        mtopMessageboxInboxViewQuerySessionListRequest.setSortBy(null);
        return syncProcessMtopResponse(mtopMessageboxInboxViewQuerySessionListRequest, MtopMessageboxInboxViewQuerySessionListResponse.class, SessionListData.class, new SessionObjectConvert(), false);
    }
}
